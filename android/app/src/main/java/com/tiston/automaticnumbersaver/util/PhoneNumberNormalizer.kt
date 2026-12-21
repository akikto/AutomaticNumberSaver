package com.tiston.automaticnumbersaver.util

// Converts every spelling of a number to one E.164 form, for example "+919876543210".
// Returns null for hidden, short-code and otherwise unusable numbers.
object PhoneNumberNormalizer {

    private const val DEFAULT_COUNTRY_CODE = "91"
    private const val MIN_DIGITS = 7
    private const val MAX_DIGITS = 15

    fun normalize(raw: String?): String? {
        if (raw == null) return null

        // Drop dial extensions such as "98765;ext=1" or "98765,,2".
        val text = raw.substringBefore(';').substringBefore(',').trim()

        // "-1", "-2" and similar mean unknown or private callers.
        if (text.isEmpty() || text.startsWith("-")) return null

        val hasPlus = text.startsWith("+")
        val digits = text.filter { it in '0'..'9' }
        if (digits.isEmpty()) return null

        val e164 = when {
            hasPlus -> "+$digits"
            digits.startsWith("00") -> "+${digits.substring(2)}"
            digits.length == 10 && !digits.startsWith("0") -> "+$DEFAULT_COUNTRY_CODE$digits"
            digits.length == 11 && digits.startsWith("0") -> "+$DEFAULT_COUNTRY_CODE${digits.substring(1)}"
            digits.length in 11..MAX_DIGITS -> "+$digits"
            else -> return null
        }

        val count = e164.length - 1
        return if (count in MIN_DIGITS..MAX_DIGITS && e164[1] != '0') e164 else null
    }
}
