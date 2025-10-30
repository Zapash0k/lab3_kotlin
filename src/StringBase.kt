open class StringBase(private var text: String) {

    val length: Int
        get() = text.length

    open fun removeChar(ch: Char) {
        try {
            if (!text.contains(ch)) {
                throw NoSuchElementException("Character '$ch' not found in the string!")
            }
            text = text.replace(ch.toString(), "")
        } catch (e: NoSuchElementException) {
            println("Error: ${e.message}")
        }
    }

    fun getText(): String = text
}
