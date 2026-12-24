package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.calculators.CurrencyFormatter
import com.example.model.*
import com.example.ui.theme.*

/**
 * 1. RETIREMENT READINESS BENTO MODULE
 * Modular Bento Grid cell structure containing:
 * - Hero Precision Circular Gauge with Monospace Score & Readiness Badge
 * - Dual split bento sub-cells: Superannuation countdown matrix & Pension stream preview
 */
@Composable
fun RetirementReadinessBentoModule(
    readinessResult: ReadinessScoreResult,
    retirementResult: RetirementDateResult,
    userProfile: UserProfile,
    corpusBalanced: CorpusScenario,
    freedomResult: FinancialFreedomResult,
    isSurplus: Boolean,
    gapFormattedStr: String,
    onAuditClick: () -> Unit,
    onCareerClick: () -> Unit,
    onPensionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = (readinessResult.overallScore / 100f).coerceIn(0f, 1f),
        animationSpec = spring(stiffness = 300f),
        label = "bento_radar_gauge"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Hero Bento Card: Readiness HUD & Score
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, shape = RoundedCornerShape(24.dp))
                .clickable(onClick = onAuditClick)
                .testTag("bento_readiness_hero_card"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(
                brush = Brush.linearGradient(
                    listOf(
                        LightBorder,
                        if (isSurplus) CyberEmerald.copy(alpha = 0.35f) else SignalRose.copy(alpha = 0.35f)
                    )
                )
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f, fill = false)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(
                                    if (readinessResult.overallScore >= 70) CyberEmerald
                                    else if (readinessResult.overallScore >= 50) Amber500
                                    else SignalRose
                                )
                        )
                        Text(
                            text = "RETIREMENT READINESS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate700,
                            letterSpacing = 1.2.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (readinessResult.overallScore >= 75) Emerald50 else if (readinessResult.overallScore >= 50) Amber50 else Rose50,
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = SolidColor(
                                if (readinessResult.overallScore >= 75) CyberEmerald.copy(alpha = 0.4f)
                                else if (readinessResult.overallScore >= 50) Amber500.copy(alpha = 0.4f)
                                else SignalRose.copy(alpha = 0.4f)
                            )
                        )
                    ) {
                        Text(
                            text = readinessResult.status.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (readinessResult.overallScore >= 75) CyberEmerald else if (readinessResult.overallScore >= 50) GoldDark else SignalRose,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            fontSize = 9.5.sp
                        )
                    }
                }

                // Bento Gauge + Monospace Highlights Center
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Gauge Visual
                    Box(
                        modifier = Modifier
                            .size(130.dp)
                            .padding(2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        val trackColor = Slate200
                        val emeraldColor = CyberEmerald
                        val goldColor = GoldMetallic
                        val roseColor = SignalRose

                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val strokeWidth = 11.dp.toPx()
                            val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
                            val topLeft = Offset(strokeWidth / 2, strokeWidth / 2)

                            // Track Arc (240 degrees)
                            drawArc(
                                color = trackColor,
                                startAngle = 150f,
                                sweepAngle = 240f,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )

                            // Active Progress Arc
                            val activeColor = when {
                                readinessResult.overallScore >= 80 -> emeraldColor
                                readinessResult.overallScore >= 60 -> goldColor
                                else -> roseColor
                            }

                            drawArc(
                                color = activeColor,
                                startAngle = 150f,
                                sweepAngle = 240f * animatedProgress,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "${readinessResult.overallScore}",
                                style = MaterialTheme.typography.displaySmall,
                                fontWeight = FontWeight.Black,
                                color = TacticalObsidian,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 32.sp
                            )
                            Text(
                                text = "OUT OF 100",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate500,
                                fontSize = 7.5.sp,
                                letterSpacing = 0.8.sp
                            )
                        }
                    }

                    // Key Metric Matrix Column
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Projected Corpus Stat Box
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Slate50,
                            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                Text(
                                    text = "PROJECTED CORPUS",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 8.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate500,
                                    letterSpacing = 0.5.sp
                                )
                                Text(
                                    text = CurrencyFormatter.formatCompact(corpusBalanced.totalFutureValue),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Black,
                                    color = CyberEmerald,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 17.sp
                                )
                            }
                        }

                        // Target Required Box
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Slate50,
                            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                Text(
                                    text = "REQUIRED CORPUS",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 8.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate500,
                                    letterSpacing = 0.5.sp
                                )
                                Text(
                                    text = CurrencyFormatter.formatCompact(freedomResult.requiredCorpus),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Black,
                                    color = TacticalNavy,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 17.sp
                                )
                            }
                        }

                        // Surplus / Gap Badge
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSurplus) Emerald50 else Rose50,
                            border = CardDefaults.outlinedCardBorder().copy(
                                brush = SolidColor(if (isSurplus) CyberEmerald.copy(alpha = 0.3f) else SignalRose.copy(alpha = 0.3f))
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isSurplus) "SURPLUS" else "GAP",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Black,
                                    color = if (isSurplus) CyberEmerald else SignalRose,
                                    fontSize = 8.5.sp
                                )
                                Text(
                                    text = gapFormattedStr,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Black,
                                    fontFamily = FontFamily.Monospace,
                                    color = if (isSurplus) CyberEmerald else SignalRose,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }

                // Audit Trigger Footer Pill
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Slate100,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Tap to open complete 5-Pillar Tactical Audit",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate600,
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = TacticalNavy,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
            }
        }

        // Asymmetric 2-Column Bento Split: Career Countdown & Pension Stream
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Bento Cell 1: Superannuation Countdown Matrix
            Card(
                modifier = Modifier
                    .weight(1f)
                    .shadow(3.dp, shape = RoundedCornerShape(20.dp))
                    .clickable(onClick = onCareerClick)
                    .testTag("bento_superannuation_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = LightSurface),
                border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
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
                            text = "⏳ CAREER",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = TacticalNavy,
                            fontSize = 10.sp,
                            letterSpacing = 0.8.sp
                        )
                        Text(
                            text = "AGE ${userProfile.superannuationAge}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate500,
                            fontSize = 9.sp
                        )
                    }

                    // Monospace Remaining Time Readout
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = "${retirementResult.yearsRemaining}",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Black,
                                color = TacticalObsidian,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 24.sp
                            )
                            Text(
                                text = "yrs",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate500,
                                fontSize = 11.sp,
                                modifier = Modifier.padding(bottom = 3.dp)
                            )
                            Text(
                                text = "${retirementResult.monthsRemaining}",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Black,
                                color = TacticalObsidian,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 24.sp
                            )
                            Text(
                                text = "mos",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate500,
                                fontSize = 11.sp,
                                modifier = Modifier.padding(bottom = 3.dp)
                            )
                        }
                        Text(
                            text = retirementResult.retirementDateStr,
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate600,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 10.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Linear Career Timeline Track
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${userProfile.joinYear}",
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 8.5.sp,
                                color = Slate500
                            )
                            Text(
                                text = "${(retirementResult.progressFraction * 100).toInt()}% Done",
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 8.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = CyberEmerald
                            )
                        }
                        LinearProgressIndicator(
                            progress = { retirementResult.progressFraction.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = CyberEmerald,
                            trackColor = Slate200,
                        )
                    }
                }
            }

            // Bento Cell 2: Pension Projection Matrix
            Card(
                modifier = Modifier
                    .weight(1f)
                    .shadow(3.dp, shape = RoundedCornerShape(20.dp))
                    .clickable(onClick = onPensionClick)
                    .testTag("bento_pension_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = LightSurface),
                border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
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
                            text = "🎖️ PENSION",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldDark,
                            fontSize = 10.sp,
                            letterSpacing = 0.8.sp
                        )
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = GoldContainer
                        ) {
                            Text(
                                text = "7th CPC",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Black,
                                color = GoldDark,
                                fontSize = 8.sp,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                            )
                        }
                    }

                    // Monthly Pension Display
                    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        Text(
                            text = CurrencyFormatter.formatCompact(userProfile.expectedMonthlyPension),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Black,
                            color = TacticalObsidian,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 22.sp
                        )
                        Text(
                            text = "EST. MONTHLY IN-HAND",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            fontWeight = FontWeight.Bold,
                            fontSize = 8.5.sp,
                            letterSpacing = 0.5.sp
                        )
                    }

                    // Commutation & Gratuity Badge
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Slate100,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Gratuity+Commute",
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate600,
                                fontSize = 8.5.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "CALC ➔",
                                style = MaterialTheme.typography.labelSmall,
                                color = TacticalNavy,
                                fontWeight = FontWeight.Black,
                                fontSize = 9.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * 2. CURRENT WEALTH BENTO MODULE
 * Modern card-based system for the 'Current Wealth' module:
 * - Net Worth Hero with asset/debt distribution visual bar
 * - 3-Column Bento Stat Pods (Liquid, Govt Vault, Growth Equity/Gold)
 * - Monthly Savings Discipline & Cashflow Ratio Pill
 */
@Composable
fun CurrentWealthBentoModule(
    netWorthData: NetWorthData,
    monthlySip: Double,
    monthlyExpense: Double,
    onManageVaultClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalAssets = netWorthData.totalAssets
    val totalLiabilities = netWorthData.totalLiabilities
    val netWorth = netWorthData.netWorth

    val liquidAmount = netWorthData.bankSavings + netWorthData.cashOnHand
    val govtFundsAmount = netWorthData.gpfBalance + netWorthData.npsBalance + netWorthData.ppfBalance
    val growthAmount = netWorthData.mutualFunds + netWorthData.goldValue

    val assetRatio = if (totalAssets + totalLiabilities > 0) {
        (totalAssets / (totalAssets + totalLiabilities)).toFloat()
    } else 1f

    val totalCashFlow = monthlySip + monthlyExpense
    val savingsRate = if (totalCashFlow > 0) {
        ((monthlySip / totalCashFlow) * 100).toInt()
    } else 0

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(24.dp))
            .clickable(onClick = onManageVaultClick)
            .testTag("bento_current_wealth_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = Brush.linearGradient(
                listOf(LightBorder, CyberEmerald.copy(alpha = 0.35f))
            )
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(CyberEmerald)
                    )
                    Text(
                        text = "CURRENT WEALTH & VAULT",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Slate700,
                        letterSpacing = 1.2.sp
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Emerald50,
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = SolidColor(CyberEmerald.copy(alpha = 0.4f))
                    )
                ) {
                    Text(
                        text = "MANAGE VAULT",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = CyberEmerald,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 9.sp
                    )
                }
            }

            // Big Monospace Net Worth Display
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = CurrencyFormatter.format(netWorth),
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Black,
                        color = TacticalObsidian,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 28.sp
                    )
                    Text(
                        text = "TOTAL NET WORTH (ASSETS - LIABILITIES)",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Slate500,
                        fontSize = 8.5.sp,
                        letterSpacing = 0.8.sp
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Slate100
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🛡️", fontSize = 11.sp)
                        Text(
                            text = "DEBT FREE: ${(assetRatio * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate700,
                            fontSize = 8.5.sp
                        )
                    }
                }
            }

            // Asset vs Liability Visual Split Bar
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Total Assets: ${CurrencyFormatter.formatCompact(totalAssets)}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = CyberEmerald,
                        fontSize = 9.5.sp
                    )
                    Text(
                        text = "Liabilities: ${CurrencyFormatter.formatCompact(totalLiabilities)}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = SignalRose,
                        fontSize = 9.5.sp
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .weight(assetRatio.coerceAtLeast(0.05f))
                            .fillMaxHeight()
                            .background(CyberEmerald)
                    )
                    if (totalLiabilities > 0) {
                        Box(
                            modifier = Modifier
                                .weight((1f - assetRatio).coerceAtLeast(0.05f))
                                .fillMaxHeight()
                                .background(SignalRose)
                        )
                    }
                }
            }

            // 3-Column Bento Mini Stat Pods
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Pod 1: Liquid Bank
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "🏦", fontSize = 11.sp)
                            Text(
                                text = "LIQUID",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate500,
                                fontSize = 8.5.sp
                            )
                        }
                        Text(
                            text = CurrencyFormatter.formatCompact(liquidAmount),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = TacticalNavy,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Bank + Cash",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate400,
                            fontSize = 8.sp
                        )
                    }
                }

                // Pod 2: Govt Vault (GPF, NPS, PPF)
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "📜", fontSize = 11.sp)
                            Text(
                                text = "GOVT FUNDS",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate500,
                                fontSize = 8.5.sp
                            )
                        }
                        Text(
                            text = CurrencyFormatter.formatCompact(govtFundsAmount),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = GoldDark,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "GPF+NPS+PPF",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate400,
                            fontSize = 8.sp
                        )
                    }
                }

                // Pod 3: Growth (MF & Gold)
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "📈", fontSize = 11.sp)
                            Text(
                                text = "GROWTH",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate500,
                                fontSize = 8.5.sp
                            )
                        }
                        Text(
                            text = CurrencyFormatter.formatCompact(growthAmount),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = CyberEmerald,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "MF + Gold",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate400,
                            fontSize = 8.sp
                        )
                    }
                }
            }

            // Monthly Discipline & Cashflow Strip
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (savingsRate >= 30) Emerald50 else Amber50,
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = SolidColor(if (savingsRate >= 30) CyberEmerald.copy(alpha = 0.3f) else Amber500.copy(alpha = 0.3f))
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(text = if (savingsRate >= 30) "⚡" else "💡", fontSize = 12.sp)
                        Column {
                            Text(
                                text = "SAVINGS DISCIPLINE: $savingsRate% INVESTED",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Black,
                                color = if (savingsRate >= 30) CyberEmerald else GoldDark,
                                fontSize = 9.sp
                            )
                            Text(
                                text = "SIP ${CurrencyFormatter.formatCompact(monthlySip)}/mo vs Exp ${CurrencyFormatter.formatCompact(monthlyExpense)}/mo",
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate600,
                                fontSize = 8.5.sp
                            )
                        }
                    }

                    Text(
                        text = if (savingsRate >= 40) "ELITE" else if (savingsRate >= 20) "SOLID" else "NEEDS BOOST",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Black,
                        color = if (savingsRate >= 30) CyberEmerald else GoldDark,
                        fontSize = 9.5.sp
                    )
                }
            }
        }
    }
}

/**
 * 3. GOAL PROGRESS BENTO MODULE
 * Modern card-based system for the 'Goal Progress' module:
 * - Target Retirement Corpus Goal Milestone (Progress %, Projected vs Target)
 * - Freedom Runway Metric (Years of post-retirement independence)
 * - Wealth Multiplier & SWR Rule Stats
 * - Simulator launch trigger
 */
@Composable
fun GoalProgressBentoModule(
    freedomResult: FinancialFreedomResult,
    corpusBalanced: CorpusScenario,
    userProfile: UserProfile,
    yearsRemaining: Int,
    onOpenFreedomSimulator: () -> Unit,
    modifier: Modifier = Modifier
) {
    val requiredCorpus = freedomResult.requiredCorpus
    val projectedCorpus = corpusBalanced.totalFutureValue
    val progressPercent = if (requiredCorpus > 0) {
        ((projectedCorpus / requiredCorpus) * 100).toInt().coerceAtMost(250)
    } else 100

    val wealthMultiplier = if (corpusBalanced.totalInvested > 0) {
        String.format("%.1fx", (corpusBalanced.totalFutureValue / corpusBalanced.totalInvested))
    } else "1.0x"

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(24.dp))
            .clickable(onClick = onOpenFreedomSimulator)
            .testTag("bento_goal_progress_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = Brush.linearGradient(
                listOf(LightBorder, GoldMetallic.copy(alpha = 0.35f))
            )
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(GoldMetallic)
                    )
                    Text(
                        text = "GOAL PROGRESS & FREEDOM",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Slate700,
                        letterSpacing = 1.2.sp
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = GoldContainer,
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = SolidColor(GoldMetallic.copy(alpha = 0.4f))
                    )
                ) {
                    Text(
                        text = "RUNWAY SIMULATOR",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = GoldDark,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 9.sp
                    )
                }
            }

            // Goal Progress Hero: Funded Rate & Target Milestone
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text(
                            text = "$progressPercent% FUNDED",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Black,
                            color = if (progressPercent >= 100) CyberEmerald else GoldDark,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 24.sp
                        )
                        Text(
                            text = "PRIMARY GOAL: 100% FINANCIAL FREEDOM",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate500,
                            fontSize = 8.5.sp,
                            letterSpacing = 0.8.sp
                        )
                    }

                    Text(
                        text = "${CurrencyFormatter.formatCompact(projectedCorpus)} / ${CurrencyFormatter.formatCompact(requiredCorpus)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        color = TacticalNavy,
                        fontSize = 13.sp
                    )
                }

                // Progress Bar
                LinearProgressIndicator(
                    progress = { (progressPercent / 100f).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(5.dp)),
                    color = if (progressPercent >= 100) CyberEmerald else GoldMetallic,
                    trackColor = Slate200,
                )
            }

            // Asymmetric Bento Dual Cells: Freedom Runway & Wealth Multiplier
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Cell A: Freedom Runway Metric
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    color = Slate50,
                    border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "🚀 FREEDOM RUNWAY",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate600,
                            fontSize = 8.5.sp,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "${freedomResult.freedomPercentage}%",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = if (freedomResult.freedomPercentage >= 100) CyberEmerald else GoldDark,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 20.sp
                        )
                        Text(
                            text = if (freedomResult.gapAmount >= 0) "Fully Funded Freedom" else "Shortfall ${CurrencyFormatter.formatCompact(kotlin.math.abs(freedomResult.gapAmount))}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            fontSize = 8.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Cell B: Wealth Multiplier & SWR Harvest
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    color = Slate50,
                    border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "📈 WEALTH MULTIPLIER",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate600,
                            fontSize = 8.5.sp,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = wealthMultiplier,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = GoldDark,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 20.sp
                        )
                        Text(
                            text = "With ${userProfile.annualStepUpPercent.toInt()}% Annual Step-Up",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            fontSize = 8.sp
                        )
                    }
                }
            }

            // Quick SWR Safe Harvest Strip
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Slate100,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(text = "🛡️", fontSize = 11.sp)
                        Text(
                            text = "Safe 4.0% SWR Monthly Harvest: ${CurrencyFormatter.formatCompact(projectedCorpus * 0.04 / 12)}/mo",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate700,
                            fontWeight = FontWeight.Bold,
                            fontSize = 9.sp
                        )
                    }

                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = TacticalNavy,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }
    }
}
