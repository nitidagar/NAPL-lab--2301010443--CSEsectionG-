
class Student(
    private var rollNo: Int,
    private var name: String,
    private var course: String,
    private var percentage: Double
) {

    // Function to accept and update student data
    fun acceptData() {
        println("\nEnter Student Details")

        print("Enter Roll Number: ")
        rollNo = readln().toInt()

        print("Enter Student Name: ")
        name = readln()

        print("Enter Course: ")
        course = readln()

        print("Enter Percentage: ")
        percentage = readln().toDouble()
    }

    // Function to display student details
    fun displayData() {
        println("\n========== STUDENT DETAILS ==========")
        println("Roll Number : $rollNo")
        println("Name        : $name")
        println("Course      : $course")
        println("Percentage  : $percentage%")
        println("=====================================")
    }
}

fun main() {

    // Creating first Student object
    println("STUDENT 1")
    val student1 = Student(0, "", "", 0.0)
    student1.acceptData()
    student1.displayData()

    // Creating second Student object
    println("\nSTUDENT 2")
    val student2 = Student(0, "", "", 0.0)
    student2.acceptData()
    student2.displayData()
}
