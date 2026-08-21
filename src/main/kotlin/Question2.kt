fun naturalSort(items: List<String>): List<String> {
    val sortingRule = compareBy<String>(
        { item -> getLetters(item) },
        { item -> getNumber(item) },
    )

    return items.sortedWith(sortingRule)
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
    var number = ""

    for (character in item) {
        if (character.isDigit()) {
            number += character
        } else if (number != "") {
            break
        }
    }

    if (number == "") return 0

    return number.toInt()
}
