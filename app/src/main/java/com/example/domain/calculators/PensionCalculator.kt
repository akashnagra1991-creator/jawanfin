package com.example.domain.calculators

import com.example.model.ArmedForcesRank
import com.example.model.NpsCalculationResult
import com.example.model.PensionCalculationResult
import com.example.model.RetirementExitType
import kotlin.math.roundToInt

object PensionCalculator {

    /**
     * Standard Central Civil Services & Armed Forces Commutation Factor Table
     * (Commutation values based on age next birthday)
     */
    fun getCommutationFactorForAge(age: Int): Double {
        return when {
            age <= 36 -> 9.187
            age == 37 -> 9.186
            age == 38 -> 9.184
            age == 39 -> 9.180
            age == 40 -> 9.175
            age == 41 -> 9.169
            age == 42 -> 9.160
            age == 43 -> 9.148
            age == 44 -> 9.133
            age == 45 -> 9.075
            age == 46 -> 9.004
            age == 47 -> 8.943
            age == 48 -> 8.877
            age == 49 -> 8.808
            age == 50 -> 8.736
            age == 51 -> 8.659
            age == 52 -> 8.578
            age == 53 -> 8.494
            age == 54 -> 8.407
            age == 55 -> 8.316
            age == 56 -> 8.222
            age == 57 -> 8.124
            age == 58 -> 8.023
            age == 59 -> 7.918
            age == 60 -> 8.194 // Standard 60-year retirement purchase factor
            age in 61..65 -> 7.800 - (age - 61) * 0.15
            else -> 7.000
        }
    }

    /**
     * Compute comprehensive Armed Forces & CAPF Pension, Commutation, Gratuity, and Leave Encashment
     */
    fun calculatePension(
        rank: ArmedForcesRank,
        basicPay: Double = rank.defaultBasicPay,
        militaryServicePay: Double = rank.standardMsp,
        qualifyingServiceYears: Int = rank.typicalServiceYears,
        dearnessReliefPercent: Double = 50.0,
        commutationPercent: Double = 50.0,
        retirementAge: Int = 54,
        leaveEncashmentDays: Int = 300
    ): PensionCalculationResult {
        val safeBasic = basicPay.coerceAtLeast(18000.0)
        val safeMsp = militaryServicePay.coerceAtLeast(0.0)
        val safeQs = qualifyingServiceYears.coerceIn(10, 40)
        val safeDrPercent = dearnessReliefPercent.coerceIn(0.0, 100.0)
        val safeCommutationPercent = commutationPercent.coerceIn(0.0, rank.maxCommutationPercent)
        val safeLeaveDays = leaveEncashmentDays.coerceIn(0, 300)

        // 1. Pay Elements for Pension Calculation
        val totalEmoluments = safeBasic + safeMsp

        // 2. Full Basic Pension (50% of emoluments for 20+ years service, or proportional)
        val serviceRatio = if (safeQs >= 20) 1.0 else (safeQs / 20.0).coerceAtLeast(0.5)
        val basicPensionFull = (totalEmoluments * 0.5) * serviceRatio

        // 3. Commutation calculations
        val commutedPensionPerMonth = (basicPensionFull * (safeCommutationPercent / 100.0))
        val commutationFactor = getCommutationFactorForAge(retirementAge)
        val commutationLumpSum = commutedPensionPerMonth * 12.0 * commutationFactor

        // 4. Dearness Relief (DR is paid on full basic pension even after commutation!)
        val dearnessReliefPerMonth = basicPensionFull * (safeDrPercent / 100.0)

        // 5. Net Monthly Pension in Hand (Reduced Basic + Full DR)
        val netMonthlyPensionInHand = (basicPensionFull - commutedPensionPerMonth) + dearnessReliefPerMonth

        // 6. Retirement Gratuity (DCRG)
        // Formula: 1/4 of emoluments (Pay + MSP + DA) for each completed 6-month period (i.e. 0.5 * QS years)
        val daOnEmoluments = totalEmoluments * (safeDrPercent / 100.0)
        val dcrgEmoluments = totalEmoluments + daOnEmoluments
        val rawGratuity = dcrgEmoluments * (safeQs * 0.5)
        // Max limit under 7th CPC (raised to 25 Lakhs when DA reaches 50%)
        val maxGratuityCap = if (safeDrPercent >= 50.0) 2500000.0 else 2000000.0
        val gratuityDcrg = rawGratuity.coerceAtMost(maxGratuityCap)

        // 7. Leave Encashment (Pay + MSP + DA for up to 300 days)
        val leaveEncashmentAmount = (dcrgEmoluments * (safeLeaveDays / 30.0))

        // 8. Total Lump Sum Corpus at Superannuation / Discharge
        val totalRetirementLumpSum = commutationLumpSum + gratuityDcrg + leaveEncashmentAmount

        return PensionCalculationResult(
            rankTitle = rank.title,
            payLevel = rank.payLevel,
            lastBasicPay = safeBasic,
            militaryServicePay = safeMsp,
            qualifyingYears = safeQs,
            dearnessReliefPercent = safeDrPercent,
            commutationPercent = safeCommutationPercent,
            commutationFactor = commutationFactor,
            leaveEncashmentDays = safeLeaveDays,
            basicPensionFull = basicPensionFull,
            commutedPensionPerMonth = commutedPensionPerMonth,
            dearnessReliefPerMonth = dearnessReliefPerMonth,
            netMonthlyPensionInHand = netMonthlyPensionInHand,
            commutationLumpSum = commutationLumpSum,
            gratuityDcrg = gratuityDcrg,
            leaveEncashmentAmount = leaveEncashmentAmount,
            totalRetirementLumpSum = totalRetirementLumpSum
        )
    }

    /**
     * Compute comprehensive NPS (National Pension System) Corpus, Annuity Monthly Pension,
     * Lump Sum Payout, and Terminal Benefits at Superannuation or VRS.
     */
    fun calculateNpsPension(
        currentAge: Int = 35,
        joiningAge: Int = 23,
        retirementAge: Int = 60,
        exitType: RetirementExitType = RetirementExitType.SUPERANNUATION,
        basicPay: Double = 56100.0,
        dearnessAllowancePercent: Double = 50.0,
        existingNpsCorpus: Double = 500000.0,
        expectedAnnualReturnPercent: Double = 10.0,
        expectedSalaryGrowthPercent: Double = 5.0,
        annuityPercent: Double = 40.0,
        annuityRatePercent: Double = 6.5,
        leaveEncashmentDays: Int = 300
    ): NpsCalculationResult {
        val safeCurrentAge = currentAge.coerceIn(18, 70)
        val safeJoiningAge = joiningAge.coerceIn(18, safeCurrentAge)
        val safeRetirementAge = retirementAge.coerceIn(safeCurrentAge, 70)
        val yearsRemaining = (safeRetirementAge - safeCurrentAge).coerceAtLeast(0)
        val totalServiceYears = (safeRetirementAge - safeJoiningAge).coerceAtLeast(0)

        val safeBasic = basicPay.coerceAtLeast(18000.0)
        val safeDa = dearnessAllowancePercent.coerceIn(0.0, 100.0)
        val safeExistingCorpus = existingNpsCorpus.coerceAtLeast(0.0)
        val safeReturnRate = expectedAnnualReturnPercent.coerceIn(4.0, 20.0) / 100.0
        val safeSalaryGrowth = expectedSalaryGrowthPercent.coerceIn(0.0, 15.0) / 100.0
        val safeAnnuityRate = annuityRatePercent.coerceIn(3.0, 12.0)

        // Effective initial monthly contribution (Employee 10%, Govt 14% of Basic + DA)
        val initialEmoluments = safeBasic * (1.0 + safeDa / 100.0)
        val initialEmployeeContrib = initialEmoluments * 0.10
        val initialGovtContrib = initialEmoluments * 0.14
        val initialTotalContrib = initialEmployeeContrib + initialGovtContrib

        // Multi-year compound projection with annual step up
        var accumulatedCorpus = safeExistingCorpus
        var totalEmployeeInvested = 0.0
        var totalGovtInvested = 0.0
        var currentYearEmoluments = initialEmoluments

        val monthlyReturnRate = safeReturnRate / 12.0

        for (year in 0 until yearsRemaining) {
            val monthlyEmp = currentYearEmoluments * 0.10
            val monthlyGovt = currentYearEmoluments * 0.14
            val monthlyTotal = monthlyEmp + monthlyGovt

            for (m in 0 until 12) {
                accumulatedCorpus = (accumulatedCorpus + monthlyTotal) * (1.0 + monthlyReturnRate)
                totalEmployeeInvested += monthlyEmp
                totalGovtInvested += monthlyGovt
            }

            // Step up salary for subsequent years
            currentYearEmoluments *= (1.0 + safeSalaryGrowth)
        }

        if (yearsRemaining == 0) {
            accumulatedCorpus = safeExistingCorpus
        }

        val totalInvestedCombined = safeExistingCorpus + totalEmployeeInvested + totalGovtInvested
        val totalEstimatedGains = (accumulatedCorpus - totalInvestedCombined).coerceAtLeast(0.0)

        // Validate Annuity and Lump sum based on exitType
        val minAnnuity = if (exitType == RetirementExitType.VRS_PREMATURE) 80.0 else 40.0
        val maxLumpSum = if (exitType == RetirementExitType.VRS_PREMATURE) 20.0 else 60.0

        val effectiveAnnuityPercent = annuityPercent.coerceIn(minAnnuity, 100.0)
        val effectiveLumpSumPercent = (100.0 - effectiveAnnuityPercent).coerceIn(0.0, maxLumpSum)

        val annuityCorpusAmount = accumulatedCorpus * (effectiveAnnuityPercent / 100.0)
        val lumpSumCorpusAmount = accumulatedCorpus * (effectiveLumpSumPercent / 100.0)

        // Monthly Pension from Annuity (Monthly payout = Annuity Corpus * rate / 12)
        val estimatedMonthlyPension = (annuityCorpusAmount * (safeAnnuityRate / 100.0)) / 12.0

        // Terminal Gratuity & Leave Encashment under NPS
        val finalEmolumentsWithDa = currentYearEmoluments
        val rawGratuity = finalEmolumentsWithDa * (totalServiceYears * 0.5)
        val maxGratuityCap = if (safeDa >= 50.0) 2500000.0 else 2000000.0
        val gratuityDcrg = rawGratuity.coerceAtMost(maxGratuityCap)

        val safeLeaveDays = leaveEncashmentDays.coerceIn(0, 300)
        val leaveEncashmentAmount = (finalEmolumentsWithDa * (safeLeaveDays / 30.0))

        val totalRetirementLumpSum = lumpSumCorpusAmount + gratuityDcrg + leaveEncashmentAmount

        return NpsCalculationResult(
            currentAge = safeCurrentAge,
            retirementAge = safeRetirementAge,
            yearsRemaining = yearsRemaining,
            totalServiceYears = totalServiceYears,
            exitType = exitType,
            monthlyBasicPay = safeBasic,
            dearnessAllowancePercent = safeDa,
            monthlyEmployeeContribution = initialEmployeeContrib,
            monthlyGovtContribution = initialGovtContrib,
            totalMonthlyContribution = initialTotalContrib,
            existingNpsCorpus = safeExistingCorpus,
            expectedAnnualReturnPercent = expectedAnnualReturnPercent,
            expectedSalaryGrowthPercent = expectedSalaryGrowthPercent,
            projectedNpsCorpus = accumulatedCorpus,
            totalEmployeeInvested = totalEmployeeInvested,
            totalGovtInvested = totalGovtInvested,
            totalEstimatedGains = totalEstimatedGains,
            annuityPercent = effectiveAnnuityPercent,
            lumpSumPercent = effectiveLumpSumPercent,
            annuityRatePercent = safeAnnuityRate,
            annuityCorpusAmount = annuityCorpusAmount,
            lumpSumCorpusAmount = lumpSumCorpusAmount,
            estimatedMonthlyPension = estimatedMonthlyPension,
            gratuityDcrg = gratuityDcrg,
            leaveEncashmentAmount = leaveEncashmentAmount,
            totalRetirementLumpSum = totalRetirementLumpSum
        )
    }
}
