
fun main() {

    // 1. Print Hello Kotlin
    println("Hello Kotlin!!!")


    // 2. Employee Bonus Calculation
    println("\n--- Employee Bonus Calculation ---")

    print("Enter department code (IT/HR/FINANCE): ")
    val deptCode = readLine()!!.uppercase()

    print("Enter years of experience: ")
    val years = readLine()!!.toInt()

    print("Enter employee salary: ")
    val salary = readLine()!!.toDouble()

    // Calculate bonus percentage using when expression
    val bonusPercentage = when {
        deptCode == "IT" && years > 5 -> 20
        deptCode == "HR" && years > 3 -> 15
        deptCode == "FINANCE" -> 12
        else -> 10
    }

    val bonusAmount = salary * bonusPercentage / 100

    println("Department Code: $deptCode")
    println("Years of Experience: $years")
    println("Bonus Percentage: $bonusPercentage%")
    println("Employee Bonus Amount: $bonusAmount")


    // 3. Average of Individual Digits
    println("\n--- Average of Individual Digits ---")

    print("Enter an integer: ")
    val number = readLine()!!.toLong()

    val digits = number.toString().removePrefix("-").map {
        it.digitToInt()
    }

    val sum = digits.sum()
    val count = digits.size
    val average = sum.toDouble() / count

    println("Sum of Digits: $sum")
    println("Number of Digits: $count")
    println("Average of Digits: $average")
}
