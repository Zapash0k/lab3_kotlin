import org.junit.Test
import com.google.common.truth.Truth.assertThat

class StringTest {

    @Test
    fun testRemoveCharInDigits() {
        val obj = Digits("555abc")
        obj.removeChar('5')
        assertThat(obj.getText()).isEqualTo("abc")
    }

    @Test
    fun testRemoveCharInLetters() {
        val obj = Letters("java and kotlin")
        obj.removeChar('a')
        assertThat(obj.getText()).isEqualTo("jv nd kotlin")
    }

    @Test
    fun testNoSuchChar() {
        val obj = StringBase("Hello")
        obj.removeChar('z')
        assertThat(obj.getText()).isEqualTo("Hello")
    }

    @Test
    fun testLengthProperty() {
        val obj = StringBase("Kotlin")
        assertThat(obj.length).isEqualTo(6)
    }
}
