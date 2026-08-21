fun tribonacci(startingNumbers: List<Int>, count: Int): List<Int> {
    require(startingNumbers.size <= 3) { "Starting numbers must contain 0 to 3 values" }
    require(count >= 0) { "Count must not be negative" }

    val result = startingNumbers.take(count).toMutableList()

    while (result.size < count) {
        val lastThreeNumbers = result.takeLast(3)
        val nextNumber = lastThreeNumbers.sum()
        result.add(nextNumber)
    }

    return result
}
