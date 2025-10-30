class Letters(text: String) : StringBase(text) {
    override fun removeChar(ch: Char) {
        println("Class 'Letters': removing 'a'")
        super.removeChar('a')
    }
}
