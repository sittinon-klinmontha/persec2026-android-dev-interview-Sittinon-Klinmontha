fun hasBalancedBrackets(text: String): Boolean {
    val stack = mutableListOf<Char>()

    for (symbol in text) {
        if (symbol == '(' || symbol == '[' || symbol == '{') {
            stack.add(symbol)
        } else if (symbol == ')' || symbol == ']' || symbol == '}') {
            if (stack.isEmpty()) return false

            val opening = stack.removeAt(stack.lastIndex)

            if (symbol == ')' && opening != '(') return false
            if (symbol == ']' && opening != '[') return false
            if (symbol == '}' && opening != '{') return false
        } else {
            return false
        }
    }

    return stack.isEmpty()
}
