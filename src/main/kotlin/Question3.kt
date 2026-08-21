fun autocomplete(search: String, items: List<String>, maxResult: Int): List<String> {
    if (maxResult <= 0) return emptyList()

    val startMatches = mutableListOf<String>()
    val middleMatches = mutableListOf<String>()
    val endMatches = mutableListOf<String>()

    for (item in items) {
        when {
            item.startsWith(search, ignoreCase = true) -> startMatches.add(item)
            item.endsWith(search, ignoreCase = true) -> endMatches.add(item)
            item.contains(search, ignoreCase = true) -> middleMatches.add(item)
        }
    }

    val allMatches = startMatches + middleMatches + endMatches

    return allMatches.take(maxResult)
}
