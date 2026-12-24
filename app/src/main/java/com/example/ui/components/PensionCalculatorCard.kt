package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.calculators.ArmedForcesRankCatalog
import com.example.domain.calculators.CurrencyFormatter
import com.example.domain.calculators.PensionCalculator
import com.example.model.*
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PensionCalculatorSection(
    currentForceType: ForceType,
    onPensionCalculated: (PensionCalculationResult) -> Unit,
    onApplyToProfile: (monthlyPension: Double) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedScheme by remember { mutableStateOf(PensionScheme.OPS) }
    var selectedForce by remember { mutableStateOf(currentForceType) }

    // OPS State
    val availableRanks = remember(selectedForce) {
        ArmedForcesRankCatalog.getRanksForForce(selectedForce)
    }
    var selectedRank by remember(availableRanks) {
        mutableStateOf(availableRanks.firstOrNull() ?: ArmedForcesRankCatalog.allRanks[2])
    }
    var basicPayInput by remember(selectedRank) {
        mutableStateOf(selectedRank.defaultBasicPay.toInt().toString())
    }
    var mspAmount by remember(selectedRank) {
        mutableStateOf(selectedRank.standardMsp)
    }
    var serviceYears by remember(selectedRank) {
        mutableStateOf(selectedRank.typicalServiceYears.toFloat())
    }
    var commutationPercent by remember(selectedRank) {
        mutableStateOf(if (selectedRank.maxCommutationPercent >= 50.0) 50.0f else 40.0f)
    }
    var dearnessReliefPercent by remember { mutableStateOf(50.0f) }
    var leaveDays by remember { mutableStateOf(300f) }
    var retirementAge by remember(selectedForce) {
        mutableStateOf(if (selectedForce.isDefenceTriService) 54 else 60)
    }

    // NPS State
    var npsExitType by remember { mutableStateOf(RetirementExitType.SUPERANNUATION) }
    var npsCurrentAge by remember { mutableStateOf(34f) }
    var npsJoiningAge by remember { mutableStateOf(23f) }
    var npsRetirementAge by remember { mutableStateOf(60f) }
    var npsBasicPayInput by remember { mutableStateOf("56100") }
    var npsDaPercent by remember { mutableStateOf(50.0f) }
    var npsExistingCorpusInput by remember { mutableStateOf("600000") }
    var npsExpectedReturnPercent by remember { mutableStateOf(10.0f) }
    var npsSalaryGrowthPercent by remember { mutableStateOf(5.0f) }
    var npsAnnuityPercent by remember(npsExitType) {
        mutableStateOf(if (npsExitType == RetirementExitType.VRS_PREMATURE) 80.0f else 40.0f)
    }
    var npsAnnuityYieldPercent by remember { mutableStateOf(6.5f) }
    var npsLeaveDays by remember { mutableStateOf(300f) }

    var rankDropdownExpanded by remember { mutableStateOf(false) }
    var forceDropdownExpanded by remember { mutableStateOf(false) }
    var showSuccessBanner by remember { mutableStateOf(false) }
    var syncedPensionAmount by remember { mutableStateOf(0.0) }

    val basicPayVal = basicPayInput.toDoubleOrNull() ?: selectedRank.defaultBasicPay
    val npsBasicPayVal = npsBasicPayInput.toDoubleOrNull() ?: 56100.0
    val npsExistingCorpusVal = npsExistingCorpusInput.toDoubleOrNull() ?: 0.0

    // OPS Calculation
    val opsPensionResult = remember(
        selectedRank, basicPayVal, mspAmount, serviceYears,
        dearnessReliefPercent, commutationPercent, retirementAge, leaveDays
    ) {
        PensionCalculator.calculatePension(
            rank = selectedRank,
            basicPay = basicPayVal,
            militaryServicePay = mspAmount,
            qualifyingServiceYears = serviceYears.toInt(),
            dearnessReliefPercent = dearnessReliefPercent.toDouble(),
            commutationPercent = commutationPercent.toDouble(),
            retirementAge = retirementAge,
            leaveEncashmentDays = leaveDays.toInt()
        )
    }

    // NPS Calculation
    val npsPensionResult = remember(
        npsCurrentAge, npsJoiningAge, npsRetirementAge, npsExitType,
        npsBasicPayVal, npsDaPercent, npsExistingCorpusVal,
        npsExpectedReturnPercent, npsSalaryGrowthPercent,
        npsAnnuityPercent, npsAnnuityYieldPercent, npsLeaveDays
    ) {
        PensionCalculator.calculateNpsPension(
            currentAge = npsCurrentAge.toInt(),
            joiningAge = npsJoiningAge.toInt(),
            retirementAge = npsRetirementAge.toInt(),
            exitType = npsExitType,
            basicPay = npsBasicPayVal,
            dearnessAllowancePercent = npsDaPercent.toDouble(),
            existingNpsCorpus = npsExistingCorpusVal,
            expectedAnnualReturnPercent = npsExpectedReturnPercent.toDouble(),
            expectedSalaryGrowthPercent = npsSalaryGrowthPercent.toDouble(),
            annuityPercent = npsAnnuityPercent.toDouble(),
            annuityRatePercent = npsAnnuityYieldPercent.toDouble(),
            leaveEncashmentDays = npsLeaveDays.toInt()
        )
    }

    LaunchedEffect(opsPensionResult, selectedScheme) {
        if (selectedScheme == PensionScheme.OPS) {
            onPensionCalculated(opsPensionResult)
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Scheme Segmented Controller Bar
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SELECT PENSION SYSTEM",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Slate600,
                        letterSpacing = 1.sp
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (selectedScheme == PensionScheme.OPS) Amber50 else ElectricCyanContainer
                    ) {
                        Text(
                            text = selectedScheme.badge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedScheme == PensionScheme.OPS) GoldDark else ElectricCyan,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            fontSize = 10.sp
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Slate100)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PensionScheme.values().forEach { scheme ->
                        val isSelected = selectedScheme == scheme
                        val tabBg by animateColorAsState(if (isSelected) TacticalNavy else Color.Transparent)
                        val tabTextColor by animateColorAsState(if (isSelected) Color.White else Slate700)

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(tabBg)
                                .clickable {
                                    selectedScheme = scheme
                                    showSuccessBanner = false
                                }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(if (scheme == PensionScheme.OPS) "🎖️" else "💼", fontSize = 14.sp)
                                Text(
                                    text = scheme.title,
                                    fontWeight = FontWeight.Bold,
                                    color = tabTextColor,
                                    fontSize = 12.5.sp
                                )
                            }
                        }
                    }
                }

                Text(
                    text = selectedScheme.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate600,
                    fontSize = 11.5.sp,
                    lineHeight = 16.sp
                )
            }
        }

        // Scheme Specific Views
        if (selectedScheme == PensionScheme.OPS) {
            OpsPensionCalculatorView(
                selectedForce = selectedForce,
                selectedRank = selectedRank,
                availableRanks = availableRanks,
                basicPayInput = basicPayInput,
                basicPayVal = basicPayVal,
                mspAmount = mspAmount,
                serviceYears = serviceYears,
                commutationPercent = commutationPercent,
                dearnessReliefPercent = dearnessReliefPercent,
                leaveDays = leaveDays,
                pensionResult = opsPensionResult,
                rankDropdownExpanded = rankDropdownExpanded,
                forceDropdownExpanded = forceDropdownExpanded,
                onForceChange = { selectedForce = it },
                onRankChange = { rank ->
                    selectedRank = rank
                    basicPayInput = rank.defaultBasicPay.toInt().toString()
                    mspAmount = rank.standardMsp
                    serviceYears = rank.typicalServiceYears.toFloat()
                },
                onBasicPayChange = { basicPayInput = it },
                onServiceYearsChange = { serviceYears = it },
                onCommutationChange = { commutationPercent = it },
                onDrChange = { dearnessReliefPercent = it },
                onLeaveDaysChange = { leaveDays = it },
                onForceDropdownToggle = { forceDropdownExpanded = it },
                onRankDropdownToggle = { rankDropdownExpanded = it },
                onApplyToProfile = {
                    onApplyToProfile(opsPensionResult.netMonthlyPensionInHand)
                    syncedPensionAmount = opsPensionResult.netMonthlyPensionInHand
                    showSuccessBanner = true
                }
            )
        } else {
            NpsPensionCalculatorView(
                selectedForce = selectedForce,
                npsExitType = npsExitType,
                currentAge = npsCurrentAge,
                joiningAge = npsJoiningAge,
                retirementAge = npsRetirementAge,
                basicPayInput = npsBasicPayInput,
                basicPayVal = npsBasicPayVal,
                daPercent = npsDaPercent,
                existingCorpusInput = npsExistingCorpusInput,
                expectedReturnPercent = npsExpectedReturnPercent,
                salaryGrowthPercent = npsSalaryGrowthPercent,
                annuityPercent = npsAnnuityPercent,
                annuityYieldPercent = npsAnnuityYieldPercent,
                leaveDays = npsLeaveDays,
                npsResult = npsPensionResult,
                forceDropdownExpanded = forceDropdownExpanded,
                onForceChange = { selectedForce = it },
                onForceDropdownToggle = { forceDropdownExpanded = it },
                onExitTypeChange = {
                    npsExitType = it
                    npsAnnuityPercent = if (it == RetirementExitType.VRS_PREMATURE) 80f else 40f
                },
                onCurrentAgeChange = { npsCurrentAge = it },
                onJoiningAgeChange = { npsJoiningAge = it },
                onRetirementAgeChange = { npsRetirementAge = it },
                onBasicPayChange = { npsBasicPayInput = it },
                onDaChange = { npsDaPercent = it },
                onExistingCorpusChange = { npsExistingCorpusInput = it },
                onExpectedReturnChange = { npsExpectedReturnPercent = it },
                onSalaryGrowthChange = { npsSalaryGrowthPercent = it },
                onAnnuityPercentChange = { npsAnnuityPercent = it },
                onAnnuityYieldChange = { npsAnnuityYieldPercent = it },
                onLeaveDaysChange = { npsLeaveDays = it },
                onApplyToProfile = {
                    onApplyToProfile(npsPensionResult.estimatedMonthlyPension)
                    syncedPensionAmount = npsPensionResult.estimatedMonthlyPension
                    showSuccessBanner = true
                }
            )
        }

        // Shared Success Banner
        AnimatedVisibility(visible = showSuccessBanner) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Emerald100,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("✅", fontSize = 18.sp)
                    Column {
                        Text(
                            text = "Target Synced Successfully!",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = CyberEmerald
                        )
                        Text(
                            text = "Applied ${CurrencyFormatter.format(syncedPensionAmount)}/mo to your Financial Freedom & Readiness Radar!",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate800,
                            fontSize = 11.5.sp
                        )
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------
// OPS PENSION CALCULATOR COMPONENT
// -------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OpsPensionCalculatorView(
    selectedForce: ForceType,
    selectedRank: ArmedForcesRank,
    availableRanks: List<ArmedForcesRank>,
    basicPayInput: String,
    basicPayVal: Double,
    mspAmount: Double,
    serviceYears: Float,
    commutationPercent: Float,
    dearnessReliefPercent: Float,
    leaveDays: Float,
    pensionResult: PensionCalculationResult,
    rankDropdownExpanded: Boolean,
    forceDropdownExpanded: Boolean,
    onForceChange: (ForceType) -> Unit,
    onRankChange: (ArmedForcesRank) -> Unit,
    onBasicPayChange: (String) -> Unit,
    onServiceYearsChange: (Float) -> Unit,
    onCommutationChange: (Float) -> Unit,
    onDrChange: (Float) -> Unit,
    onLeaveDaysChange: (Float) -> Unit,
    onForceDropdownToggle: (Boolean) -> Unit,
    onRankDropdownToggle: (Boolean) -> Unit,
    onApplyToProfile: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Spotlight Card: Net Monthly Pension in Hand
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(6.dp, shape = RoundedCornerShape(24.dp))
                .testTag("ops_pension_spotlight_card"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(TacticalNavy, TacticalNavyLight)
                            )
                        )
                        .padding(16.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "NET MONTHLY PENSION IN HAND",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = GoldLight,
                                letterSpacing = 0.8.sp,
                                modifier = Modifier.weight(1f).padding(end = 8.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = CyberEmeraldBright.copy(alpha = 0.22f)
                            ) {
                                Text(
                                    text = "Monthly Credit",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFD1FAE5),
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                                    fontSize = 10.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = CurrencyFormatter.format(pensionResult.netMonthlyPensionInHand),
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                fontSize = 30.sp
                            )
                            Text(
                                text = "/ month",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.75f),
                                modifier = Modifier.padding(bottom = 4.dp),
                                fontWeight = FontWeight.Medium
                            )
                        }

                        // Properly Aligned Breakdown Rows
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.Black.copy(alpha = 0.28f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Basic Pension (50%)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.85f),
                                        fontSize = 11.5.sp
                                    )
                                    Text(
                                        text = CurrencyFormatter.format(pensionResult.basicPensionFull),
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        softWrap = false
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Dearness Relief (+${dearnessReliefPercent.toInt()}% DR)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = CyberEmeraldBright.copy(alpha = 0.9f),
                                        fontSize = 11.5.sp
                                    )
                                    Text(
                                        text = "+${CurrencyFormatter.format(pensionResult.dearnessReliefPerMonth)}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = CyberEmeraldBright,
                                        fontSize = 12.sp,
                                        softWrap = false
                                    )
                                }
                                if (pensionResult.commutationPercent > 0) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Commutation Deducted (-${commutationPercent.toInt()}%)",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = GoldLight.copy(alpha = 0.9f),
                                            fontSize = 11.5.sp
                                        )
                                        Text(
                                            text = "-${CurrencyFormatter.format(pensionResult.commutedPensionPerMonth)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Bold,
                                            color = GoldLight,
                                            fontSize = 12.sp,
                                            softWrap = false
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Lump Sum Benefits Responsive Cards
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    if (maxWidth < 360.dp) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                PensionLumpSumCard(
                                    title = "Commutation",
                                    subtitle = "${commutationPercent.toInt()}% lump sum",
                                    amount = pensionResult.commutationLumpSum,
                                    bgColor = Amber50,
                                    accentColor = GoldDark,
                                    icon = "💰",
                                    modifier = Modifier.weight(1f)
                                )
                                PensionLumpSumCard(
                                    title = "Gratuity (DCRG)",
                                    subtitle = "${serviceYears.toInt()} Yrs QS",
                                    amount = pensionResult.gratuityDcrg,
                                    bgColor = Emerald50,
                                    accentColor = CyberEmerald,
                                    icon = "🛡️",
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            PensionLumpSumCard(
                                title = "Leave Encashment",
                                subtitle = "${leaveDays.toInt()} Days Accumulation",
                                amount = pensionResult.leaveEncashmentAmount,
                                bgColor = Indigo50,
                                accentColor = RoyalIndigo,
                                icon = "📜",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PensionLumpSumCard(
                                title = "Commutation",
                                subtitle = "${commutationPercent.toInt()}% lump sum",
                                amount = pensionResult.commutationLumpSum,
                                bgColor = Amber50,
                                accentColor = GoldDark,
                                icon = "💰",
                                modifier = Modifier.weight(1f)
                            )
                            PensionLumpSumCard(
                                title = "Gratuity (DCRG)",
                                subtitle = "${serviceYears.toInt()} Yrs QS",
                                amount = pensionResult.gratuityDcrg,
                                bgColor = Emerald50,
                                accentColor = CyberEmerald,
                                icon = "🛡️",
                                modifier = Modifier.weight(1f)
                            )
                            PensionLumpSumCard(
                                title = "Leave Encash",
                                subtitle = "${leaveDays.toInt()} Days",
                                amount = pensionResult.leaveEncashmentAmount,
                                bgColor = Indigo50,
                                accentColor = RoyalIndigo,
                                icon = "📜",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // Total Lump Sum Bounty Banner
                // Total Retirement Lump Sum Card with Non-Overflowing Responsive Layout
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Slate50)
                        .border(1.dp, LightBorder, RoundedCornerShape(14.dp))
                        .padding(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "TOTAL RETIREMENT LUMP SUM",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate600,
                                    fontSize = 10.sp
                                )
                                Text(
                                    text = CurrencyFormatter.format(pensionResult.totalRetirementLumpSum),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TacticalNavy,
                                    softWrap = false,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Button(
                            onClick = onApplyToProfile,
                            colors = ButtonDefaults.buttonColors(containerColor = CyberEmerald),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(38.dp)
                                .testTag("apply_ops_pension_button")
                        ) {
                            Text("⚡ Sync to Financial Freedom Target", fontWeight = FontWeight.Bold, fontSize = 11.5.sp, color = Color.White)
                        }
                    }
                }
            }
        }

        // Configuration Card with Compact Inputs
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "OPS SERVICE & PAY CONFIGURATION",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Slate700,
                    letterSpacing = 1.sp
                )

                // Force Selection Dropdown
                ExposedDropdownMenuBox(
                    expanded = forceDropdownExpanded,
                    onExpandedChange = { onForceDropdownToggle(!forceDropdownExpanded) }
                ) {
                    OutlinedTextField(
                        value = selectedForce.displayName,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Armed / Uniformed Branch", fontWeight = FontWeight.Bold) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = forceDropdownExpanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(TacticalNavy),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )
                    ExposedDropdownMenu(
                        expanded = forceDropdownExpanded,
                        onDismissRequest = { onForceDropdownToggle(false) }
                    ) {
                        ForceType.values().forEach { force ->
                            DropdownMenuItem(
                                text = { Text(force.displayName, fontWeight = FontWeight.SemiBold, color = Slate900) },
                                onClick = {
                                    onForceChange(force)
                                    onForceDropdownToggle(false)
                                }
                            )
                        }
                    }
                }

                // Rank Selection Dropdown
                ExposedDropdownMenuBox(
                    expanded = rankDropdownExpanded,
                    onExpandedChange = { onRankDropdownToggle(!rankDropdownExpanded) }
                ) {
                    OutlinedTextField(
                        value = "${selectedRank.title} (${selectedRank.payLevel})",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Rank & Pay Level", fontWeight = FontWeight.Bold) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = rankDropdownExpanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(TacticalNavy),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )
                    ExposedDropdownMenu(
                        expanded = rankDropdownExpanded,
                        onDismissRequest = { onRankDropdownToggle(false) }
                    ) {
                        availableRanks.forEach { rank ->
                            DropdownMenuItem(
                                text = {
                                    Column {
                                        Text(rank.title, fontWeight = FontWeight.Bold, color = Slate900)
                                        Text("${rank.payLevel} • ${rank.payMatrixRange}", fontSize = 11.sp, color = Slate600)
                                    }
                                },
                                onClick = {
                                    onRankChange(rank)
                                    onRankDropdownToggle(false)
                                }
                            )
                        }
                    }
                }

                // Last Basic Pay Input
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Last Basic Pay Drawn (7th CPC)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Slate900
                    )
                    OutlinedTextField(
                        value = basicPayInput,
                        onValueChange = { onBasicPayChange(it.filter { ch -> ch.isDigit() }) },
                        modifier = Modifier.fillMaxWidth().testTag("basic_pay_input"),
                        leadingIcon = { Text("₹", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = GoldDark) },
                        trailingIcon = {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Slate200,
                                modifier = Modifier.padding(end = 6.dp)
                            ) {
                                Text(
                                    text = CurrencyFormatter.formatCompact(basicPayVal),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TacticalNavy,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(TacticalNavy),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )

                    // Quick Step Chips
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(2000, 5000, 10000, -2000).forEach { delta ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Slate100,
                                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder)),
                                modifier = Modifier.clickable {
                                    val current = basicPayInput.toDoubleOrNull() ?: 0.0
                                    val next = (current + delta).coerceAtLeast(18000.0)
                                    onBasicPayChange(next.toInt().toString())
                                }
                            ) {
                                Text(
                                    text = if (delta > 0) "+₹${delta / 1000}k" else "-₹${-delta / 1000}k",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate700,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                // Military Service Pay (MSP)
                if (selectedForce.isDefenceTriService) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(GoldContainer)
                            .border(1.dp, GoldLight, RoundedCornerShape(12.dp))
                            .padding(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                Text("Military Service Pay (MSP)", fontWeight = FontWeight.Bold, color = GoldDark, fontSize = 12.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text("Counted in emoluments for Defence personnel", fontSize = 10.5.sp, color = Slate600, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            Text(
                                text = CurrencyFormatter.format(mspAmount),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = GoldDark,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                // Sliders Grid
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Qualifying Service Years
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Qualifying Years (QS)", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium, color = Slate800)
                            Text("${serviceYears.toInt()} Years", fontWeight = FontWeight.ExtraBold, color = TacticalNavy)
                        }
                        Slider(
                            value = serviceYears,
                            onValueChange = onServiceYearsChange,
                            valueRange = 15f..38f,
                            steps = 22,
                            colors = SliderDefaults.colors(
                                thumbColor = TacticalNavy,
                                activeTrackColor = TacticalNavy,
                                inactiveTrackColor = Slate200
                            )
                        )
                    }

                    // Commutation %
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Commutation Rate", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium, color = Slate800)
                            Text("${commutationPercent.toInt()}% (Max ${selectedRank.maxCommutationPercent.toInt()}%)", fontWeight = FontWeight.ExtraBold, color = GoldDark)
                        }
                        Slider(
                            value = commutationPercent,
                            onValueChange = onCommutationChange,
                            valueRange = 0f..selectedRank.maxCommutationPercent.toFloat(),
                            steps = 9,
                            colors = SliderDefaults.colors(
                                thumbColor = GoldDark,
                                activeTrackColor = GoldDark,
                                inactiveTrackColor = Slate200
                            )
                        )
                    }

                    // Dearness Relief %
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Dearness Relief (DR %)", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium, color = Slate800)
                            Text("${dearnessReliefPercent.toInt()}%", fontWeight = FontWeight.ExtraBold, color = CyberEmerald)
                        }
                        Slider(
                            value = dearnessReliefPercent,
                            onValueChange = onDrChange,
                            valueRange = 40f..65f,
                            steps = 24,
                            colors = SliderDefaults.colors(
                                thumbColor = CyberEmerald,
                                activeTrackColor = CyberEmerald,
                                inactiveTrackColor = Slate200
                            )
                        )
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------
// NPS (NATIONAL PENSION SYSTEM) CALCULATOR COMPONENT
// -------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NpsPensionCalculatorView(
    selectedForce: ForceType,
    npsExitType: RetirementExitType,
    currentAge: Float,
    joiningAge: Float,
    retirementAge: Float,
    basicPayInput: String,
    basicPayVal: Double,
    daPercent: Float,
    existingCorpusInput: String,
    expectedReturnPercent: Float,
    salaryGrowthPercent: Float,
    annuityPercent: Float,
    annuityYieldPercent: Float,
    leaveDays: Float,
    npsResult: NpsCalculationResult,
    forceDropdownExpanded: Boolean,
    onForceChange: (ForceType) -> Unit,
    onForceDropdownToggle: (Boolean) -> Unit,
    onExitTypeChange: (RetirementExitType) -> Unit,
    onCurrentAgeChange: (Float) -> Unit,
    onJoiningAgeChange: (Float) -> Unit,
    onRetirementAgeChange: (Float) -> Unit,
    onBasicPayChange: (String) -> Unit,
    onDaChange: (Float) -> Unit,
    onExistingCorpusChange: (String) -> Unit,
    onExpectedReturnChange: (Float) -> Unit,
    onSalaryGrowthChange: (Float) -> Unit,
    onAnnuityPercentChange: (Float) -> Unit,
    onAnnuityYieldChange: (Float) -> Unit,
    onLeaveDaysChange: (Float) -> Unit,
    onApplyToProfile: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Spotlight Card: NPS Estimated Monthly Pension & Total Corpus
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(6.dp, shape = RoundedCornerShape(24.dp))
                .testTag("nps_pension_spotlight_card"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Top Gradient Spotlight Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF0F3A5D), Color(0xFF0284C7))
                            )
                        )
                        .padding(16.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "ESTIMATED MONTHLY ANNUITY PENSION",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = ElectricCyanContainer,
                                letterSpacing = 0.8.sp
                            )
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color.White.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "${annuityYieldPercent.toInt()}% Annuity Yield",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                                    fontSize = 10.sp
                                )
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = CurrencyFormatter.format(npsResult.estimatedMonthlyPension),
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                fontSize = 30.sp
                            )
                            Text(
                                text = "/ month",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.75f),
                                modifier = Modifier.padding(bottom = 4.dp),
                                fontWeight = FontWeight.Medium
                            )
                        }

                        // Properly Aligned Breakdown Rows
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.Black.copy(alpha = 0.28f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Total Projected NPS Corpus",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.85f),
                                        fontSize = 11.5.sp
                                    )
                                    Text(
                                        text = CurrencyFormatter.format(npsResult.projectedNpsCorpus),
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        softWrap = false
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Annuity Mandatory (${npsResult.annuityPercent.toInt()}%)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = GoldLight.copy(alpha = 0.9f),
                                        fontSize = 11.5.sp
                                    )
                                    Text(
                                        text = CurrencyFormatter.format(npsResult.annuityCorpusAmount),
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldLight,
                                        fontSize = 12.sp,
                                        softWrap = false
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Lump Sum Withdrawal (${npsResult.lumpSumPercent.toInt()}%)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = CyberEmeraldBright.copy(alpha = 0.9f),
                                        fontSize = 11.5.sp
                                    )
                                    Text(
                                        text = CurrencyFormatter.format(npsResult.lumpSumCorpusAmount),
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold,
                                        color = CyberEmeraldBright,
                                        fontSize = 12.sp,
                                        softWrap = false
                                    )
                                }
                            }
                        }
                    }
                }

                // Lump Sum & Retirement Payouts Responsive Grid
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    if (maxWidth < 360.dp) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                PensionLumpSumCard(
                                    title = "NPS Lump Sum",
                                    subtitle = "${npsResult.lumpSumPercent.toInt()}% Tax-Free",
                                    amount = npsResult.lumpSumCorpusAmount,
                                    bgColor = ElectricCyanContainer,
                                    accentColor = ElectricCyan,
                                    icon = "💼",
                                    modifier = Modifier.weight(1f)
                                )
                                PensionLumpSumCard(
                                    title = "Gratuity (DCRG)",
                                    subtitle = "${npsResult.totalServiceYears} Yrs Service",
                                    amount = npsResult.gratuityDcrg,
                                    bgColor = Emerald50,
                                    accentColor = CyberEmerald,
                                    icon = "🛡️",
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            PensionLumpSumCard(
                                title = "Leave Encashment",
                                subtitle = "${leaveDays.toInt()} Days Accumulation",
                                amount = npsResult.leaveEncashmentAmount,
                                bgColor = Indigo50,
                                accentColor = RoyalIndigo,
                                icon = "📜",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PensionLumpSumCard(
                                title = "NPS Lump Sum",
                                subtitle = "${npsResult.lumpSumPercent.toInt()}% Tax-Free",
                                amount = npsResult.lumpSumCorpusAmount,
                                bgColor = ElectricCyanContainer,
                                accentColor = ElectricCyan,
                                icon = "💼",
                                modifier = Modifier.weight(1f)
                            )
                            PensionLumpSumCard(
                                title = "Gratuity (DCRG)",
                                subtitle = "${npsResult.totalServiceYears} Yrs Service",
                                amount = npsResult.gratuityDcrg,
                                bgColor = Emerald50,
                                accentColor = CyberEmerald,
                                icon = "🛡️",
                                modifier = Modifier.weight(1f)
                            )
                            PensionLumpSumCard(
                                title = "Leave Encash",
                                subtitle = "${leaveDays.toInt()} Days",
                                amount = npsResult.leaveEncashmentAmount,
                                bgColor = Indigo50,
                                accentColor = RoyalIndigo,
                                icon = "📜",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // Total Cash in Hand on Retirement Day (Clean Non-Overflowing Responsive Layout)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Slate50)
                        .border(1.dp, LightBorder, RoundedCornerShape(14.dp))
                        .padding(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                Text(
                                    text = "TOTAL CASH AT RETIREMENT (LUMP SUM + DCRG + LEAVE)",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate600,
                                    fontSize = 9.5.sp,
                                    maxLines = 1, overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = CurrencyFormatter.format(npsResult.totalRetirementLumpSum),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TacticalNavy,
                                    softWrap = false,
                                    maxLines = 1, overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Button(
                            onClick = onApplyToProfile,
                            colors = ButtonDefaults.buttonColors(containerColor = CyberEmerald),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(38.dp)
                                .testTag("apply_nps_pension_button")
                        ) {
                            Text("⚡ Sync to Financial Freedom Target", fontWeight = FontWeight.Bold, fontSize = 11.5.sp, color = Color.White)
                        }
                    }
                }

                // Wealth Split: Employee vs Govt vs Wealth Gains
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Slate100,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Employee (10%)", fontSize = 10.sp, color = Slate600, fontWeight = FontWeight.Bold)
                            Text(CurrencyFormatter.formatCompact(npsResult.totalEmployeeInvested), fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = Slate900)
                        }
                        Column {
                            Text("Govt (14%)", fontSize = 10.sp, color = Slate600, fontWeight = FontWeight.Bold)
                            Text(CurrencyFormatter.formatCompact(npsResult.totalGovtInvested), fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = TacticalNavy)
                        }
                        Column {
                            Text("Compounded Growth", fontSize = 10.sp, color = CyberEmerald, fontWeight = FontWeight.Bold)
                            Text(CurrencyFormatter.formatCompact(npsResult.totalEstimatedGains), fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = CyberEmerald)
                        }
                    }
                }
            }
        }

        // NPS Interactive Configuration Controls
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "NPS SERVICE, SALARY & ANNUITY CONFIGURATION",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Slate700,
                    letterSpacing = 1.sp
                )

                // Exit Type Selector (Superannuation vs VRS)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Retirement Exit Category", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Slate800)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Slate100)
                            .padding(3.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        RetirementExitType.values().forEach { exitType ->
                            val isSelected = npsExitType == exitType
                            val bg by animateColorAsState(if (isSelected) TacticalNavy else Color.Transparent)
                            val textColor by animateColorAsState(if (isSelected) Color.White else Slate700)

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(bg)
                                    .clickable { onExitTypeChange(exitType) }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (exitType == RetirementExitType.SUPERANNUATION) "🏢 Superannuation (60% Lump)" else "🚪 VRS (20% Lump / 80% Annuity)",
                                    fontWeight = FontWeight.Bold,
                                    color = textColor,
                                    fontSize = 11.5.sp
                                )
                            }
                        }
                    }
                }

                // Age & Dates Grid
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Joining Age", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Slate700)
                        Text("${joiningAge.toInt()} Yrs", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = Slate900)
                        Slider(
                            value = joiningAge,
                            onValueChange = onJoiningAgeChange,
                            valueRange = 18f..35f,
                            steps = 16,
                            colors = SliderDefaults.colors(thumbColor = TacticalNavy, activeTrackColor = TacticalNavy, inactiveTrackColor = Slate200)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text("Current Age", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Slate700)
                        Text("${currentAge.toInt()} Yrs", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TacticalNavy)
                        Slider(
                            value = currentAge,
                            onValueChange = onCurrentAgeChange,
                            valueRange = joiningAge..59f,
                            steps = (59 - joiningAge.toInt()).coerceAtLeast(1),
                            colors = SliderDefaults.colors(thumbColor = TacticalNavy, activeTrackColor = TacticalNavy, inactiveTrackColor = Slate200)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text("Exit / Ret. Age", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Slate700)
                        Text("${retirementAge.toInt()} Yrs", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = GoldDark)
                        Slider(
                            value = retirementAge,
                            onValueChange = onRetirementAgeChange,
                            valueRange = currentAge.coerceAtLeast(35f)..65f,
                            steps = (65 - currentAge.toInt()).coerceAtLeast(1),
                            colors = SliderDefaults.colors(thumbColor = GoldDark, activeTrackColor = GoldDark, inactiveTrackColor = Slate200)
                        )
                    }
                }

                // Service Stats Pill
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Navy50,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Total Service: ${npsResult.totalServiceYears} Yrs", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TacticalNavy)
                        Text("Compounding Remaining: ${npsResult.yearsRemaining} Yrs", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = CyberEmerald)
                    }
                }

                // Basic Pay Input & Steppers
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Current Basic Pay (₹)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.ExtraBold, color = Slate900)
                    OutlinedTextField(
                        value = basicPayInput,
                        onValueChange = { onBasicPayChange(it.filter { ch -> ch.isDigit() }) },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Text("₹", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = GoldDark) },
                        trailingIcon = {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Slate200,
                                modifier = Modifier.padding(end = 6.dp)
                            ) {
                                Text(
                                    text = CurrencyFormatter.formatCompact(basicPayVal),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TacticalNavy,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(TacticalNavy),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(2000, 5000, 10000, -2000).forEach { delta ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Slate100,
                                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder)),
                                modifier = Modifier.clickable {
                                    val current = basicPayInput.toDoubleOrNull() ?: 0.0
                                    val next = (current + delta).coerceAtLeast(18000.0)
                                    onBasicPayChange(next.toInt().toString())
                                }
                            ) {
                                Text(
                                    text = if (delta > 0) "+₹${delta / 1000}k" else "-₹${-delta / 1000}k",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate700,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                // Existing Accumulated NPS Balance
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Existing NPS Tier-1 Balance (₹)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.ExtraBold, color = Slate900)
                    OutlinedTextField(
                        value = existingCorpusInput,
                        onValueChange = { onExistingCorpusChange(it.filter { ch -> ch.isDigit() }) },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Text("₹", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = CyberEmerald) },
                        trailingIcon = {
                            val corpusVal = existingCorpusInput.toDoubleOrNull() ?: 0.0
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Emerald100,
                                modifier = Modifier.padding(end = 6.dp)
                            ) {
                                Text(
                                    text = CurrencyFormatter.formatCompact(corpusVal),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = CyberEmerald,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(CyberEmerald),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }

                // Monthly Inflow Breakdown Pill (10% Employee + 14% Govt)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Slate100,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                            Text("Monthly Inflow (24% of Pay+DA)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Slate800, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("Employee: ${CurrencyFormatter.formatCompact(npsResult.monthlyEmployeeContribution)} • Govt: ${CurrencyFormatter.formatCompact(npsResult.monthlyGovtContribution)}", fontSize = 10.sp, color = Slate600, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Text(
                            text = CurrencyFormatter.format(npsResult.totalMonthlyContribution) + "/mo",
                            fontWeight = FontWeight.ExtraBold,
                            color = TacticalNavy,
                            fontSize = 13.sp,
                            maxLines = 1, overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Sliders for Expected Return, Annuity %, and Annuity Rate
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Expected NPS Return Rate %
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Expected NPS Annual Growth Rate", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium, color = Slate800, modifier = Modifier.weight(1f).padding(end = 8.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${expectedReturnPercent.toInt()}% p.a.", fontWeight = FontWeight.ExtraBold, color = CyberEmerald, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Slider(
                            value = expectedReturnPercent,
                            onValueChange = onExpectedReturnChange,
                            valueRange = 7f..14f,
                            steps = 6,
                            colors = SliderDefaults.colors(thumbColor = CyberEmerald, activeTrackColor = CyberEmerald, inactiveTrackColor = Slate200)
                        )
                    }

                    // Annuity Purchase %
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        val minAnnuity = if (npsExitType == RetirementExitType.VRS_PREMATURE) 80f else 40f
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Annuity Purchase % (Min ${minAnnuity.toInt()}%)", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium, color = Slate800, modifier = Modifier.weight(1f).padding(end = 8.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${annuityPercent.toInt()}% Annuity • ${(100 - annuityPercent.toInt())}% Lump", fontWeight = FontWeight.ExtraBold, color = GoldDark, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Slider(
                            value = annuityPercent,
                            onValueChange = onAnnuityPercentChange,
                            valueRange = minAnnuity..100f,
                            steps = ((100 - minAnnuity) / 5).toInt().coerceAtLeast(1),
                            colors = SliderDefaults.colors(thumbColor = GoldDark, activeTrackColor = GoldDark, inactiveTrackColor = Slate200)
                        )
                    }

                    // Annuity Yield %
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Expected Annuity Yield / Payout Rate", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium, color = Slate800, modifier = Modifier.weight(1f).padding(end = 8.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${String.format("%.1f", annuityYieldPercent)}% p.a.", fontWeight = FontWeight.ExtraBold, color = RoyalIndigo, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Slider(
                            value = annuityYieldPercent,
                            onValueChange = onAnnuityYieldChange,
                            valueRange = 5.0f..8.5f,
                            steps = 6,
                            colors = SliderDefaults.colors(thumbColor = RoyalIndigo, activeTrackColor = RoyalIndigo, inactiveTrackColor = Slate200)
                        )
                    }
                }
            }
        }

        // Standalone NPS Calculator Engine Compact View
        NpsCalculatorEngineCard(
            initialCurrentAge = currentAge.toInt(),
            initialRetirementAge = retirementAge.toInt(),
            initialMonthlyContribution = (basicPayVal * (1.0 + daPercent / 100.0) * 0.24),
            initialAnnualReturns = expectedReturnPercent.toDouble(),
            initialExistingCorpus = existingCorpusInput.toDoubleOrNull() ?: 0.0,
            onApplyPensionToFreedom = { pensionAmt ->
                onApplyToProfile()
            }
        )
    }
}

// -------------------------------------------------------------
// REUSABLE LUMPSUM BENEFIT CARD
// -------------------------------------------------------------

@Composable
fun PensionLumpSumCard(
    title: String,
    subtitle: String,
    amount: Double,
    bgColor: Color,
    accentColor: Color,
    icon: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = bgColor,
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(accentColor.copy(alpha = 0.25f)))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(icon, fontSize = 14.sp)
                Text(
                    text = CurrencyFormatter.formatCompact(amount),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = accentColor,
                    fontSize = 13.sp,
                    softWrap = false,
                    maxLines = 1,
                    modifier = Modifier.weight(1f, fill = false)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = Slate900,
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = Slate600,
                fontSize = 9.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
