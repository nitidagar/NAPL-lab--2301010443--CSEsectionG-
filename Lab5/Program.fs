//ALL THREE QUESTIONS 



open System
//question1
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





//question2
let isPrime n =
    let rec check i =
        if i * i > n then true
        elif n % i = 0 then false
        else check (i + 1)

    n > 1 && check 2


let num = int(Console.ReadLine())


if isPrime num then
    printfn "Prime Number"
else
    printfn "Not a Prime Number"







    //question3

open System.Text.RegularExpressions
open System.Numerics

// Reverse a string
let reverseString (s: string) =
    s.ToCharArray() |> Array.rev |> String

// Check palindrome
let isPalindrome (s: string) =
    String.Equals(s, reverseString s, StringComparison.OrdinalIgnoreCase)


let transformString (s: string) =
    if s.Length > 0 && s |> Seq.forall Char.IsLetter then
        s.ToUpper()
    elif s.Length > 0 && s |> Seq.forall Char.IsDigit then
        (BigInteger.Parse(s) * 2I).ToString()
    else
        s

let isValidEmail (email: string) =
    Regex.IsMatch(email, @"^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$")


printfn "Reverse and Palindrome:"
["madam"; "hello"; "level"]
|> List.iter (fun s ->
    printfn "%s -> %s, Palindrome: %b" s (reverseString s) (isPalindrome s))


printfn "\nString Transformation:"
["hello"; "123"; "abc123"]
|> List.iter (fun s ->
    printfn "%s -> %s" s (transformString s))


printfn "\nEmail Validation:"
["abc@gmail.com"; "hello@yahoo.com"; "invalid-email"]
|> List.iter (fun email ->
    printfn "%s -> %b" email (isValidEmail email))
