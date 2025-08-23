package com.wfghc.mocpos.utils

import android.text.InputFilter
import android.text.Spanned
import java.util.regex.Pattern

class MoneyInputFilter(private val maxDecimalPlaces: Int = 2) : InputFilter {
    private val pattern = Pattern.compile(
        "-?[0-9]*([.,][0-9]{0,${maxDecimalPlaces}})?",
        Pattern.CASE_INSENSITIVE
    )

    override fun filter(
        source: CharSequence,
        start: Int,
        end: Int,
        dest: Spanned,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        val builder = StringBuilder(dest)
        builder.replace(dstart, dend, source.subSequence(start, end).toString())
        val testString = builder.toString().replace(',', '.')
        val matcher = pattern.matcher(testString)

        if (!matcher.matches()) {
            return ""
        }

        if (testString == "." || testString == ",") {
            return "0$source"
        }

        return null
    }
}