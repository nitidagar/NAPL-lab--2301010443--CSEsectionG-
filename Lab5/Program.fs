open System

let m1 = int(Console.ReadLine())
let m2 = int(Console.ReadLine())
let m3 = int(Console.ReadLine())
let m4 = int(Console.ReadLine())

let total = m1 + m2 + m3 + m4
let percentage = float total / 4.0

printfn "Percentage = %f" percentage

match percentage with
| p when p >= 60.0 -> printfn "First Division"
| p when p >= 50.0 -> printfn "Second Division"
| p when p >= 40.0 -> printfn "Third Division"
| _ -> printfn "Fail"