package com.example.domain.calculators

import com.example.model.CorpusScenario
import kotlin.math.pow

object CorpusCalculator {

    /**
     * Calculates future value with initial investment and optional annual step-up SIP.
     * @param initialCorpus Present lumpsum investment
     * @param initialMonthlySip Monthly SIP amount in Year 1
     * @param stepUpPercent Annual % increase in SIP (e.g., 10.0 for 10%)
     * @param years Number of investment years
     * @param annualReturnRate Expected annual CAGR (e.g., 10.5)
     */
    fun calculateSipGrowth(
        initialCorpus: Double,
        initialMonthlySip: Double,
        stepUpPercent: Double,
        years: Int,
        annualReturnRate: Double
    ): CorpusScenario {
        val rMonthly = (annualReturnRate / 100.0) / 12.0
        val totalMonths = (years * 12).coerceAtLeast(1)

        var totalInvested = initialCorpus
        var futureValueOfInitial = initialCorpus * (1.0 + (annualReturnRate / 100.0)).pow(years.toDouble())

        var currentSip = initialMonthlySip
        var futureValueOfSip = 0.0

        for (m in 1..totalMonths) {
            // Step-up applied every 12 months
            if (m > 1 && (m - 1) % 12 == 0) {
                currentSip *= (1.0 + stepUpPercent / 100.0)
            }
            totalInvested += currentSip
            val monthsRemaining = totalMonths - m + 1
            futureValueOfSip += currentSip * (1.0 + rMonthly).pow(monthsRemaining.toDouble())
        }

        val totalFutureValue = futureValueOfInitial + futureValueOfSip
        val estimatedReturns = (totalFutureValue - totalInvested).coerceAtLeast(0.0)

        val scenarioName = when {
            annualReturnRate <= 8.5 -> "Conservative (8%)"
            annualReturnRate <= 11.0 -> "Balanced (10.5%)"
            else -> "Optimistic (12.5%)"
        }

        return CorpusScenario(
            name = scenarioName,
            annualReturnRate = annualReturnRate,
            totalInvested = totalInvested,
            estimatedReturns = estimatedReturns,
            totalFutureValue = totalFutureValue
        )
    }
}
