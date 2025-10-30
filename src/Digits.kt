class Digits(text: String) : StringBase(text) {
    override fun removeChar(ch: Char) {
        println("Class 'Digits': removing '5'")
        super.removeChar('5')
    }
}
