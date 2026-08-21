import kotlin.test.Test
import kotlin.test.assertEquals

class Question5Test {
    @Test
    fun `test examples from question 5`() {
        assertEquals(8300, sortDigitsDescending(3008))
        assertEquals(9981, sortDigitsDescending(1989))
        assertEquals(9762, sortDigitsDescending(2679))
        assertEquals(9631, sortDigitsDescending(9163))
    }
}
