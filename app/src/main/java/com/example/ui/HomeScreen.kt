package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.calculators.*
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.theme.*

/**
 * ForceFinanceHomeScreen
 * Modern, clean, professional FinTech application for Indian Armed Forces & Paramilitary personnel.
 */
@Composable
fun ForceFinanceHomeScreen(
    isDarkTheme: Boolean = false,
    onToggleTheme: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // User Profile tailored for Forces Personnel (loaded from preferences or default)
    var userProfile by remember {
        mutableStateOf(UserProfilePreferences.loadUserProfile(context))
    }

    // Net Worth & Portfolio Assets
    var netWorthData by remember {
        mutableStateOf(
            NetWorthData(
                bankSavings = 400000.0,
                cashOnHand = 50000.0,
                gpfBalance = 650000.0,
                npsBalance = 850000.0,
                ppfBalance = 250000.0,
                mutualFunds = 350000.0,
                goldValue = 400000.0,
                personalLoan = 150000.0,
                vehicleLoan = 100000.0
            )
        )
    }

    // Active Navigation Tab
    var activeTab by remember { mutableStateOf("DECK") }

    // Savings Goals (loaded from preferences)
    var savingsGoals by remember {
        mutableStateOf(SavingsGoalsPreferences.loadGoals(context))
    }
    var showAddGoalModal by remember { mutableStateOf(false) }
    var editingGoal by remember { mutableStateOf<SavingsGoal?>(null) }
    var contributingGoal by remember { mutableStateOf<SavingsGoal?>(null) }
    var celebratedGoal by remember { mutableStateOf<SavingsGoal?>(null) }

    // Dialog state controllers
    var showProfileModal by remember { mutableStateOf(false) }
    var showRetirementDateModal by remember { mutableStateOf(false) }
    var showNetWorthModal by remember { mutableStateOf(false) }
    var showFreedomModal by remember { mutableStateOf(false) }
    var showReadinessModal by remember { mutableStateOf(false) }
    var showRulesInfoModal by remember { mutableStateOf(false) }

    // Calculation engines
    val retirementResult = remember(userProfile) {
        RetirementDateCalculator.calculateRetirement(
            birthYear = userProfile.birthYear,
            birthMonth = userProfile.birthMonth,
            birthDay = userProfile.birthDay,
            joinYear = userProfile.joinYear,
            joinMonth = userProfile.joinMonth,
            joinDay = userProfile.joinDay,
            retirementAge = userProfile.superannuationAge
        )
    }

    val yearsRemaining = retirementResult.yearsRemaining.coerceAtLeast(1)
    val currentInvestedCorpus = netWorthData.mutualFunds + netWorthData.gpfBalance + netWorthData.npsBalance

    val corpusBalanced = remember(userProfile, currentInvestedCorpus, yearsRemaining) {
        CorpusCalculator.calculateSipGrowth(
            initialCorpus = currentInvestedCorpus,
            initialMonthlySip = userProfile.currentMonthlySip,
            stepUpPercent = userProfile.annualStepUpPercent,
            years = yearsRemaining,
            annualReturnRate = userProfile.expectedReturnBalanced
        )
    }

    val freedomResult = remember(userProfile, corpusBalanced, yearsRemaining) {
        FinancialFreedomCalculator.calculateFreedom(
            currentMonthlyExpense = userProfile.currentMonthlyExpense,
            expectedInflationPercent = userProfile.expectedInflationRate,
            yearsToRetirement = yearsRemaining,
            expectedMonthlyPension = userProfile.expectedMonthlyPension,
            projectedRetirementCorpus = corpusBalanced.totalFutureValue
        )
    }

    val readinessResult = remember(corpusBalanced, freedomResult, netWorthData, userProfile, yearsRemaining) {
        ReadinessScoreCalculator.calculateScore(
            projectedCorpus = corpusBalanced.totalFutureValue,
            requiredCorpus = freedomResult.requiredCorpus,
            netWorthData = netWorthData,
            monthlyExpense = userProfile.currentMonthlyExpense,
            monthlySip = userProfile.currentMonthlySip,
            yearsRemaining = yearsRemaining
        )
    }

    val isSurplus = freedomResult.gapAmount >= 0
    val gapString = if (isSurplus) {
        "+${CurrencyFormatter.formatCompact(freedomResult.gapAmount)}"
    } else {
        CurrencyFormatter.formatCompact(freedomResult.gapAmount)
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(LightBackground),
        topBar = {
            FintechHeader(
                userProfile = userProfile,
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
                onProfileClick = { showProfileModal = true },
                onInfoClick = { showRulesInfoModal = true }
            )
        },
        bottomBar = {
            FintechBottomNav(
                currentTab = activeTab,
                onTabSelected = { activeTab = it }
            )
        },
        containerColor = LightBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(2.dp))

            when (activeTab) {
                // Tab 1: Overview / Deck
                "DECK" -> {
                    // 1. Hero Net Worth Balance Card
                    FintechHeroPortfolioCard(
                        netWorthData = netWorthData,
                        onManageVault = { activeTab = "VAULT" },
                        onOpenAudit = { showReadinessModal = true },
                        onSimulateSip = { activeTab = "SIP" },
                        onViewPension = { activeTab = "PENSION" }
                    )

                    // 2. Savings Goals & Financial Targets (Circular Progress Indicators)
                    FintechSavingsGoalsCard(
                        goals = savingsGoals,
                        onAddGoalClick = {
                            editingGoal = null
                            showAddGoalModal = true
                        },
                        onEditGoalClick = { goal ->
                            editingGoal = goal
                            showAddGoalModal = true
                        },
                        onDeleteGoalClick = { goalId ->
                            savingsGoals = SavingsGoalsPreferences.deleteGoal(context, goalId)
                        },
                        onContributeGoalClick = { goal ->
                            contributingGoal = goal
                        },
                        onCelebrateGoalClick = { goal ->
                            celebratedGoal = goal
                        }
                    )

                    // 3. Career & Retirement Horizon Timeline
                    FintechRetirementHorizonCard(
                        userProfile = userProfile,
                        retirementResult = retirementResult,
                        onClick = { showRetirementDateModal = true }
                    )

                    // 3. Financial Freedom Readiness Score
                    FintechReadinessScoreCard(
                        readinessResult = readinessResult,
                        corpusBalanced = corpusBalanced,
                        freedomResult = freedomResult,
                        isSurplus = isSurplus,
                        gapFormattedStr = gapString,
                        onAuditClick = { showReadinessModal = true }
                    )

                    // 4. Pension & Cashflow Snapshot
                    FintechPensionAndCashflowCard(
                        userProfile = userProfile,
                        onPensionClick = { activeTab = "PENSION" },
                        onVaultClick = { activeTab = "VAULT" }
                    )

                    // 5. Asset Allocation Distribution
                    FintechAssetAllocationCard(
                        netWorthData = netWorthData,
                        onManageVault = { activeTab = "VAULT" }
                    )

                    // 6. Strategic Advice Carousel
                    FinancialTipsCarousel()
                }

                // Tab 2: Pension & 7th CPC
                "PENSION" -> {
                    PensionCalculatorSection(
                        currentForceType = userProfile.forceType,
                        onPensionCalculated = { _ -> },
                        onApplyToProfile = { monthlyPension ->
                            val updated = userProfile.copy(expectedMonthlyPension = monthlyPension)
                            userProfile = updated
                            UserProfilePreferences.saveUserProfile(context, updated)
                        }
                    )
                }

                // Tab 3: Wealth & SIP Launchpad
                "SIP" -> {
                    FintechSipEngine(
                        initialMonthlySip = userProfile.currentMonthlySip,
                        initialStepUp = userProfile.annualStepUpPercent,
                        yearsRemaining = yearsRemaining,
                        currentInvestedCorpus = currentInvestedCorpus,
                        onSipChanged = { sip ->
                            val updated = userProfile.copy(currentMonthlySip = sip)
                            userProfile = updated
                            UserProfilePreferences.saveUserProfile(context, updated)
                        },
                        onStepUpChanged = { stepUp ->
                            val updated = userProfile.copy(annualStepUpPercent = stepUp)
                            userProfile = updated
                            UserProfilePreferences.saveUserProfile(context, updated)
                        }
                    )
                }

                // Tab 4: Vault & Portfolio Assets
                "VAULT" -> {
                    FintechVaultView(
                        netWorthData = netWorthData,
                        onEditVaultClick = { showNetWorthModal = true }
                    )
                }

                // Tab 5: Intel & Defense Rules
                "INTEL" -> {
                    FintechIntelView()
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    // Modal Dialogs
    if (showProfileModal) {
        PersonnelProfileModal(
            profile = userProfile,
            onSave = { updatedProfile ->
                userProfile = updatedProfile
                UserProfilePreferences.saveUserProfile(context, updatedProfile)
                showProfileModal = false
            },
            onDismiss = { showProfileModal = false }
        )
    }

    if (showRetirementDateModal) {
        RetirementDateModal(
            profile = userProfile,
            onSave = { updatedProfile ->
                userProfile = updatedProfile
                UserProfilePreferences.saveUserProfile(context, updatedProfile)
                showRetirementDateModal = false
            },
            onDismiss = { showRetirementDateModal = false }
        )
    }

    if (showNetWorthModal) {
        NetWorthModal(
            netWorthData = netWorthData,
            onSave = { updatedData ->
                netWorthData = updatedData
                showNetWorthModal = false
            },
            onDismiss = { showNetWorthModal = false }
        )
    }

    if (showFreedomModal) {
        FreedomSimulationModal(
            freedomResult = freedomResult,
            userProfile = userProfile,
            onDismiss = { showFreedomModal = false }
        )
    }

    if (showReadinessModal) {
        ReadinessScoreAuditModal(
            readinessResult = readinessResult,
            onDismiss = { showReadinessModal = false }
        )
    }

    if (showRulesInfoModal) {
        RulesDirectivesModal(
            onDismiss = { showRulesInfoModal = false }
        )
    }

    if (showAddGoalModal) {
        CreateOrEditSavingsGoalModal(
            existingGoal = editingGoal,
            onSave = { updatedGoal ->
                val wasCompletedBefore = editingGoal?.isCompleted == true
                savingsGoals = SavingsGoalsPreferences.upsertGoal(context, updatedGoal)
                showAddGoalModal = false
                editingGoal = null
                if (updatedGoal.isCompleted && !wasCompletedBefore) {
                    celebratedGoal = updatedGoal
                }
            },
            onDismiss = {
                showAddGoalModal = false
                editingGoal = null
            }
        )
    }

    contributingGoal?.let { goalToFund ->
        QuickContributeSavingsGoalModal(
            goal = goalToFund,
            onConfirmContribution = { depositAmt ->
                val prevAmount = goalToFund.currentAmount
                val newAmount = prevAmount + depositAmt
                savingsGoals = SavingsGoalsPreferences.addContribution(context, goalToFund.id, depositAmt)
                contributingGoal = null
                if (prevAmount < goalToFund.targetAmount && newAmount >= goalToFund.targetAmount) {
                    celebratedGoal = goalToFund.copy(currentAmount = newAmount)
                }
            },
            onDismiss = {
                contributingGoal = null
            }
        )
    }

    celebratedGoal?.let { goal ->
        GoalCompletionCelebrationDialog(
            goal = goal,
            onDismiss = { celebratedGoal = null }
        )
    }
}
