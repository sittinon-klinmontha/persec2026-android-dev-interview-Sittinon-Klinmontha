fun hasBalancedBrackets(text: String): Boolean {
    val stack = mutableListOf<Char>()

    for (character in text) {
        if (character == '(' || character == '[' || character == '{') {
            stack.add(character)
            continue
        }

        if (stack.isEmpty()) return false

        val opening = stack.removeAt(stack.lastIndex)
        val isMatchingPair =
            (opening == '(' && character == ')') ||
                (opening == '[' && character == ']') ||
                (opening == '{' && character == '}')

        if (!isMatchingPair) return false
    }

    return stack.isEmpty()
}
