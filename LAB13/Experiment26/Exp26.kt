
fun main() {

    // 1. Function with default parameters
    println("--- DEFAULT PARAMETERS ---")

    fun studentDetails(name: String, course: String = "Kotlin", age: Int = 20) {
        println("Name: $name")
        println("Course: $course")
        println("Age: $age")
    }

    // Calling with default values
    studentDetails("Niti")

    println()

    // Calling by providing values
    studentDetails("Kaavya", "Java", 22)


    // 2. Function using named arguments
    println("\n--- NAMED ARGUMENTS ---")

    studentDetails(age = 25, name = "Amit", course = "Python")


    // 3. Function with vararg
    println("\n--- VARARG FUNCTION ---")

    fun printNumbers(vararg numbers: Int) {
        println("Numbers:")
        for (number in numbers) {
            println(number)
        }
    }

    printNumbers(10, 20, 30, 40, 50)


    // 4. Higher-order function using lambda
    println("\n--- HIGHER-ORDER FUNCTION ---")

    fun calculate(
        numbers: List<Int>,
        operation: (Int) -> Int
    ): List<Int> {
        return numbers.map(operation)
    }

    val values = listOf(1, 2, 3, 4, 5)

    // Lambda doubles every number
    val result = calculate(values) { number ->
        number * 2
    }

    println("Original List: $values")
    println("After Lambda Operation: $result")
}
