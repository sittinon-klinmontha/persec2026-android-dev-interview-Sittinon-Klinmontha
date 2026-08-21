fun autocomplete(
    search: String,
    items: List<String>,
    maxResult: Int,
): List<String> {
    if (maxResult <= 0) return emptyList()

    val startsWithSearch = mutableListOf<String>()
    val containsSearch = mutableListOf<String>()
    val endsWithSearch = mutableListOf<String>()

    // แยกผลลัพธ์ออกเป็น 3 กลุ่ม
    for (item in items) {
        if (item.startsWith(search, ignoreCase = true)) {
            startsWithSearch.add(item)
        } else if (item.endsWith(search, ignoreCase = true)) {
            endsWithSearch.add(item)
        } else if (item.contains(search, ignoreCase = true)) {
            containsSearch.add(item)
        }
    }

    // เรียงกลุ่มตามเงื่อนไขของโจทย์
    val allMatches = startsWithSearch + containsSearch + endsWithSearch

    return allMatches.take(maxResult)
}
