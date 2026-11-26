
data class Student(val name: String, val percentage: Double, val department: String)

fun main() {

    println("===== 1. LIST OPERATIONS =====")

    val readOnlyList = listOf("Java", "Kotlin", "Python")
    println("Read-only List: $readOnlyList")
    println("Contains Kotlin: ${readOnlyList.contains("Kotlin")}")
    println("Element at index 1: ${readOnlyList[1]}")

    val mutableList = mutableListOf("Java", "Kotlin", "Python")
    mutableList.add("C++")
    mutableList.remove("Java")
    println("Mutable List after add and remove: $mutableList")
    println("Contains Python: ${mutableList.contains("Python")}")
    println("Element at index 0: ${mutableList[0]}")

    println("\n===== 2. SET OPERATIONS =====")

    val readOnlySet = setOf(10, 20, 30, 40)
    println("Read-only Set: $readOnlySet")
    println("Contains 20: ${readOnlySet.contains(20)}")

    val mutableSet = mutableSetOf(10, 20, 30)
    mutableSet.add(40)
    mutableSet.remove(10)
    println("Mutable Set after add and remove: $mutableSet")
    println("Contains 30: ${mutableSet.contains(30)}")

    println("\n===== 3. MAP OPERATIONS =====")

    val readOnlyMap = mapOf(1 to "Tripti", 2 to "Aman", 3 to "Rizpah")
    println("Read-only Map: $readOnlyMap")
    println("Value for key 1: ${readOnlyMap[1]}")
    println("Contains key 2: ${readOnlyMap.containsKey(2)}")

    val mutableMap = mutableMapOf(1 to "Tripti", 2 to "Aman")
    mutableMap[3] = "Rizpah"
    mutableMap.remove(2)
    println("Mutable Map after add and remove: $mutableMap")
    println("Value for key 1: ${mutableMap[1]}")
    println("Contains key 3: ${mutableMap.containsKey(3)}")

    println("\n===== 4. FUNCTIONAL TRANSFORMATIONS =====")

    val numbers = listOf(1, 2, 3, 4, 5)

    val doubled = numbers.map { it * 2 }
    println("Original List: $numbers")
    println("After map (double): $doubled")

    val filtered = numbers.filter { it > 2 }
    println("After filter (greater than 2): $filtered")

    val total = numbers.reduce { sum, number -> sum + number }
    println("After reduce (sum): $total")

    println("\n===== 5. SORTING STUDENTS =====")

    val students = listOf(
        Student("Tripti", 92.5, "CSE"),
        Student("Aman", 78.0, "IT"),
        Student("Rizpah", 85.0, "CSE"),
        Student("Raghuveer", 88.0, "IT")
    )

    val sortedStudents = students.sortedByDescending { it.percentage }

    println("Students sorted by percentage:")
    sortedStudents.forEach {
        println("${it.name} - ${it.percentage}%")
    }

    println("\n===== 6. GROUPING STUDENTS =====")

    val groupedStudents = students.groupBy { it.department }

    groupedStudents.forEach { (department, studentList) ->
        println("$department: ${studentList.map { it.name }}")
    }
}
