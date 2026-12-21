package com.tiston.automaticnumbersaver.util

// Turns the text of the search box into the two arguments used by ContactDao.
object SearchQuery {

    data class Parsed(val namePattern: String, val digits: String)

    private val NUMBER_LIKE = Regex("^[0-9+()\\-\\s]+$")

    fun parse(raw: String?): Parsed {
        val text = (raw ?: "").trim()
        val escaped = text
            .replace("\\", "\\\\")
            .replace("%", "\\%")
            .replace("_", "\\_")

        var digits = ""
        if (text.isNotEmpty() && NUMBER_LIKE.matches(text)) {
            // Saved numbers look like +91..., so leading trunk zeros are removed.
            val onlyDigits = text.filter { it in '0'..'9' }
            digits = when {
                onlyDigits.length > 2 && onlyDigits.startsWith("00") -> onlyDigits.substring(2)
                onlyDigits.length > 1 && onlyDigits.startsWith("0") -> onlyDigits.substring(1)
                else -> onlyDigits
            }
        }
        return Parsed("%$escaped%", digits)
    }
}
