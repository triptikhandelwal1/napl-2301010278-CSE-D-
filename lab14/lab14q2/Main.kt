
fun main() {

    println("===== 1. NULLABLE AND NON-NULLABLE VARIABLES =====")

    // Non-nullable variable
    var name: String = "Tripti"
    println("Non-nullable String: $name")

    // Nullable variable
    var nickname: String? = null
    println("Nullable String: $nickname")

    // A non-nullable String cannot be assigned null.
    // name = null  // This causes a compile-time error.

    nickname = "T"
    println("Updated Nullable String: $nickname")


    println("\n===== 2. SAFE CALL OPERATOR =====")

    var city: String? = null

    println("City length: ${city?.length}")

    city = "Palwal"
    println("City length after assigning value: ${city.length}")


    println("\n===== 3. ELVIS OPERATOR =====")

    var message: String? = null

    val result = message ?: "Default message"
    println("Result when value is null: $result")

    message = "Welcome to Kotlin"
    val updatedResult = message
    println("Result when value is not null: $updatedResult")


    println("\n===== 4. NOT-NULL ASSERTION OPERATOR =====")

    var address: String? = null

    try {
        println("Address length: ${address!!.length}")
    } catch (e: NullPointerException) {
        println("NullPointerException caught successfully!")
        println("Message: ${e.message}")
    }

    address = "India"

    try {
        println("Address length after assigning value: ${address.length}")
    } catch (e: NullPointerException) {
        println("NullPointerException caught!")
    }

    println("\n===== NULL SAFETY DEMONSTRATION COMPLETED =====")
}
