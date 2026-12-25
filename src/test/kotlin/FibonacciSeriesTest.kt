import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FibonacciSeriesTest {
    @Test
    fun `starts with zero one one`() {
        assertEquals(listOf<Long>(0, 1, 1, 2, 3, 5, 8, 13, 21, 34), fibonacciSeries(10))
    }

    @Test
    fun `returns exactly the requested number of terms`() {
        assertEquals(emptyList(), fibonacciSeries(0))
        assertEquals(listOf(0L), fibonacciSeries(1))
        assertEquals(listOf(0L, 1L), fibonacciSeries(2))
    }

    @Test
    fun `largest supported term fits in a Long`() {
        assertEquals(7540113804746346429L, fibonacciSeries(93).last())
    }

    @Test
    fun `rejects term counts that are negative or overflow`() {
        assertFailsWith<IllegalArgumentException> { fibonacciSeries(-1) }
        assertFailsWith<IllegalArgumentException> { fibonacciSeries(94) }
    }
}
