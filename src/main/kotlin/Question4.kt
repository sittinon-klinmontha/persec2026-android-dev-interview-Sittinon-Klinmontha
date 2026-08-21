private data class RomanNumber(
    val value: Int,
    val symbol: String,
)

private val romanTable = listOf(
    RomanNumber(1000, "M"),
    RomanNumber(900, "CM"),
    RomanNumber(500, "D"),
    RomanNumber(400, "CD"),
    RomanNumber(100, "C"),
    RomanNumber(90, "XC"),
    RomanNumber(50, "L"),
    RomanNumber(40, "XL"),
    RomanNumber(10, "X"),
    RomanNumber(9, "IX"),
    RomanNumber(5, "V"),
    RomanNumber(4, "IV"),
    RomanNumber(1, "I"),
)

fun intToRoman(number: Int): String {
    require(number in 1..3999) { "Number must be between 1 and 3999" }

    var remaining = number
    var result = ""

    // เริ่มตรวจจากเลข Roman ที่มีค่ามากที่สุด
    for (romanNumber in romanTable) {
        while (remaining >= romanNumber.value) {
            result += romanNumber.symbol
            remaining -= romanNumber.value
        }
    }

    return result
}

fun romanToInt(roman: String): Int {
    require(roman.isNotEmpty()) { "Roman numeral must not be empty" }

    val text = roman.uppercase()
    var total = 0
    var index = 0

    // อ่าน Roman จากซ้ายไปขวา
    while (index < text.length) {
        val currentValue = getRomanValue(text[index])

        var nextValue = 0
        if (index + 1 < text.length) {
            nextValue = getRomanValue(text[index + 1])
        }

        // ถ้าค่าด้านหน้าน้อยกว่าด้านหลัง เช่น IV ให้นำมาลบกัน
        if (currentValue < nextValue) {
            total += nextValue - currentValue
            index += 2
        } else {
            total += currentValue
            index++
        }
    }

    return total
}

private fun getRomanValue(symbol: Char): Int {
    if (symbol == 'I') return 1
    if (symbol == 'V') return 5
    if (symbol == 'X') return 10
    if (symbol == 'L') return 50
    if (symbol == 'C') return 100
    if (symbol == 'D') return 500
    if (symbol == 'M') return 1000

    throw IllegalArgumentException("Invalid Roman numeral")
}
