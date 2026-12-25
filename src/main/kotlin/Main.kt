fun main() {
    val terms = 10 // specify the number of terms

    println("Fibonacci Series up to $terms terms: ${fibonacciSeries(terms).joinToString(" - ")}")
}

/** Returns the first [terms] numbers of the Fibonacci series: 0, 1, 1, 2, 3, 5, ... */
fun fibonacciSeries(terms: Int): List<Long> {
    // The 94th term is larger than Long.MAX_VALUE.
    require(terms in 0..93) { "terms must be between 0 and 93" }

    var firstNumber = 0L
    var secondNumber = 1L

    return List(terms) {
        val current = firstNumber
        firstNumber = secondNumber
        secondNumber += current
        current
    }
}
