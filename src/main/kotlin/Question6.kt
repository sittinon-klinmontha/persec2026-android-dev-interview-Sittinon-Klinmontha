fun tribonacci(startingNumbers: List<Int>, count: Int): List<Int> {
    require(startingNumbers.size <= 3) { "Starting numbers must contain 0 to 3 values" }
    require(count >= 0) { "Count must not be negative" }

    val result = mutableListOf<Int>()

    // ใส่ค่าเริ่มต้นลงในผลลัพธ์
    for (number in startingNumbers) {
        if (result.size == count) break
        result.add(number)
    }

    // เพิ่มผลรวมของ 3 ตัวล่าสุดจนได้จำนวนที่ต้องการ
    while (result.size < count) {
        val lastThreeNumbers = result.takeLast(3)
        val nextNumber = lastThreeNumbers.sum()
        result.add(nextNumber)
    }

    return result
}
