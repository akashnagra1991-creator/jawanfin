package com.example.model

enum class ForceType(
    val displayName: String,
    val defaultRetirementAge: Int,
    val isDefenceTriService: Boolean = false,
    val defaultMsp: Double = 0.0
) {
    INDIAN_ARMY("Indian Army", 54, isDefenceTriService = true, defaultMsp = 5200.0),
    INDIAN_NAVY("Indian Navy", 54, isDefenceTriService = true, defaultMsp = 5200.0),
    INDIAN_AIR_FORCE("Indian Air Force", 54, isDefenceTriService = true, defaultMsp = 5200.0),
    CRPF("CRPF (Central Reserve Police)", 60, isDefenceTriService = false, defaultMsp = 0.0),
    BSF("BSF (Border Security Force)", 60, isDefenceTriService = false, defaultMsp = 0.0),
    CISF("CISF (Central Industrial Security)", 60, isDefenceTriService = false, defaultMsp = 0.0),
    ITBP("ITBP (Indo-Tibetan Border Police)", 60, isDefenceTriService = false, defaultMsp = 0.0),
    SSB("SSB (Sashastra Seema Bal)", 60, isDefenceTriService = false, defaultMsp = 0.0),
    ASSAM_RIFLES("Assam Rifles", 60, isDefenceTriService = false, defaultMsp = 0.0),
    STATE_POLICE("State Police Force", 60, isDefenceTriService = false, defaultMsp = 0.0),
    CENTRAL_GOVT("Central Govt Employee", 60, isDefenceTriService = false, defaultMsp = 0.0),
    CUSTOM("Other / Custom Rule", 60, isDefenceTriService = false, defaultMsp = 0.0)
}

enum class RankCategory(val title: String) {
    DEFENCE_JCO_OR("Armed Forces - JCOs / Other Ranks"),
    DEFENCE_OFFICER("Armed Forces - Commissioned Officers"),
    CAPF_SUBORDINATE("CAPF / Police - Subordinate Officers & Jawan"),
    CAPF_GAZETTED("CAPF / Police - Gazetted Officers")
}

enum class PensionScheme(val title: String, val badge: String, val description: String) {
    OPS("OPS (7th CPC)", "Defined Benefit", "50% of Last Basic + MSP + Dearness Relief + Commutation Lump Sum"),
    NPS("NPS (National Pension)", "Defined Contribution", "Accumulated Corpus + 60% Tax-Free Lump Sum + Annuity Monthly Pension")
}

enum class RetirementExitType(val title: String, val defaultMinAnnuityPercent: Double, val defaultMaxLumpSumPercent: Double) {
    SUPERANNUATION("Superannuation (Age 60 / Normal)", 40.0, 60.0),
    VRS_PREMATURE("Voluntary Retirement (VRS / Premature)", 80.0, 20.0)
}

data class NpsCalculationResult(
    val currentAge: Int,
    val retirementAge: Int,
    val yearsRemaining: Int,
    val totalServiceYears: Int,
    val exitType: RetirementExitType,
    val monthlyBasicPay: Double,
    val dearnessAllowancePercent: Double,
    val monthlyEmployeeContribution: Double, // 10%
    val monthlyGovtContribution: Double,     // 14%
    val totalMonthlyContribution: Double,    // 24%
    val existingNpsCorpus: Double,
    val expectedAnnualReturnPercent: Double,
    val expectedSalaryGrowthPercent: Double,
    val projectedNpsCorpus: Double,
    val totalEmployeeInvested: Double,
    val totalGovtInvested: Double,
    val totalEstimatedGains: Double,
    val annuityPercent: Double,
    val lumpSumPercent: Double,
    val annuityRatePercent: Double,
    val annuityCorpusAmount: Double,
    val lumpSumCorpusAmount: Double,
    val estimatedMonthlyPension: Double,
    val gratuityDcrg: Double,
    val leaveEncashmentAmount: Double,
    val totalRetirementLumpSum: Double
)

data class ArmedForcesRank(
    val id: String,
    val title: String,
    val category: RankCategory,
    val payLevel: String,
    val payMatrixRange: String,
    val defaultBasicPay: Double,
    val standardMsp: Double,
    val typicalServiceYears: Int = 20,
    val maxCommutationPercent: Double = 50.0
)

data class RetirementDateResult(
    val retirementDateStr: String,
    val yearsRemaining: Int,
    val monthsRemaining: Int,
    val daysRemaining: Int,
    val completedYears: Int,
    val completedMonths: Int,
    val totalServiceYears: Int,
    val progressFraction: Float // 0.0 to 1.0
)

data class PensionCalculationResult(
    val rankTitle: String,
    val payLevel: String,
    val lastBasicPay: Double,
    val militaryServicePay: Double,
    val qualifyingYears: Int,
    val dearnessReliefPercent: Double,
    val commutationPercent: Double,
    val commutationFactor: Double,
    val leaveEncashmentDays: Int,
    // Output metrics
    val basicPensionFull: Double,
    val commutedPensionPerMonth: Double,
    val dearnessReliefPerMonth: Double,
    val netMonthlyPensionInHand: Double,
    val commutationLumpSum: Double,
    val gratuityDcrg: Double,
    val leaveEncashmentAmount: Double,
    val totalRetirementLumpSum: Double
)

data class NetWorthData(
    val bankSavings: Double = 350000.0,
    val cashOnHand: Double = 50000.0,
    val gpfBalance: Double = 450000.0,
    val npsBalance: Double = 600000.0,
    val ppfBalance: Double = 200000.0,
    val mutualFunds: Double = 200000.0,
    val goldValue: Double = 300000.0,
    val propertyValue: Double = 0.0,
    val licOrInsurancePremium: Double = 150000.0,
    // Liabilities
    val homeLoan: Double = 0.0,
    val personalLoan: Double = 200000.0,
    val vehicleLoan: Double = 100000.0
) {
    val totalAssets: Double
        get() = bankSavings + cashOnHand + gpfBalance + npsBalance + ppfBalance + mutualFunds + goldValue + propertyValue + licOrInsurancePremium

    val totalLiabilities: Double
        get() = homeLoan + personalLoan + vehicleLoan

    val netWorth: Double
        get() = totalAssets - totalLiabilities
}

data class CorpusScenario(
    val name: String,
    val annualReturnRate: Double,
    val totalInvested: Double,
    val estimatedReturns: Double,
    val totalFutureValue: Double
)

data class FinancialFreedomResult(
    val currentMonthlyExpense: Double,
    val inflationAdjustedExpense: Double,
    val expectedMonthlyPension: Double,
    val monthlyShortfall: Double,
    val requiredCorpus: Double,
    val projectedCorpus: Double,
    val gapAmount: Double, // Negative if shortfall, positive if surplus
    val freedomPercentage: Int, // e.g. 72%
    val additionalMonthlySipRequired: Double
)

data class ReadinessPillar(
    val title: String,
    val score: Int, // 0 to 100
    val weight: Double,
    val observation: String,
    val recommendation: String
)

data class ReadinessScoreResult(
    val overallScore: Int, // 0 to 100
    val status: String, // "Strong", "Needs Attention", "Significant Shortfall"
    val pillars: List<ReadinessPillar>,
    val topRecommendation: String
)

data class UserProfile(
    val name: String = "Capt. Akash Sharma",
    val forceType: ForceType = ForceType.INDIAN_ARMY,
    val rankId: String = "captain",
    val rankTitle: String = "Capt.",
    val serviceNumber: String = "IC-78241M",
    val email: String = "akashnagra1991@gmail.com",
    val birthYear: Int = 1988,
    val birthMonth: Int = 6, // 1-indexed (June)
    val birthDay: Int = 15,
    val joinYear: Int = 2010,
    val joinMonth: Int = 7,
    val joinDay: Int = 1,
    val superannuationAge: Int = 54,
    // Monthly SIP and Investment inputs
    val currentMonthlySip: Double = 35000.0,
    val annualStepUpPercent: Double = 10.0,
    val currentMonthlyExpense: Double = 50000.0,
    val expectedInflationRate: Double = 6.0,
    val expectedMonthlyPension: Double = 48500.0,
    val expectedReturnConservative: Double = 8.0,
    val expectedReturnBalanced: Double = 10.5,
    val expectedReturnOptimistic: Double = 12.5
)
