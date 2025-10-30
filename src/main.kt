fun main() {
    val str1 = Digits("Kotlin 5 is awesome! 555")
    val str2 = Letters("Java and Kotlin are great!")

    println("Original string 1: ${str1.getText()} (length = ${str1.length})")
    str1.removeChar('5')
    println("Processed string 1: ${str1.getText()} (length = ${str1.length})")

    println("\nOriginal string 2: ${str2.getText()} (length = ${str2.length})")
    str2.removeChar('a')
    println("Processed string 2: ${str2.getText()} (length = ${str2.length})")
}
