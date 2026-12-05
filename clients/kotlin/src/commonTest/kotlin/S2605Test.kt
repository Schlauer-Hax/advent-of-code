import solutions.S2605
import kotlin.test.Test
import kotlin.test.assertEquals

class S2605Test {

    @Test
    fun first() {
        assertEquals(4268, S2605().firstPart("[9] [*9] [/2] [1->9] [oct] [bksp]"))
    }

    @Test
    fun second() {
        assertEquals(35332647, S2605().secondPart("[9] [*9] [/2] [1->9] [oct] [bksp]"))
    }
}