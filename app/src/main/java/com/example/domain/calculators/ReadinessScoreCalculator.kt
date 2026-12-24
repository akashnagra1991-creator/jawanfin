package com.example.domain.calculators

import com.example.model.NetWorthData
import com.example.model.ReadinessPillar
import com.example.model.ReadinessScoreResult

object ReadinessScoreCalculator {

    fun calculateScore(
        projectedCorpus: Double,
        requiredCorpus: Double,
        netWorthData: NetWorthData,
        monthlyExpense: Double,
        monthlySip: Double,
        yearsRemaining: Int
    ): ReadinessScoreResult {
        // Pillar 1: Corpus Adequacy (Weight 40%)
        val corpusCoverage = if (requiredCorpus > 0) (projectedCorpus / requiredCorpus).coerceIn(0.0, 1.2) else 1.0
        val corpusScore = (corpusCoverage * 100 / 1.2 * 1.2).toInt().coerceIn(0, 100)
        val corpusObs = if (projectedCorpus >= requiredCorpus) "Projected corpus fully covers estimated retirement needs." else "Projected corpus covers ${(corpusCoverage * 100).toInt()}% of target."
        val corpusRec = if (projectedCorpus >= requiredCorpus) "Maintain current SIP discipline." else "Step up monthly SIP by 10% or bridge the shortfall."

        // Pillar 2: Debt Health (Weight 20%)
        val debtRatio = if (netWorthData.totalAssets > 0) (netWorthData.totalLiabilities / netWorthData.totalAssets) else 0.0
        val debtScore = when {
            debtRatio <= 0.15 -> 100
            debtRatio <= 0.35 -> 75
            debtRatio <= 0.55 -> 45
            else -> 20
        }
        val debtObs = "Liabilities account for ${(debtRatio * 100).toInt()}% of total assets."
        val debtRec = if (debtRatio > 0.20) "Prioritize clearing high-interest personal/vehicle loans." else "Debt load is well under control."

        // Pillar 3: Liquid Emergency Reserve (Weight 15%)
        val liquidCash = netWorthData.bankSavings + netWorthData.cashOnHand
        val monthsCovered = if (monthlyExpense > 0) liquidCash / monthlyExpense else 6.0
        val emergencyScore = when {
            monthsCovered >= 6.0 -> 100
            monthsCovered >= 3.0 -> 70
            monthsCovered >= 1.0 -> 40
            else -> 15
        }
        val emergencyObs = "${String.format("%.1f", monthsCovered)} months of living expenses held in liquid funds."
        val emergencyRec = if (monthsCovered < 6.0) "Build emergency buffer to at least 6 months of household expenses." else "Liquid reserve is solid."

        // Pillar 4: Savings & Investment Rate (Weight 15%)
        val savingsRate = if (monthlyExpense > 0) monthlySip / (monthlyExpense + monthlySip) else 0.3
        val savingsScore = when {
            savingsRate >= 0.35 -> 100
            savingsRate >= 0.20 -> 80
            savingsRate >= 0.10 -> 50
            else -> 25
        }
        val savingsObs = "Saving approx ${(savingsRate * 100).toInt()}% of estimated monthly outlay."
        val savingsRec = if (savingsRate < 0.25) "Target saving at least 25-30% of monthly income into growth assets." else "Strong savings discipline."

        // Pillar 5: Compounding Runway (Weight 10%)
        val runwayScore = when {
            yearsRemaining >= 15 -> 100
            yearsRemaining >= 10 -> 85
            yearsRemaining >= 5 -> 65
            else -> 45
        }
        val runwayObs = "$yearsRemaining years of compounding time before superannuation."
        val runwayRec = if (yearsRemaining < 5) "Shift capital gradually towards capital preservation and debt funds." else "Leverage equity mutual funds to beat long-term inflation."

        val pillars = listOf(
            ReadinessPillar("Corpus Adequacy", corpusScore, 0.40, corpusObs, corpusRec),
            ReadinessPillar("Debt Management", debtScore, 0.20, debtObs, debtRec),
            ReadinessPillar("Emergency Reserve", emergencyScore, 0.15, emergencyObs, emergencyRec),
            ReadinessPillar("Investment Rate", savingsScore, 0.15, savingsObs, savingsRec),
            ReadinessPillar("Runway & Time", runwayScore, 0.10, runwayObs, runwayRec)
        )

        val weightedScore = pillars.sumOf { it.score * it.weight }.toInt().coerceIn(0, 100)

        val status = when {
            weightedScore >= 75 -> "Strong"
            weightedScore >= 50 -> "Needs Attention"
            else -> "Significant Shortfall"
        }

        val topRec = if (corpusScore < 75) corpusRec else if (debtScore < 75) debtRec else emergencyRec

        return ReadinessScoreResult(
            overallScore = weightedScore,
            status = status,
            pillars = pillars,
            topRecommendation = topRec
        )
    }
}
