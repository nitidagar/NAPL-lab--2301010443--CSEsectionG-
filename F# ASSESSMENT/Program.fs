
(*open System
open Microsoft.Data.Sqlite



type Student = {
    Id: int
    Name: string
    Marks: float
    Course: string
}

let connectionString = "Data Source=students.db"


let initializeDatabase () =
    async {
        use connection = new SqliteConnection(connectionString)

        do! connection.OpenAsync() |> Async.AwaitTask

        use command = connection.CreateCommand()

        command.CommandText <-
            """
            CREATE TABLE IF NOT EXISTS Students (
                Id INTEGER PRIMARY KEY,
                Name TEXT NOT NULL,
                Marks REAL NOT NULL,
                Course TEXT NOT NULL
            )
            """

        let! _ =
            command.ExecuteNonQueryAsync()
            |> Async.AwaitTask

        printfn "Database initialized successfully!"
    }




let addStudent (student: Student) =
    async {
        use connection = new SqliteConnection(connectionString)

        do! connection.OpenAsync() |> Async.AwaitTask

        use command = connection.CreateCommand()

        command.CommandText <-
            """
            INSERT INTO Students (Id, Name, Marks, Course)
            VALUES (@Id, @Name, @Marks, @Course)
            """

        command.Parameters.AddWithValue("@Id", student.Id) |> ignore
        command.Parameters.AddWithValue("@Name", student.Name) |> ignore
        command.Parameters.AddWithValue("@Marks", student.Marks) |> ignore
        command.Parameters.AddWithValue("@Course", student.Course) |> ignore

        let! _ =
            command.ExecuteNonQueryAsync()
            |> Async.AwaitTask

        printfn "Student added: %s" student.Name
    }




let getAllStudents () =
    async {
        use connection = new SqliteConnection(connectionString)

        do! connection.OpenAsync() |> Async.AwaitTask

        use command = connection.CreateCommand()

        command.CommandText <-
            "SELECT Id, Name, Marks, Course FROM Students ORDER BY Id"

        use! reader =
            command.ExecuteReaderAsync()
            |> Async.AwaitTask

        let students = ResizeArray<Student>()

        let rec readRows () =
            async {
                let! hasRow =
                    reader.ReadAsync() |> Async.AwaitTask

                if hasRow then
                    students.Add({
                        Id = reader.GetInt32(0)
                        Name = reader.GetString(1)
                        Marks = reader.GetDouble(2)
                        Course = reader.GetString(3)
                    })

                    return! readRows ()
                else
                    return List.ofSeq students
            }

        return! readRows ()
    }




let updateStudent (student: Student) =
    async {
        use connection = new SqliteConnection(connectionString)

        do! connection.OpenAsync() |> Async.AwaitTask

        use command = connection.CreateCommand()

        command.CommandText <-
            """
            UPDATE Students
            SET Name = @Name,
                Marks = @Marks,
                Course = @Course
            WHERE Id = @Id
            """

        command.Parameters.AddWithValue("@Id", student.Id) |> ignore
        command.Parameters.AddWithValue("@Name", student.Name) |> ignore
        command.Parameters.AddWithValue("@Marks", student.Marks) |> ignore
        command.Parameters.AddWithValue("@Course", student.Course) |> ignore

        let! rows =
            command.ExecuteNonQueryAsync()
            |> Async.AwaitTask

        if rows > 0 then
            printfn "Student updated successfully!"
        else
            printfn "Student not found!"
    }




let deleteStudent (id: int) =
    async {
        use connection = new SqliteConnection(connectionString)

        do! connection.OpenAsync() |> Async.AwaitTask

        use command = connection.CreateCommand()

        command.CommandText <-
            "DELETE FROM Students WHERE Id = @Id"

        command.Parameters.AddWithValue("@Id", id) |> ignore

        let! rows =
            command.ExecuteNonQueryAsync()
            |> Async.AwaitTask

        if rows > 0 then
            printfn "Student deleted successfully!"
        else
            printfn "Student not found!"
    }




let getResult marks =
    match marks with
    | m when m >= 40.0 -> "Pass"
    | _ -> "Fail"


let getStudentNames students =
    students
    |> List.map (fun s -> s.Name)




let getPassedStudents students =
    students
    |> List.filter (fun s -> s.Marks >= 40.0)




let displayStudents students =
    students
    |> List.iter (fun s ->
        printfn
            "ID: %d | Name: %s | Marks: %.1f | Course: %s | Result: %s"
            s.Id
            s.Name
            s.Marks
            s.Course
            (getResult s.Marks)
    )



[<EntryPoint>]
let main argv =

    let app =
        async {

            
            do! initializeDatabase ()

            
            use connection = new SqliteConnection(connectionString)

            do! connection.OpenAsync() |> Async.AwaitTask

            use command = connection.CreateCommand()

            command.CommandText <- "DELETE FROM Students"

            let! _ =
                command.ExecuteNonQueryAsync()
                |> Async.AwaitTask

            printfn "\nSample database prepared!"

            do! addStudent {
                Id = 1
                Name = "Kavya"
                Marks = 85.0
                Course = "F# Programming"
            }

            do! addStudent {
                Id = 2
                Name = "Niti"
                Marks = 75.0
                Course = "Database Systems"
            }

            do! addStudent {
                Id = 3
                Name = "Kabir"
                Marks = 30.0
                Course = "F# Programming"
            }

        

            let! students = getAllStudents ()

            printfn "\n========== ALL STUDENTS =========="
            displayStudents students

            

            printfn "\n========== STUDENT NAMES =========="

            let names = getStudentNames students

            names |> List.iter (printfn "%s")

    

            printfn "\n========== PASSED STUDENTS =========="

            let passed = getPassedStudents students

            displayStudents passed

            

            printfn "\n========== UPDATE STUDENT =========="

            do! updateStudent {
                Id = 1
                Name = "Kavya"
                Marks = 90.0
                Course = "F# Programming"
            }

           

            printfn "\n========== DELETE STUDENT =========="

            do! deleteStudent 3


            let! finalStudents = getAllStudents ()

            printfn "\n========== FINAL STUDENT RECORDS =========="

            displayStudents finalStudents
        }

    Async.RunSynchronously app

    0
*)