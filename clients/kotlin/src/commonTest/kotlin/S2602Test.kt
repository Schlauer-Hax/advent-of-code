import solutions.S2602
import kotlin.test.Test
import kotlin.test.assertEquals

class S2602Test {

    @Test
    fun firstTest() {
        assertEquals(11, S2602().firstPart("roygbv"))
        assertEquals(30, S2602().firstPart("vbgyor"))
        assertEquals(35, S2602().firstPart("vvvvvv"))
    }

    @Test
    fun secondTest() {
        assertEquals(33, S2602().secondPart("vrvbvg"))
        assertEquals(55, S2602().secondPart("groovyyoyo"))
        assertEquals(103, S2602().secondPart("roygbvroygbvroygbv"))
    }

}