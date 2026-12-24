package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.calculators.CorpusCalculator
import com.example.domain.calculators.CurrencyFormatter
import com.example.model.CorpusScenario
import com.example.ui.theme.*

/**
 * Modern FinTech Wealth & SIP Compound Growth Engine
 * Interactive sliders with live instant updates for:
 * - Monthly SIP Investment
 * - Annual Step-Up %
 * - Investment Duration (Years to Retirement)
 * - Returns Comparison Matrix (8% Conservative, 12% Balanced, 15% Aggressive)
 */
@Composable
fun FintechSipEngine(
    initialMonthlySip: Double,
    initialStepUp: Double,
    yearsRemaining: Int,
    currentInvestedCorpus: Double,
    onSipChanged: (Double) -> Unit,
    onStepUpChanged: (Double) -> Unit,
    modifier: Modifier = Modifier
) {
    var monthlySip by remember(initialMonthlySip) { mutableStateOf(initialMonthlySip) }
    var stepUpPercent by remember(initialStepUp) { mutableStateOf(initialStepUp) }
    var years by remember(yearsRemaining) { mutableStateOf(yearsRemaining) }

    // Live calculate 3 scenarios
    val conservativeCorpus = remember(monthlySip, stepUpPercent, years, currentInvestedCorpus) {
        CorpusCalculator.calculateSipGrowth(
            initialCorpus = currentInvestedCorpus,
            initialMonthlySip = monthlySip,
            stepUpPercent = stepUpPercent,
            years = years,
            annualReturnRate = 8.0
        )
    }

    val balancedCorpus = remember(monthlySip, stepUpPercent, years, currentInvestedCorpus) {
        CorpusCalculator.calculateSipGrowth(
            initialCorpus = currentInvestedCorpus,
            initialMonthlySip = monthlySip,
            stepUpPercent = stepUpPercent,
            years = years,
            annualReturnRate = 12.0
        )
    }

    val aggressiveCorpus = remember(monthlySip, stepUpPercent, years, currentInvestedCorpus) {
        CorpusCalculator.calculateSipGrowth(
            initialCorpus = currentInvestedCorpus,
            initialMonthlySip = monthlySip,
            stepUpPercent = stepUpPercent,
            years = years,
            annualReturnRate = 15.0
        )
    }

    val wealthMultiplier = if (balancedCorpus.totalInvested > 0) {
        String.format("%.1fx", balancedCorpus.totalFutureValue / balancedCorpus.totalInvested)
    } else "1.0x"

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Future Wealth Forecast Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("fintech_sip_hero_card"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f).padding(end = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(FinTechBlue)
                        )
                        Text(
                            text = "PROJECTED RETIREMENT WEALTH",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate500,
                            letterSpacing = 0.8.sp,
                            fontSize = 10.5.sp,
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = FinTechGreenContainer
                    ) {
                        Text(
                            text = "$wealthMultiplier Growth",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = FinTechGreen,
                            fontSize = 9.5.sp,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.5.dp)
                        )
                    }
                }

                // Big Corpus Readout & Invested vs Gains Split
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = CurrencyFormatter.format(balancedCorpus.totalFutureValue),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Black,
                        color = Slate900,
                        fontSize = 28.sp,
                        softWrap = false,
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Invested: ${CurrencyFormatter.formatCompact(balancedCorpus.totalInvested)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate600,
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.sp,
                            softWrap = false
                        )
                        Text(
                            text = "•",
                            color = Slate400,
                            fontSize = 11.sp
                        )
                        Text(
                            text = "Gains: +${CurrencyFormatter.formatCompact(balancedCorpus.totalFutureValue - balancedCorpus.totalInvested)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = FinTechGreen,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp,
                            softWrap = false
                        )
                    }
                }

                // 3 Scenarios Pods with Responsive Stacking on Narrow Devices
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    if (maxWidth < 360.dp) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ScenarioPod(
                                    label = "Conservative",
                                    rate = "8% p.a.",
                                    value = CurrencyFormatter.formatCompact(conservativeCorpus.totalFutureValue),
                                    color = Slate700,
                                    modifier = Modifier.weight(1f)
                                )
                                ScenarioPod(
                                    label = "Balanced",
                                    rate = "12% p.a.",
                                    value = CurrencyFormatter.formatCompact(balancedCorpus.totalFutureValue),
                                    color = FinTechBlue,
                                    isHighlighted = true,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            ScenarioPod(
                                label = "Aggressive Equity",
                                rate = "15% p.a. (Mid/Flexi Cap)",
                                value = CurrencyFormatter.formatCompact(aggressiveCorpus.totalFutureValue),
                                color = FinTechGreen,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ScenarioPod(
                                label = "Conservative",
                                rate = "8% p.a.",
                                value = CurrencyFormatter.formatCompact(conservativeCorpus.totalFutureValue),
                                color = Slate700,
                                modifier = Modifier.weight(1f)
                            )
                            ScenarioPod(
                                label = "Balanced",
                                rate = "12% p.a.",
                                value = CurrencyFormatter.formatCompact(balancedCorpus.totalFutureValue),
                                color = FinTechBlue,
                                isHighlighted = true,
                                modifier = Modifier.weight(1f)
                            )
                            ScenarioPod(
                                label = "Aggressive",
                                rate = "15% p.a.",
                                value = CurrencyFormatter.formatCompact(aggressiveCorpus.totalFutureValue),
                                color = FinTechGreen,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Interactive Sliders Control Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text(
                    text = "SIP PARAMETERS & STEP-UP",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate500,
                    letterSpacing = 1.sp,
                    fontSize = 11.sp
                )

                // Slider 1: Monthly SIP
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Monthly SIP Contribution",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Slate900,
                            modifier = Modifier.weight(1f).padding(end = 8.dp),
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                        Text(
                            text = CurrencyFormatter.format(monthlySip),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = FinTechBlue,
                            softWrap = false
                        )
                    }
                    Slider(
                        value = monthlySip.toFloat(),
                        onValueChange = {
                            monthlySip = it.toDouble()
                            onSipChanged(it.toDouble())
                        },
                        valueRange = 5000f..200000f,
                        steps = 38,
                        colors = SliderDefaults.colors(
                            thumbColor = FinTechBlue,
                            activeTrackColor = FinTechBlue,
                            inactiveTrackColor = Slate100
                        )
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Min: ₹5,000", style = MaterialTheme.typography.labelSmall, color = Slate500, fontSize = 10.5.sp, softWrap = false)
                        Text("Max: ₹2,00,000", style = MaterialTheme.typography.labelSmall, color = Slate500, fontSize = 10.5.sp, softWrap = false)
                    }
                }

                // Slider 2: Annual Step-Up %
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Annual Step-Up Increment",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Slate900,
                            modifier = Modifier.weight(1f).padding(end = 8.dp),
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${stepUpPercent.toInt()}% / yr",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = FinTechGreen,
                            softWrap = false
                        )
                    }
                    Slider(
                        value = stepUpPercent.toFloat(),
                        onValueChange = {
                            stepUpPercent = it.toDouble()
                            onStepUpChanged(it.toDouble())
                        },
                        valueRange = 0f..25f,
                        steps = 24,
                        colors = SliderDefaults.colors(
                            thumbColor = FinTechGreen,
                            activeTrackColor = FinTechGreen,
                            inactiveTrackColor = Slate100
                        )
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("0% (Fixed)", style = MaterialTheme.typography.labelSmall, color = Slate500, fontSize = 10.5.sp, softWrap = false)
                        Text("10% (Optimal)", style = MaterialTheme.typography.labelSmall, color = FinTechGreen, fontWeight = FontWeight.Bold, fontSize = 10.5.sp, softWrap = false)
                        Text("25% (Max)", style = MaterialTheme.typography.labelSmall, color = Slate500, fontSize = 10.5.sp, softWrap = false)
                    }
                }

                // Slider 3: Investment Horizon (Years)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Investment Horizon",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Slate900
                        )
                        Text(
                            text = "$years Years",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate900,
                            softWrap = false
                        )
                    }
                    Slider(
                        value = years.toFloat(),
                        onValueChange = { years = it.toInt() },
                        valueRange = 1f..35f,
                        steps = 33,
                        colors = SliderDefaults.colors(
                            thumbColor = Slate900,
                            activeTrackColor = Slate900,
                            inactiveTrackColor = Slate100
                        )
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("1 Year", style = MaterialTheme.typography.labelSmall, color = Slate500, fontSize = 10.5.sp, softWrap = false)
                        Text("35 Years", style = MaterialTheme.typography.labelSmall, color = Slate500, fontSize = 10.5.sp, softWrap = false)
                    }
                }
            }
        }

        // Assumptions & Expected Return Horizons Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = FinTechBlue,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "GROWTH ASSUMPTIONS & METHODOLOGY",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        letterSpacing = 0.8.sp,
                        fontSize = 10.5.sp
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Conservative (8% p.a.)", style = MaterialTheme.typography.bodySmall, color = Slate700, fontWeight = FontWeight.Medium)
                        Text("GPF, PPF & Debt Funds", style = MaterialTheme.typography.labelSmall, color = Slate500)
                    }
                    HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Balanced (12% p.a.)", style = MaterialTheme.typography.bodySmall, color = FinTechBlue, fontWeight = FontWeight.Bold)
                        Text("Nifty 50 Index & NPS Scheme E", style = MaterialTheme.typography.labelSmall, color = Slate500)
                    }
                    HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Aggressive (15% p.a.)", style = MaterialTheme.typography.bodySmall, color = FinTechGreen, fontWeight = FontWeight.Bold)
                        Text("Mid-Cap & Flexi-Cap Equities", style = MaterialTheme.typography.labelSmall, color = Slate500)
                    }
                }
            }
        }

        // Step-Up Compound Power Educational Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = FinTechBlueContainer.copy(alpha = 0.5f)),
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(FinTechBlue.copy(alpha = 0.2f)))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(FinTechBlueContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ElectricBolt,
                        contentDescription = null,
                        tint = FinTechBlue,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "The 10% Step-Up Rule",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate900
                    )
                    Text(
                        text = "Increasing your monthly SIP by 10% each year with your annual pay increment can double your final retirement corpus.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate600,
                        fontSize = 11.5.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun ScenarioPod(
    label: String,
    rate: String,
    value: String,
    color: androidx.compose.ui.graphics.Color,
    isHighlighted: Boolean = false,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = if (isHighlighted) FinTechBlueContainer else Slate100,
        border = CardDefaults.outlinedCardBorder().copy(
            brush = SolidColor(if (isHighlighted) FinTechBlue.copy(alpha = 0.35f) else LightBorderSubtle)
        )
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = if (isHighlighted) FinTechBlue else Slate700,
                fontSize = 10.5.sp,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
            Text(
                text = rate,
                style = MaterialTheme.typography.labelSmall,
                color = Slate500,
                fontSize = 9.sp,
                maxLines = 1,
                softWrap = false
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.ExtraBold,
                color = color,
                fontSize = 13.5.sp,
                softWrap = false,
                maxLines = 1
            )
        }
    }
}
