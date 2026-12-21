package com.tiston.automaticnumbersaver.export

import com.tiston.automaticnumbersaver.data.ContactEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class ExportFormat(val extension: String, val mimeType: String) {
    VCF("vcf", "text/x-vcard"),
    CSV("csv", "text/csv"),
    TXT("txt", "text/plain");

    companion object {
        // Returns null for an unknown key.
        fun fromKey(key: String?): List<ExportFormat>? = when (key) {
            "vcf" -> listOf(VCF)
            "csv" -> listOf(CSV)
            "txt" -> listOf(TXT)
            "all" -> listOf(VCF, CSV, TXT)
            else -> null
        }
    }
}

object ExportFormats {

    private const val CRLF = "\r\n"
    private const val BOM = "\uFEFF"
    private const val VCARD_MAX_OCTETS = 75
    private val FORMULA_STARTS = charArrayOf('=', '+', '-', '@', '\t', '\r')

    fun build(format: ExportFormat, contacts: List<ContactEntity>): ByteArray {
        val text = when (format) {
            ExportFormat.VCF -> buildVcf(contacts)
            ExportFormat.CSV -> buildCsv(contacts)
            ExportFormat.TXT -> buildText(contacts)
        }
        return text.toByteArray(Charsets.UTF_8)
    }

    fun fileStamp(now: Long): String = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date(now))

    // ---------- VCF (vCard 3.0) ----------

    private fun buildVcf(contacts: List<ContactEntity>): String {
        val out = StringBuilder()
        for (contact in contacts) {
            val name = escapeVcard(contact.displayName)
            out.append("BEGIN:VCARD").append(CRLF)
            out.append("VERSION:3.0").append(CRLF)
            out.append(fold("FN:$name")).append(CRLF)
            out.append(fold("N:$name;;;;")).append(CRLF)
            out.append("TEL;TYPE=CELL:").append(contact.phoneNumber).append(CRLF)
            out.append("END:VCARD").append(CRLF)
        }
        return out.toString()
    }

    private fun escapeVcard(value: String): String = buildString {
        for (ch in value) {
            when (ch) {
                '\\' -> append("\\\\")
                ';' -> append("\\;")
                ',' -> append("\\,")
                '\n' -> append("\\n")
                '\r' -> Unit
                else -> append(ch)
            }
        }
    }

    // vCard lines may be at most 75 bytes long. Never splits a character.
    private fun fold(line: String): String {
        val out = StringBuilder()
        var bytes = 0
        var i = 0
        while (i < line.length) {
            val codePoint = line.codePointAt(i)
            val size = when {
                codePoint < 0x80 -> 1
                codePoint < 0x800 -> 2
                codePoint < 0x10000 -> 3
                else -> 4
            }
            if (bytes + size > VCARD_MAX_OCTETS) {
                out.append(CRLF).append(' ')
                bytes = 1
            }
            out.appendCodePoint(codePoint)
            bytes += size
            i += Character.charCount(codePoint)
        }
        return out.toString()
    }

    // ---------- CSV ----------

    private fun buildCsv(contacts: List<ContactEntity>): String {
        // The BOM makes Excel read the file as UTF-8.
        val out = StringBuilder(BOM)
        out.append("name,phone").append(CRLF)
        for (contact in contacts) {
            out.append(csvField(protectFormula(contact.displayName)))
                .append(',')
                .append(csvField(spreadsheetPhone(contact.phoneNumber)))
                .append(CRLF)
        }
        return out.toString()
    }

    // The spaces stop spreadsheets from turning the number into 9.19877E+11.
    private fun spreadsheetPhone(phone: String): String {
        if (Regex("^\\+91[0-9]{10}$").matches(phone)) {
            return "+91 ${phone.substring(3, 8)} ${phone.substring(8)}"
        }
        if (Regex("^\\+[0-9]{7,15}$").matches(phone)) {
            return "+" + phone.substring(1).chunked(4).joinToString(" ")
        }
        return phone
    }

    // A name that starts like a formula must not be run by the spreadsheet.
    private fun protectFormula(value: String): String =
        if (value.isNotEmpty() && value[0] in FORMULA_STARTS) "'$value" else value

    private fun csvField(value: String): String {
        val needsQuotes = value.any { it == ',' || it == '"' || it == '\n' || it == '\r' }
        return if (needsQuotes) "\"" + value.replace("\"", "\"\"") + "\"" else value
    }

    // ---------- plain text ----------

    private fun buildText(contacts: List<ContactEntity>): String {
        val out = StringBuilder()
        for (contact in contacts) {
            out.append(contact.displayName).append(": ").append(contact.phoneNumber).append('\n')
        }
        return out.toString()
    }
}
