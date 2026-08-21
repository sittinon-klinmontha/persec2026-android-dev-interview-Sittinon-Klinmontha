import kotlin.test.Test
import kotlin.test.assertEquals

class Question6Test {
    @Test
    fun `test examples from question 6`() {
        assertEquals(listOf(1, 3, 5, 9, 17), tribonacci(listOf(1, 3, 5), 5))
        assertEquals(listOf(2, 2, 2), tribonacci(listOf(2, 2, 2), 3))
        assertEquals(listOf(10, 10, 10, 30), tribonacci(listOf(10, 10, 10), 4))
    }

    @Test
    fun `support fewer than three starting numbers`() {
        assertEquals(listOf(0, 0, 0, 0), tribonacci(emptyList(), 4))
        assertEquals(listOf(1, 1, 2, 4, 7), tribonacci(listOf(1), 5))
        assertEquals(listOf(2, 3, 5, 10, 18), tribonacci(listOf(2, 3), 5))
    }
}
