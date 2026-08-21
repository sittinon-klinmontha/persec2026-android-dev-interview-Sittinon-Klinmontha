private val romanTable = listOf(
    Pair(1000, "M"),
    Pair(900, "CM"),
    Pair(500, "D"),
    Pair(400, "CD"),
    Pair(100, "C"),
    Pair(90, "XC"),
    Pair(50, "L"),
    Pair(40, "XL"),
    Pair(10, "X"),
    Pair(9, "IX"),
    Pair(5, "V"),
    Pair(4, "IV"),
    Pair(1, "I"),
)

fun intToRoman(number: Int): String {
    require(number in 1..3999) { "Number must be between 1 and 3999" }

    var remaining = number
    var result = ""

    for (romanItem in romanTable) {
        val value = romanItem.first
        val symbol = romanItem.second

        while (remaining >= value) {
            result += symbol
            remaining -= value
        }
    }

    return result
}

fun romanToInt(roman: String): Int {
    require(roman.isNotEmpty()) { "Roman numeral must not be empty" }

    val text = roman.uppercase()
    var total = 0

    for (index in text.indices) {
        val currentValue = getRomanValue(text[index])

        var nextValue = 0
        if (index + 1 < text.length) {
            nextValue = getRomanValue(text[index + 1])
        }

        if (currentValue < nextValue) {
            total -= currentValue
        } else {
            total += currentValue
        }
    }

    return total
}

private fun getRomanValue(symbol: Char): Int {
    return when (symbol) {
        'I' -> 1
        'V' -> 5
        'X' -> 10
        'L' -> 50
        'C' -> 100
        'D' -> 500
        'M' -> 1000
        else -> throw IllegalArgumentException("Invalid Roman numeral")
    }
}
