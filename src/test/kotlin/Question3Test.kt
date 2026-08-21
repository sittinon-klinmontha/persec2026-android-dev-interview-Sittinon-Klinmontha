import kotlin.test.Test
import kotlin.test.assertEquals

class Question3Test {
    @Test
    fun `test example from question 3`() {
        val items = listOf("Mother", "Think", "Worthy", "Apple", "Android")

        val result = autocomplete("th", items, 2)

        assertEquals(listOf("Think", "Mother"), result)
    }

    @Test
    fun `start middle and end matches are in order`() {
        val items = listOf("baTH", "THink", "moTHer")

        val result = autocomplete("th", items, 10)

        assertEquals(listOf("THink", "moTHer", "baTH"), result)
    }
}
