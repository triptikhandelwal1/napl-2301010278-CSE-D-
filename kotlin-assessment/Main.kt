
data class Student(
    val id: Int,
    val name: String,
    val email: String?
)

data class Course(
    val courseName: String,
    val credits: Int,
    val instructor: String?
)

data class Registration(
    val student: Student,
    val course: Course,
    val marks: Int?
)

fun Student.hasEmail(): Boolean {
    return !email.isNullOrBlank()
}

fun Registration.getGrade(): String {
    val score = marks ?: 0

    return when {
        score >= 90 -> "A"
        score >= 75 -> "B"
        score >= 60 -> "C"
        score >= 40 -> "D"
        else -> "F"
    }
}

class ReportBuilder {
    private val report = StringBuilder()

    fun title(text: String) {
        report.appendLine("===== $text =====")
    }

    fun section(text: String) {
        report.appendLine("\n$text")
    }

    fun line(text: String) {
        report.appendLine(text)
    }

    fun build(): String {
        return report.toString()
    }
}

fun report(block: ReportBuilder.() -> Unit): String {
    val builder = ReportBuilder()
    builder.block()
    return builder.build()
}

fun main() {
    val registrations = listOf(
    Registration(Student(1, "Tripti", "tripti@gmail.com"), Course("Kotlin", 4, "Mr Sharma"), 92),
    Registration(Student(2, "Aman", "aman@gmail.com"), Course("Java", 3, "Mr Verma"), 78),
    Registration(Student(3, "Rizpah", null), Course("Kotlin", 4, "Mr Sharma"), 55),
    Registration(Student(4, "Raghuveer", "raghuveer@gmail.com"), Course("Python", 3, null), 88)
)
    val studentNames = registrations.map { it.student.name }
    println("Student Names: $studentNames")

    val toppers = registrations.filter { (it.marks ?: 0) >= 75 }

    println("\nTopper Students:")
    toppers.forEach { println(it.student.name) }

    val totalMarks = registrations.map { it.marks ?: 0 }.reduce { total, marks -> total + marks }
    println("\nTotal Marks: $totalMarks")

    val groupedCourses = registrations.groupBy { it.course.courseName }

    println("\nStudents Grouped By Course:")
    groupedCourses.forEach { (course, students) ->
        println("$course: ${students.map { it.student.name }}")
    }

    println("\nExtension Function Results:")
    registrations.forEach {
        println("${it.student.name}: Email Available = ${it.student.hasEmail()}, Grade = ${it.getGrade()}")
    }

    val finalReport = report {
        title("COURSE REGISTRATION REPORT")
        section("Registration Summary")
        line("Total Registrations: ${registrations.size}")
        line("Total Marks: $totalMarks")

        section("Course Details")
        groupedCourses.forEach { (course, students) ->
            line("$course: ${students.size} students")
        }

        section("Topper Details")
        toppers.forEach {
            line("${it.student.name} - ${it.marks} marks")
        }
    }

    println("\n$finalReport")
}
