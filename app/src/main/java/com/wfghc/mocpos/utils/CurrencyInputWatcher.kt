package com.example.mockpos.utils

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import java.lang.ref.WeakReference
import java.math.BigDecimal
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.NumberFormat
import java.util.Locale


class CurrencyInputWatcher(editText: EditText) : TextWatcher {

    private val editTextWeakReference: WeakReference<EditText> = WeakReference(editText)
    private val locale = Locale("pt", "BR")
    private val numberFormat = NumberFormat.getCurrencyInstance(locale) as DecimalFormat
    private val decimalFormatSymbols: DecimalFormatSymbols = numberFormat.decimalFormatSymbols
    private var current = ""
    private var isUpdating = false

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        if (!isUpdating) {
            val editText = editTextWeakReference.get() ?: return
            val newText = s.toString()

            if (newText != current) {
                val cleanString = newText.replace("[^\\d]".toRegex(), "")

                if (cleanString.isEmpty()) {
                    current = ""
                    editText.setText("")
                    return
                }

                val parsed: BigDecimal = try {
                    BigDecimal(cleanString).setScale(2, BigDecimal.ROUND_FLOOR)
                        .divide(BigDecimal(100), BigDecimal.ROUND_FLOOR)
                } catch (e: NumberFormatException) {
                    BigDecimal.ZERO
                }

                val formatted = numberFormat.format(parsed)

                current = formatted
                isUpdating = true
                editText.setText(formatted)
                editText.setSelection(formatted.length)
                isUpdating = false
            }
        }
    }

    override fun afterTextChanged(s: Editable?) {
    }


    fun getUnformattedValue(): Double? {
        val editText = editTextWeakReference.get() ?: return null
        val text = editText.text.toString()

        var cleanString = text.replace(numberFormat.currency.symbol, "")

        cleanString = cleanString.replace(decimalFormatSymbols.groupingSeparator.toString(), "")

        cleanString = cleanString.replace(decimalFormatSymbols.decimalSeparator, '.')

        return cleanString.toDoubleOrNull()
    }
}
