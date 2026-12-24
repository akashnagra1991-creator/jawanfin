package com.example.domain.calculators

import java.text.DecimalFormat
import java.text.NumberFormat
import java.util.Locale

object CurrencyFormatter {

    /**
     * Formats an amount in Indian currency notation (Lakhs / Crores or comma separated)
     * e.g., 1850000 -> "₹18.50 L", 26000000 -> "₹2.60 Cr", 35000 -> "₹35,000"
     */
    fun formatCompact(amount: Double): String {
        val absVal = kotlin.math.abs(amount)
        val prefix = if (amount < 0) "-₹" else "₹"
        
        return when {
            absVal >= 10_000_000 -> {
                val cr = absVal / 10_000_000.0
                "$prefix${String.format(Locale.ENGLISH, "%.2f", cr)}\u00A0Cr"
            }
            absVal >= 100_000 -> {
                val l = absVal / 100_000.0
                "$prefix${String.format(Locale.ENGLISH, "%.2f", l)}\u00A0L"
            }
            absVal >= 1_000 -> {
                val k = absVal / 1_000.0
                "$prefix${String.format(Locale.ENGLISH, "%.1f", k)}\u00A0K"
            }
            else -> {
                "$prefix${String.format(Locale.ENGLISH, "%.0f", absVal)}"
            }
        }
    }

    /**
     * Formats with Indian comma grouping: ₹1,50,000
     */
    fun format(amount: Double): String = formatFull(amount)

    fun formatFull(amount: Double): String {
        val prefix = if (amount < 0) "-₹" else "₹"
        val absVal = kotlin.math.abs(amount).toLong()
        
        val s = absVal.toString()
        if (s.length <= 3) return "$prefix$s"
        
        val last3 = s.substring(s.length - 3)
        val remaining = s.substring(0, s.length - 3)
        
        val formattedRemaining = StringBuilder()
        var count = 0
        for (i in remaining.length - 1 downTo 0) {
            formattedRemaining.append(remaining[i])
            count++
            if (count % 2 == 0 && i != 0) {
                formattedRemaining.append(',')
            }
        }
        return "$prefix${formattedRemaining.reverse()},$last3"
    }
}
