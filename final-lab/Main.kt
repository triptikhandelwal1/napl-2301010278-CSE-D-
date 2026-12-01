
fun String.countVowels(): Int {
    return this.count { it.lowercaseChar() in "aeiou" }
}

fun Int.isEven(): Boolean {
    return this % 2 == 0
}

fun safeLength(text: String?): Int {
    return text?.length ?: 0
}

fun main() {
    println("Vowel Count: " + "Kotlin Programming".countVowels())

    println("10 is Even: " + 10.isEven())
    println("7 is Even: " + 7.isEven())

    println("Length of Hello: " + safeLength("Hello"))
    println("Length of null: " + safeLength(null))
}
