# Kotlin Fibonacci Series

[![CI](https://github.com/halilozel1903/KotlinFibonacciSeries/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinFibonacciSeries/actions/workflows/ci.yml)

A small Kotlin program that prints the Fibonacci series up to a given number of terms.

In the `Fibonacci` series each number is the sum of the two numbers before it. The first two numbers are 0 and 1.

## Requirements

JDK 21. The Gradle wrapper downloads Gradle 9.9.4 and Kotlin 2.5.0.

## Run

```bash
./gradlew run
```

```text
Fibonacci Series up to 10 terms: 0 - 1 - 1 - 2 - 3 - 5 - 8 - 13 - 21 - 34
```

Change `terms` in [Main.kt](src/main/kotlin/Main.kt) to print more or fewer numbers.

## How it works

```kotlin
fun fibonacciSeries(terms: Int): List<Long> {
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
```

The two variables always hold the next two numbers of the series. Each step returns the first one, then moves both forward. The function uses `Long`, which can hold the first 93 terms.

## Test

```bash
./gradlew test
```
