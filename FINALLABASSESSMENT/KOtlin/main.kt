data class Student(val name: String, val percentage: Double)

fun main() {
    val students = listOf(
        Student("Niti", 87.5),
        Student("Kabir", 88.0),
        Student("Kavya", 77.0),
        Student("Ayush", 67.0)
    )

    val passed = students.filter { it.percentage >= 40 }.map { it.name }
    println("Passed Students: $passed")

    val sorted = students.sortedByDescending { it.percentage }.map { it.name }
    println("Students in Descending Order: $sorted")

    val average = students.map { it.percentage }.average()
    println("Average Percentage: $average")

    val groups = students.groupBy {
        if (it.percentage >= 40) "Pass" else "Fail"
    }

    println("Pass: ${groups["Pass"]?.size ?: 0}")
    println("Fail: ${groups["Fail"]?.size ?: 0}")
}
