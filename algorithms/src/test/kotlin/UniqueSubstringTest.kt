import algorithms.UniqueSubstring.getUniqueSubstring
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class UniqueSubstringTest {

    @Test
    fun `Should get the right unique substring on the beginning`() {
        val input = "abcabcbb"

        val uniqueSubstring = getUniqueSubstring(input)

        assertEquals("abc", uniqueSubstring.substring)
        assertEquals(0..2, uniqueSubstring.indices)
        assertEquals(3, uniqueSubstring.length)
    }

    @Test
    fun `Should find the unique substring on a repeated input`() {
        val input = "bbbbb"

        val uniqueSubstring = getUniqueSubstring(input)

        assertEquals("b", uniqueSubstring.substring)
        assertEquals(0..0, uniqueSubstring.indices)
        assertEquals(1, uniqueSubstring.length)
    }

    @Test
    fun `Should find the unique substring on the middle`() {
        val input = "pwwkew"

        val uniqueSubstring = getUniqueSubstring(input)

        assertEquals("wke", uniqueSubstring.substring)
        assertEquals(2..4, uniqueSubstring.indices)
        assertEquals(3, uniqueSubstring.length)
    }

    @Test
    fun `Should find the unique substring on the end`() {
        val input = "dvdf"

        val uniqueSubstring = getUniqueSubstring(input)

        assertEquals("vdf", uniqueSubstring.substring)
        assertEquals(1..3, uniqueSubstring.indices)
        assertEquals(3, uniqueSubstring.length)
    }
}