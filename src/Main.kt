fun main() {
    print("Введите строку: ")
    val input = readLine() ?: ""
    if (input.isEmpty()) {
        println("Строка пуста")
        return
    }
    val charCount = countCharacters(input)
    printCharacterCount(charCount)
}
fun countCharacters(input: String): Map<Char, Int> {
    val result = mutableMapOf<Char, Int>()
    for (char in input) {
        result[char] = result.getOrDefault(char, 0) + 1
    }
    return result
}
fun printCharacterCount(charCount: Map<Char, Int>) {
    val sortedChars = charCount.keys.sorted()
    println("Результат:")
    for (char in sortedChars) {
        println("$char - ${charCount[char]}")
    }
}