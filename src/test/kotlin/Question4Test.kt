import kotlin.test.Test
import kotlin.test.assertEquals

class Question4Test {
    @Test
    fun `convert integers to Roman numerals`() {
        assertEquals("MCMLXXXIX", intToRoman(1989))
        assertEquals("MM", intToRoman(2000))
        assertEquals("LXVIII", intToRoman(68))
        assertEquals("CIX", intToRoman(109))
    }

    @Test
    fun `convert Roman numerals to integers`() {
        assertEquals(1989, romanToInt("MCMLXXXIX"))
        assertEquals(2000, romanToInt("MM"))
        assertEquals(68, romanToInt("LXVIII"))
        assertEquals(109, romanToInt("CIX"))
    }
}
