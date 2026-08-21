fun sortDigitsDescending(number: Int): Int {
    require(number > 0) { "Number must be positive" }

    val numberText = number.toString()
    val digits = numberText.toList()
    val sortedDigits = digits.sortedDescending()
    val resultText = sortedDigits.joinToString("")

    return resultText.toInt()
}
