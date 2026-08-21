import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class Question1Test {
    @Test
    fun `test examples from question 1`() {
        assertTrue(hasBalancedBrackets("()"))
        assertFalse(hasBalancedBrackets("([]]"))
        assertTrue(hasBalancedBrackets("([{}])"))
        assertFalse(hasBalancedBrackets("([[{}]]]"))
        assertFalse(hasBalancedBrackets(")"))
        assertFalse(hasBalancedBrackets("(]}])"))
        assertFalse(hasBalancedBrackets("([)]"))
        assertFalse(hasBalancedBrackets("{"))
    }
}
