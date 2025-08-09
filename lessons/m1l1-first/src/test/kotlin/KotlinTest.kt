import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class KotlinTest {

    @Test
    fun firstTest() {
        assertEquals(5, 2 + 3)
    }

    @org.junit.jupiter.api.Test
    fun conversions() {
        val a = 1
        // val b: Long = a // ERROR Initializer type mismatch
        val b: Long = a.toLong()
        assertIs<Long>(b)

        val f: Float = 1.0f
        assertIs<Float>(f)

        val d = a * 1.0
        assertIs<Double>(d)

        val l = a + 2L
        assertIs<Long>(l)

        // val ui = a + 2U // ERROR
        val ui2 = a.toUInt() + 2U
        assertIs<UInt>(ui2)

        val l2 = 2 + b
        assertIs<Long>(l2)

    }
}