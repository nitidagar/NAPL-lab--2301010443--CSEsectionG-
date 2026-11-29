
data class Course(
    val code: String,
    val name: String,
    val department: String,
    val fee: Int,
    val instructor: String?,
    val seats: Int,
    val enrolled: Int
)

fun Course.isAvailable(): Boolean {
    return enrolled < seats
}

fun Course.instructorName(): String {
    return instructor ?: "Instructor not assigned"
}

class CourseReport {
    var title = ""
    val details = mutableListOf<String>()

    fun heading(text: String) {
        title = text
    }

    fun add(text: String) {
        details.add(text)
    }

    fun show() {
        println("\n$title")
        println("----------------------------")
        details.forEach { println(it) }
    }
}

fun courseReport(block: CourseReport.() -> Unit): CourseReport {
    val report = CourseReport()
    report.block()
    return report
}

fun main() {
    val courses = listOf(
        Course("K101", "Kotlin Basics", "IT", 3000, "Niti", 30, 20),
        Course("K102", "Java Programming", "IT", 4000, "Kabir", 25, 25),
        Course("K103", "Database Systems", "CS", 3500, "Kavya", 20, 12),
        Course("K104", "Web Development", "CS", 4500, "Ayush", 30, 18)
    )

    val availableCourses = courses.filter { it.isAvailable() }

    val courseNames = availableCourses.map { it.name }

    val totalFees = courses.map { it.fee }.reduce { total, fee ->
        total + fee
    }

    val departmentGroups = courses.groupBy { it.department }

    println("Available Courses:")
    courseNames.forEach { println(it) }

    println("\nTotal Course Fees: $totalFees")

    println("\nCourses by Department:")
    departmentGroups.forEach { (department, list) ->
        println("$department: ${list.map { it.name }}")
    }

    println("\nInstructor Details:")
    courses.forEach {
        println("${it.name}: ${it.instructorName()}")
    }

    courseReport {
        heading("COURSE REGISTRATION REPORT")
        add("Total Courses: ${courses.size}")
        add("Available Courses: ${availableCourses.size}")
        add("Total Fees: $totalFees")
        add("IT Department: ${departmentGroups["IT"]?.size ?: 0} courses")
        add("CS Department: ${departmentGroups["CS"]?.size ?: 0} courses")
    }.show()
}
