//QUESTION1 



open System

type Shape() =
    abstract member Area: unit -> float

type Circle(radius: float) =
    inherit Shape()
    override this.Area() = Math.PI * radius * radius

type Rectangle(length: float, width: float) =
    inherit Shape()
    override this.Area() = length * width

let circle = Circle(5.0)
let rectangle = Rectangle(10.0, 4.0)

let shapes: Shape list = [circle; rectangle]

for shape in shapes do
    printfn "Area = %.2f" (shape.Area())




    //QUESTION2


    open Microsoft.Data.Sqlite

let con = new SqliteConnection("Data Source=students.db")
con.Open()

let execute sql =
    use cmd = new SqliteCommand(sql, con)
    cmd.ExecuteNonQuery() |> ignore

let read () =
    use cmd = new SqliteCommand("SELECT * FROM Student", con)
    use r = cmd.ExecuteReader()
    while r.Read() do
        printfn "%d %s %d" (r.GetInt32(0)) (r.GetString(1)) (r.GetInt32(2))

execute "CREATE TABLE IF NOT EXISTS Student (Id INTEGER PRIMARY KEY, Name TEXT, Age INTEGER)"

execute "INSERT INTO Student VALUES (1, 'Rahul', 20)"
printfn "After Create:"
read()

execute "UPDATE Student SET Age=21 WHERE Id=1"
printfn "After Update:"
read()

execute "DELETE FROM Student WHERE Id=1"
printfn "After Delete:"
read()

con.Close()