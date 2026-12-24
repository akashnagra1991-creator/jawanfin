package com.example.domain.calculators

import kotlin.math.pow

/**
 * Data class representing the NPS Calculator Engine inputs, formula calculations,
 * and outputs for compounding corpus, 40% mandatory annuity, and 60% lump-sum withdrawal.
 */
data class NpsCalculatorEngine(
    val currentAge: Int,
    val retirementAge: Int,
    val monthlyContribution: Double,
    val annualReturns: Double,
    val existingCorpus: Double = 0.0,
    val annuityRatioPercent: Double = 40.0,
    val lumpSumRatioPercent: Double = 60.0,
    val annuityRatePercent: Double = 6.5
) {
    val yearsRemaining: Int = (retirementAge - currentAge).coerceAtLeast(0)
    val totalMonths: Int = yearsRemaining * 12

    // Monthly compound interest rate
    private val monthlyRate: Double = if (annualReturns > 0.0) (annualReturns / 100.0) / 12.0 else 0.0

    // Projected Corpus at Superannuation formula:
    // Future Value of Recurring Monthly Investment (SIP) + Future Value of Initial Lumpsum
    val projectedCorpusAtSuperannuation: Double = run {
        if (totalMonths <= 0) return@run existingCorpus

        val fvExisting = if (monthlyRate > 0.0) {
            existingCorpus * (1.0 + monthlyRate).pow(totalMonths.toDouble())
        } else {
            existingCorpus
        }

        val fvSip = if (monthlyRate > 0.0) {
            monthlyContribution * ((1.0 + monthlyRate).pow(totalMonths.toDouble()) - 1.0) * (1.0 + monthlyRate) / monthlyRate
        } else {
            monthlyContribution * totalMonths
        }

        fvExisting + fvSip
    }

    val totalInvestedPrincipal: Double = (monthlyContribution * totalMonths) + existingCorpus

    val totalInterestGains: Double = (projectedCorpusAtSuperannuation - totalInvestedPrincipal).coerceAtLeast(0.0)

    // 40% Mandatory Annuity Component (or custom percentage e.g., 80% for VRS)
    val annuityComponent: Double = projectedCorpusAtSuperannuation * (annuityRatioPercent / 100.0)

    // 60% Lump-Sum Withdrawal Estimate (Tax-free under Section 10(12A))
    val lumpSumWithdrawalEstimate: Double = projectedCorpusAtSuperannuation * (lumpSumRatioPercent / 100.0)

    // Expected Monthly Pension from Annuity
    val estimatedMonthlyAnnuityPension: Double = (annuityComponent * (annuityRatePercent / 100.0)) / 12.0

    companion object {
        fun calculate(
            currentAge: Int = 30,
            retirementAge: Int = 60,
            monthlyContribution: Double = 10000.0,
            annualReturns: Double = 10.0,
            existingCorpus: Double = 0.0,
            annuityRatioPercent: Double = 40.0,
            lumpSumRatioPercent: Double = 60.0,
            annuityRatePercent: Double = 6.5
        ): NpsCalculatorEngine {
            return NpsCalculatorEngine(
                currentAge = currentAge,
                retirementAge = retirementAge,
                monthlyContribution = monthlyContribution,
                annualReturns = annualReturns,
                existingCorpus = existingCorpus,
                annuityRatioPercent = annuityRatioPercent,
                lumpSumRatioPercent = lumpSumRatioPercent,
                annuityRatePercent = annuityRatePercent
            )
        }
    }
}
