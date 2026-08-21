import kotlin.test.Test
import kotlin.test.assertEquals

class Question2Test {
    @Test
    fun `test examples from question 2`() {
        assertEquals(
            listOf("SG20", "TH2", "TH19"),
            naturalSort(listOf("TH19", "SG20", "TH2")),
        )

        assertEquals(
            listOf("TH1", "TH3Netflix", "TH7", "TH10"),
            naturalSort(listOf("TH10", "TH3Netflix", "TH1", "TH7")),
        )
    }
}
