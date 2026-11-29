data class Student(val name: String, val percentage: Double)

fun main() {

    val list = listOf(10, 20, 30, 40)
    println("Read-only List: $list")

    val mutableList = mutableListOf(10, 20, 30)
    mutableList.add(40)
    mutableList.remove(20)
    println("Mutable List: $mutableList")
    println("Contains 10: ${mutableList.contains(10)}")

    val set = setOf(1, 2, 3, 4)
    println("Read-only Set: $set")

    val mutableSet = mutableSetOf(1, 2, 3)
    mutableSet.add(4)
    mutableSet.remove(2)
    println("Mutable Set: $mutableSet")
    println("Contains 3: ${mutableSet.contains(3)}")

    val map = mapOf(1 to "A", 2 to "B", 3 to "C")
    println("Read-only Map: $map")
    println("Get value: ${map[1]}")

    val mutableMap = mutableMapOf(1 to "A", 2 to "B")
    mutableMap[3] = "C"
    mutableMap.remove(2)
    println("Mutable Map: $mutableMap")
    println("Contains key 1: ${mutableMap.containsKey(1)}")
    println("Get value: ${mutableMap[1]}")

    val numbers = listOf(1, 2, 3, 4, 5)

    val doubled = numbers.map { it * 2 }
    println("Map: $doubled")

    val even = numbers.filter { it % 2 == 0 }
    println("Filter: $even")

    val sum = numbers.reduce { a, b -> a + b }
    println("Reduce: $sum")

    val students = listOf(
        Student("Niti", 85.0),
        Student("Dagar", 65.0),
        Student("Kabir", 92.0),
        Student("Kavya", 75.0)
    )

    val sortedStudents = students.sortedByDescending { it.percentage }
    println("Sorted Students:")
    sortedStudents.forEach { println(it) }

    val groupedStudents = students.groupBy {
        if (it.percentage >= 80) "First Division"
        else if (it.percentage >= 60) "Second Division"
        else "Third Division"
    }

    println("Grouped Students:")
    groupedStudents.forEach { println(it) }
}