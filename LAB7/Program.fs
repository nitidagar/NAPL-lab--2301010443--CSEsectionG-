QUESTION1


// module Program

// open System

// // Function to create asynchronous tasks
// let task (name: string) (delay: int) =
//     async {
//         printfn "%s started" name

//         do! Async.Sleep delay

//         printfn "%s finished" name

//         return sprintf "%s completed successfully" name
//     }

// // Main function
// let main argv =

//     printfn "Starting Parallel Workflows...\n"

//     // Three asynchronous tasks
//     let tasks =
//         [|
//             task "Task 1" 1000
//             task "Task 2" 2000
//             task "Task 3" 1500
//         |]

//     // Execute all tasks concurrently
//     let results =
//         tasks
//         |> Async.Parallel
//         |> Async.RunSynchronously

//     // Print all results
//     printfn "\nAll Tasks Completed!"
//     printfn "\nFinal Results:"

//     results |> Array.iter (printfn "%s")

//     0

QUESTION2


// module Program

// // List 1
// let numbers1 = [1; 2; 3; 4; 5]

// // List 2
// let numbers2 = [6; 7; 8; 9; 10]

// // List.map - Square each element
// let squareList numbers =
//     List.map (fun x -> x * x) numbers

// // List.filter - Select even numbers
// let evenList numbers =
//     List.filter (fun x -> x % 2 = 0) numbers

// // List.fold - Calculate sum
// let sumList numbers =
//     List.fold (fun acc x -> acc + x) 0 numbers

// [<EntryPoint>]
// let main argv =

//     printfn "LIST 1: %A" numbers1
//     printfn "Squares: %A" (squareList numbers1)
//     printfn "Even Numbers: %A" (evenList numbers1)
//     printfn "Sum: %d" (sumList numbers1)

//     printfn "\nLIST 2: %A" numbers2
//     printfn "Squares: %A" (squareList numbers2)
//     printfn "Even Numbers: %A" (evenList numbers2)
//     printfn "Sum: %d" (sumList numbers2)

//     0
