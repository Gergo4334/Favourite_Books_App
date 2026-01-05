package hu.bme.aut.android.favouritebooksapp.feature.book_list.util

fun containsPalindromeWord(input: String): Boolean {
    val currentWord = StringBuilder()
    for(character in input) {
        if(character.isLetterOrDigit()) {
            currentWord.append(character)
        } else {
            if(currentWord.isNotEmpty() &&
                isWordPalindrome(currentWord.toString())) {
                return true
            }
            currentWord.clear()
        }
    }
    return currentWord.isNotEmpty() &&
            isWordPalindrome(currentWord.toString())
}

private fun isWordPalindrome(word: String): Boolean {
    val normalized = word.lowercase()
    return normalized.length >= 3 &&
            normalized == normalized.reversed()
}