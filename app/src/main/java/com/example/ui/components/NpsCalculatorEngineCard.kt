package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import com.example.domain.calculators.CurrencyFormatter
import com.example.domain.calculators.NpsCalculatorEngine
import com.example.ui.theme.*

/**
 * Compact, highly readable mobile-first card component powered by NpsCalculatorEngine.
 * Displays Total Projected Corpus, Lump-Sum Payout, and Monthly Annuity Pension without overflow.
 */
@Composable
fun NpsCalculatorEngineCard(
    initialCurrentAge: Int = 32,
    initialRetirementAge: Int = 60,
    initialMonthlyContribution: Double = 12500.0,
    initialAnnualReturns: Double = 10.0,
    initialExistingCorpus: Double = 350000.0,
    onApplyPensionToFreedom: ((Double) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var currentAge by remember { mutableStateOf(initialCurrentAge.toFloat()) }
    var retirementAge by remember { mutableStateOf(initialRetirementAge.toFloat()) }
    var monthlyContribInput by remember { mutableStateOf(initialMonthlyContribution.toInt().toString()) }
    var annualReturns by remember { mutableStateOf(initialAnnualReturns.toFloat()) }
    var existingCorpusInput by remember { mutableStateOf(initialExistingCorpus.toInt().toString()) }
    var annuityRatio by remember { mutableStateOf(40f) }
    var annuityRate by remember { mutableStateOf(6.5f) }
    var syncedPension by remember { mutableStateOf(false) }

    val monthlyContribVal = monthlyContribInput.toDoubleOrNull() ?: initialMonthlyContribution
    val existingCorpusVal = existingCorpusInput.toDoubleOrNull() ?: 0.0

    // Compute via NpsCalculatorEngine
    val npsEngine = remember(
        currentAge,
        retirementAge,
        monthlyContribVal,
        annualReturns,
        existingCorpusVal,
        annuityRatio,
        annuityRate
    ) {
        NpsCalculatorEngine.calculate(
            currentAge = currentAge.toInt(),
            retirementAge = retirementAge.toInt().coerceAtLeast(currentAge.toInt() + 1),
            monthlyContribution = monthlyContribVal,
            annualReturns = annualReturns.toDouble(),
            existingCorpus = existingCorpusVal,
            annuityRatioPercent = annuityRatio.toDouble(),
            lumpSumRatioPercent = (100.0 - annuityRatio).toDouble(),
            annuityRatePercent = annuityRate.toDouble()
        )
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(22.dp))
            .testTag("nps_calculator_engine_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("⚡", fontSize = 16.sp)
                    Text(
                        text = "NPS ENGINE ESTIMATOR",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Slate700,
                        letterSpacing = 0.8.sp
                    )
                }

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = ElectricCyanContainer
                ) {
                    Text(
                        text = "${npsEngine.yearsRemaining} Yrs Compounding",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = ElectricCyan,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        fontSize = 10.sp
                    )
                }
            }

            // Spotlight Banner: Total Projected Superannuation Corpus
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF0F2E4A), Color(0xFF0284C7))
                        )
                    )
                    .padding(14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "TOTAL PROJECTED SUPERANNUATION CORPUS",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = ElectricCyanContainer,
                        fontSize = 9.5.sp,
                        letterSpacing = 0.6.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = CurrencyFormatter.format(npsEngine.projectedCorpusAtSuperannuation),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            fontSize = 24.sp
                        )

                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "@ ${annualReturns.toInt()}% p.a.",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                fontSize = 10.sp
                            )
                        }
                    }

                    // Compact Gain Pill
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color.Black.copy(alpha = 0.3f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 5.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Invested: ${CurrencyFormatter.formatCompact(npsEngine.totalInvestedPrincipal)}",
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Gains: +${CurrencyFormatter.formatCompact(npsEngine.totalInterestGains)}",
                                color = CyberEmeraldBright,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }

            // 2-Column Compact Output Grid: Lump Sum (60%) & Monthly Annuity (40%)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // 60% Lump Sum Card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Amber50,
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GoldLight.copy(alpha = 0.5f))),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("💼", fontSize = 14.sp)
                            Text(
                                text = "${(100 - annuityRatio).toInt()}% Tax-Free",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = GoldDark,
                                fontSize = 9.5.sp
                            )
                        }
                        Text(
                            text = CurrencyFormatter.format(npsEngine.lumpSumWithdrawalEstimate),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldDark,
                            fontSize = 15.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Lump-Sum Payout",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate700,
                            fontSize = 10.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // 40% Annuity Monthly Pension Card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Emerald50,
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(CyberEmerald.copy(alpha = 0.3f))),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🛡️", fontSize = 14.sp)
                            Text(
                                text = "${annuityRatio.toInt()}% Annuity",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = CyberEmerald,
                                fontSize = 9.5.sp
                            )
                        }
                        Text(
                            text = CurrencyFormatter.format(npsEngine.estimatedMonthlyAnnuityPension) + "/mo",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = CyberEmerald,
                            fontSize = 15.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Monthly Pension",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate700,
                            fontSize = 10.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Sync Button (Full Width, non-overflowing)
            if (onApplyPensionToFreedom != null) {
                Button(
                    onClick = {
                        onApplyPensionToFreedom(npsEngine.estimatedMonthlyAnnuityPension)
                        syncedPension = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyberEmerald),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "⚡ Sync Pension to Financial Freedom",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = Color.White
                    )
                }
            }

            // Success Confirmation
            AnimatedVisibility(visible = syncedPension) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Emerald100,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("✅", fontSize = 14.sp)
                        Text(
                            text = "Synced ${CurrencyFormatter.format(npsEngine.estimatedMonthlyAnnuityPension)}/mo to Financial Target!",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate900,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            HorizontalDivider(color = LightBorder, thickness = 1.dp)

            // Compact Interactive Inputs Section
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "ENGINE PARAMETERS",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Slate600,
                    fontSize = 10.sp,
                    letterSpacing = 0.8.sp
                )

                // Age Horizon Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Current Age Slider
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Current Age", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Slate700, modifier = Modifier.weight(1f).padding(end = 4.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${currentAge.toInt()} Yrs", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = TacticalNavy, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Slider(
                            value = currentAge,
                            onValueChange = { currentAge = it },
                            valueRange = 20f..58f,
                            steps = 37,
                            colors = SliderDefaults.colors(
                                thumbColor = TacticalNavy,
                                activeTrackColor = TacticalNavy,
                                inactiveTrackColor = Slate200
                            )
                        )
                    }

                    // Retirement Age Slider
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Exit Age", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Slate700, modifier = Modifier.weight(1f).padding(end = 4.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${retirementAge.toInt()} Yrs", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = GoldDark, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Slider(
                            value = retirementAge,
                            onValueChange = { retirementAge = it },
                            valueRange = (currentAge + 1)..65f,
                            steps = (65 - (currentAge.toInt() + 1)).coerceAtLeast(1),
                            colors = SliderDefaults.colors(
                                thumbColor = GoldDark,
                                activeTrackColor = GoldDark,
                                inactiveTrackColor = Slate200
                            )
                        )
                    }
                }

                // Monthly Total NPS Contribution Input
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "Monthly Contribution (₹)",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate800
                    )
                    OutlinedTextField(
                        value = monthlyContribInput,
                        onValueChange = { monthlyContribInput = it.filter { c -> c.isDigit() } },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Text("₹", fontWeight = FontWeight.Bold, color = TacticalNavy, fontSize = 14.sp) },
                        trailingIcon = {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Slate200,
                                modifier = Modifier.padding(end = 6.dp)
                            ) {
                                Text(
                                    text = CurrencyFormatter.formatCompact(monthlyContribVal),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TacticalNavy,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(10.dp),
                        colors = jawanTextFieldColors(TacticalNavy),
                        textStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                    )

                    // Quick Chips
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf(5000, 10000, 15000, 20000).forEach { amt ->
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Slate100,
                                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(LightBorder)),
                                modifier = Modifier.clickable { monthlyContribInput = amt.toString() }
                            ) {
                                Text(
                                    text = "₹${amt / 1000}k",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate700,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }

                // Sliders Row: Annual Return & Annuity Split
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Expected Return %
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Annual Return", fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = Slate700, modifier = Modifier.weight(1f).padding(end = 4.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${annualReturns.toInt()}%", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = CyberEmerald, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Slider(
                            value = annualReturns,
                            onValueChange = { annualReturns = it },
                            valueRange = 7f..15f,
                            steps = 7,
                            colors = SliderDefaults.colors(
                                thumbColor = CyberEmerald,
                                activeTrackColor = CyberEmerald,
                                inactiveTrackColor = Slate200
                            )
                        )
                    }

                    // Annuity Split %
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Annuity %", fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = Slate700, modifier = Modifier.weight(1f).padding(end = 4.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${annuityRatio.toInt()}%", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = GoldDark, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Slider(
                            value = annuityRatio,
                            onValueChange = { annuityRatio = it },
                            valueRange = 40f..100f,
                            steps = 11,
                            colors = SliderDefaults.colors(
                                thumbColor = GoldDark,
                                activeTrackColor = GoldDark,
                                inactiveTrackColor = Slate200
                            )
                        )
                    }
                }
            }
        }
    }
}
