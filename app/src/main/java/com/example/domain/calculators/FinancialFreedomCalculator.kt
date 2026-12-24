package com.example.domain.calculators

import com.example.model.FinancialFreedomResult
import kotlin.math.pow

object FinancialFreedomCalculator {

    /**
     * Calculates the exact Financial Freedom Corpus required to sustain post-retirement expenses,
     * accounting for inflation, pension income, and life expectancy.
     */
    fun calculateFreedom(
        currentMonthlyExpense: Double,
        expectedInflationPercent: Double,
        yearsToRetirement: Int,
        retirementDurationYears: Int = 25, // From age 60 to 85
        postRetirementReturnPercent: Double = 7.0,
        expectedMonthlyPension: Double,
        projectedRetirementCorpus: Double
    ): FinancialFreedomResult {
        val nYears = yearsToRetirement.coerceAtLeast(1)
        val infRate = expectedInflationPercent / 100.0

        // Inflation adjusted monthly expense at retirement
        val inflationMultiplier = (1.0 + infRate).pow(nYears.toDouble())
        val futureMonthlyExpense = currentMonthlyExpense * inflationMultiplier

        // Net monthly shortfall after pension
        val monthlyShortfall = (futureMonthlyExpense - expectedMonthlyPension).coerceAtLeast(0.0)
        val annualShortfall = monthlyShortfall * 12.0

        // Real rate of return in retirement phase: r_real = ((1 + r) / (1 + i)) - 1
        val rPost = postRetirementReturnPercent / 100.0
        val realRate = if (kotlin.math.abs(rPost - infRate) < 0.0001) {
            0.001
        } else {
            ((1.0 + rPost) / (1.0 + infRate)) - 1.0
        }

        // Present value of growing annuity for retirement duration
        val requiredCorpus = if (realRate <= 0.0) {
            annualShortfall * retirementDurationYears
        } else {
            annualShortfall * ((1.0 - (1.0 + realRate).pow(-retirementDurationYears.toDouble())) / realRate)
        }

        // Gap calculation
        val gap = projectedRetirementCorpus - requiredCorpus
        val freedomPct = if (requiredCorpus > 0) {
            ((projectedRetirementCorpus / requiredCorpus) * 100).toInt().coerceIn(0, 150)
        } else {
            100
        }

        // Bridge SIP needed if there is a shortfall
        val additionalSip = if (gap < 0 && nYears > 0) {
            val deficit = -gap
            val rMonthly = (0.105 / 12.0) // Assume 10.5% return for bridge SIP
            val totalMonths = nYears * 12
            val futureValueFactor = ((1.0 + rMonthly).pow(totalMonths.toDouble()) - 1.0) / rMonthly
            deficit / futureValueFactor
        } else {
            0.0
        }

        return FinancialFreedomResult(
            currentMonthlyExpense = currentMonthlyExpense,
            inflationAdjustedExpense = futureMonthlyExpense,
            expectedMonthlyPension = expectedMonthlyPension,
            monthlyShortfall = monthlyShortfall,
            requiredCorpus = requiredCorpus,
            projectedCorpus = projectedRetirementCorpus,
            gapAmount = gap,
            freedomPercentage = freedomPct,
            additionalMonthlySipRequired = additionalSip
        )
    }
}
