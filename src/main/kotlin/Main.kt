fun main() {
    println("===== Question 1: Balanced Brackets =====")
    println("() => ${hasBalancedBrackets("()")}")
    println("([]] => ${hasBalancedBrackets("([]]")}")
    println("([{}]) => ${hasBalancedBrackets("([{}])")}")

    println()
    println("===== Question 2: Natural Sort =====")
    val question2Input = listOf("TH19", "SG20", "TH2")
    println("Input  : $question2Input")
    println("Output : ${naturalSort(question2Input)}")

    println()
    println("===== Question 3: Autocomplete =====")
    val question3Items = listOf("Mother", "Think", "Worthy", "Apple", "Android")
    println("Search : th")
    println("Items  : $question3Items")
    println("Output : ${autocomplete("th", question3Items, 2)}")

    println()
    println("===== Question 4: Roman Numerals =====")
    println("1989 => ${intToRoman(1989)}")
    println("MCMLXXXIX => ${romanToInt("MCMLXXXIX")}")
    println("68 => ${intToRoman(68)}")
    println("LXVIII => ${romanToInt("LXVIII")}")

    println()
    println("===== Question 5: Descending Digits =====")
    println("3008 => ${sortDigitsDescending(3008)}")
    println("1989 => ${sortDigitsDescending(1989)}")

    println()
    println("===== Question 6: Tribonacci =====")
    println("[1, 3, 5], 5 => ${tribonacci(listOf(1, 3, 5), 5)}")
    println("[10, 10, 10], 4 => ${tribonacci(listOf(10, 10, 10), 4)}")
}
