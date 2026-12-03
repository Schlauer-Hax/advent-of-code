import kotlin.test.Test
import kotlin.test.assertEquals

class RunnerTest {
    private val solution = object : Solution {
        override val firstPart = { input: String -> input.lines().size }
        override val secondPart = { input: String -> input.lines().joinToString(",") }
    }

    @Test
    fun runsBothPartsWithoutCarriageReturns() {
        assertEquals(listOf(3, "a,b,c"), solution.run("a\r\nb\r\nc"))
    }
}
