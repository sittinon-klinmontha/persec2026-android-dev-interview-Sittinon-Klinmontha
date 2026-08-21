fun naturalSort(items: List<String>): List<String> {
    val sortingRule = compareBy<String>(
        { item -> getLetters(item) },
        { item -> getNumber(item) },
    )

    val sortedItems = items.sortedWith(sortingRule)

    return sortedItems
}

private fun getLetters(item: String): String {
    var letters = ""

    for (character in item) {
        if (character.isDigit()) break
        letters += character
    }

    return letters
}

private fun getNumber(item: String): Int {
    var numberText = ""
    var foundNumber = false

    for (character in item) {
        if (character.isDigit()) {
            numberText += character
            foundNumber = true
        } else if (foundNumber) {
            break
        }
    }

    if (numberText == "") return 0

    return numberText.toInt()
}
