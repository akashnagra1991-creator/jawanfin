package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.calculators.CurrencyFormatter
import com.example.model.*
import com.example.ui.theme.*

/**
 * Modern FinTech Top App Bar
 * Sleek, clean header with user profile details, active service chip, and quick theme toggle.
 */
@Composable
fun FintechHeader(
    userProfile: UserProfile,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onProfileClick: () -> Unit,
    onInfoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding(),
        color = LightSurface,
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder)),
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Profile & Personnel Identity
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onProfileClick)
                    .padding(vertical = 3.dp, horizontal = 2.dp)
                    .testTag("fintech_header_profile")
            ) {
                // Compact Avatar with Military Cap / Helmet
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(FinTechBlueContainer)
                        .border(1.dp, FinTechBlue.copy(alpha = 0.3f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🪖",
                        fontSize = 18.sp
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(1.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = userProfile.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate900,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Surface(
                            shape = RoundedCornerShape(5.dp),
                            color = FinTechGreenContainer
                        ) {
                            Text(
                                text = "ACTIVE",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = FinTechGreen,
                                fontSize = 8.sp,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                            )
                        }
                    }
                    Text(
                        text = "${userProfile.forceType.displayName} • ${userProfile.serviceNumber}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate500,
                        fontWeight = FontWeight.Medium,
                        fontSize = 11.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Quick Actions: Theme & Info (Clean touch targets, min 44dp)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                IconButton(
                    onClick = onProfileClick,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Slate100)
                        .testTag("edit_profile_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Profile",
                        tint = Slate700,
                        modifier = Modifier.size(15.dp)
                    )
                }

                IconButton(
                    onClick = onToggleTheme,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Slate100)
                        .testTag("theme_toggle_button")
                ) {
                    Text(
                        text = if (isDarkTheme) "☀️" else "🌙",
                        fontSize = 14.sp
                    )
                }

                IconButton(
                    onClick = onInfoClick,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Slate100)
                        .testTag("info_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Rules & Guides",
                        tint = Slate700,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

/**
 * Modern FinTech Bottom Navigation Bar
 * High-precision dock with evenly distributed tabs and clear active-state pill indicator.
 */
@Composable
fun FintechBottomNav(
    currentTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        NavTabItem("DECK", "Overview", Icons.Default.Dashboard),
        NavTabItem("PENSION", "Pension", Icons.Default.MilitaryTech),
        NavTabItem("SIP", "Wealth", Icons.AutoMirrored.Filled.TrendingUp),
        NavTabItem("VAULT", "Vault", Icons.Default.AccountBalance),
        NavTabItem("INTEL", "Intel", Icons.Default.Lightbulb)
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        color = LightSurface,
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder)),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val isSelected = currentTab == item.id
                val activeColor = FinTechBlue
                val inactiveColor = Slate500

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onTabSelected(item.id) }
                        .padding(vertical = 4.dp)
                        .testTag("nav_tab_${item.id.lowercase()}")
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSelected) FinTechBlueContainer else Color.Transparent)
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                            tint = if (isSelected) activeColor else inactiveColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) activeColor else inactiveColor,
                        fontSize = 10.sp,
                        maxLines = 1,
                        softWrap = false,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

data class NavTabItem(
    val id: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

/**
 * 1. HERO PORTFOLIO NET WORTH CARD
 * Clean, bold fintech hero card presenting:
 * - Large total net worth with formatted Indian numbering
 * - Total assets vs total debt split bar
 * - 4 sleek quick action pills
 */
@Composable
fun FintechHeroPortfolioCard(
    netWorthData: NetWorthData,
    onManageVault: () -> Unit,
    onOpenAudit: () -> Unit,
    onSimulateSip: () -> Unit,
    onViewPension: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalAssets = netWorthData.totalAssets
    val totalLiabilities = netWorthData.totalLiabilities
    val netWorth = netWorthData.netWorth
    val debtFreeRatio = if (totalAssets + totalLiabilities > 0) {
        ((totalAssets / (totalAssets + totalLiabilities)) * 100).toInt()
    } else 100

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("fintech_hero_net_worth_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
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
                        text = "TOTAL NET WORTH",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        letterSpacing = 1.sp,
                        fontSize = 11.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = FinTechGreenContainer
                ) {
                    Text(
                        text = "$debtFreeRatio% DEBT FREE",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = FinTechGreen,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 9.5.sp,
                        softWrap = false
                    )
                }
            }

            // Big Bold Net Worth Figure
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = CurrencyFormatter.format(netWorth),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Black,
                    color = Slate900,
                    fontSize = 28.sp,
                    fontFamily = FontFamily.SansSerif,
                    softWrap = false,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = FinTechGreenContainer
                    ) {
                        Text(
                            text = "▲ Assets: ${CurrencyFormatter.formatCompact(totalAssets)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = FinTechGreen,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.5.sp,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    if (totalLiabilities > 0) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = FinTechRoseContainer
                        ) {
                            Text(
                                text = "▼ Debt: ${CurrencyFormatter.formatCompact(totalLiabilities)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = FinTechRose,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.5.sp,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            // Proportional Distribution Bar (Neon Glow styling)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(4.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .weight((debtFreeRatio / 100f).coerceIn(0.05f, 1f))
                            .fillMaxHeight()
                            .background(FinTechGreen)
                    )
                    if (totalLiabilities > 0) {
                        Box(
                            modifier = Modifier
                                .weight(((100 - debtFreeRatio) / 100f).coerceIn(0.05f, 1f))
                                .fillMaxHeight()
                                .background(FinTechRose)
                        )
                    }
                }
            }

            HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)

            // 4 Clean Quick Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FintechQuickActionButton(
                    icon = Icons.Default.Add,
                    label = "Add Asset",
                    accentColor = FinTechBlue,
                    onClick = onManageVault,
                    modifier = Modifier.weight(1f)
                )
                FintechQuickActionButton(
                    icon = Icons.Default.Assessment,
                    label = "Audit",
                    accentColor = NeonCyan,
                    onClick = onOpenAudit,
                    modifier = Modifier.weight(1f)
                )
                FintechQuickActionButton(
                    icon = Icons.AutoMirrored.Filled.TrendingUp,
                    label = "SIP Hike",
                    accentColor = FinTechGreen,
                    onClick = onSimulateSip,
                    modifier = Modifier.weight(1f)
                )
                FintechQuickActionButton(
                    icon = Icons.Default.MilitaryTech,
                    label = "Pension",
                    accentColor = FinTechAmber,
                    onClick = onViewPension,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun FintechQuickActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    accentColor: Color = FinTechBlue,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        color = Slate100,
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorderSubtle))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 2.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = if (isDark()) 0.2f else 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = accentColor,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = Slate800,
                fontSize = 10.5.sp,
                maxLines = 1,
                softWrap = false,
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * 2. RETIREMENT HORIZON & TIMELINE CARD
 * Clean career roadmap showing remaining active service and superannuation timeline.
 */
@Composable
fun FintechRetirementHorizonCard(
    userProfile: UserProfile,
    retirementResult: RetirementDateResult,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = retirementResult.progressFraction.coerceIn(0f, 1f)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("fintech_retirement_horizon_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "RETIREMENT TIMELINE",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate500,
                    letterSpacing = 1.sp,
                    fontSize = 11.sp
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = FinTechBlueContainer
                ) {
                    Text(
                        text = "AGE ${userProfile.superannuationAge}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = FinTechBlue,
                        fontSize = 9.5.sp,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            // Big Countdown Readout
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "${retirementResult.yearsRemaining}y ${retirementResult.monthsRemaining}m remaining",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Slate900,
                        fontSize = 18.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Superannuation Date: ${retirementResult.retirementDateStr}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate500,
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = "${(progress * 100).toInt()}% Done",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = FinTechBlue,
                    softWrap = false
                )
            }

            // Progress bar
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = FinTechBlue,
                trackColor = Slate100,
            )

            // Joining to Retirement Milestone Footnote
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Commissioned ${userProfile.joinYear}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate500,
                    fontSize = 10.sp
                )
                Text(
                    text = "Superannuation Age ${userProfile.superannuationAge}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate500,
                    fontSize = 10.sp
                )
            }
        }
    }
}

/**
 * 3. FINANCIAL FREEDOM & READINESS SCORE CARD
 * Crisp, modern score card with circular gauge and projected vs required corpus comparison.
 */
@Composable
fun FintechReadinessScoreCard(
    readinessResult: ReadinessScoreResult,
    corpusBalanced: CorpusScenario,
    freedomResult: FinancialFreedomResult,
    isSurplus: Boolean,
    gapFormattedStr: String,
    onAuditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = (readinessResult.overallScore / 100f).coerceIn(0f, 1f),
        animationSpec = spring(stiffness = 300f),
        label = "fintech_score_gauge"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onAuditClick)
            .testTag("fintech_readiness_score_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "FINANCIAL FREEDOM SCORE",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate500,
                    letterSpacing = 1.sp,
                    fontSize = 11.sp
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (readinessResult.overallScore >= 70) FinTechGreenContainer else FinTechAmberContainer
                ) {
                    Text(
                        text = readinessResult.status.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (readinessResult.overallScore >= 70) FinTechGreen else FinTechAmber,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 9.5.sp
                    )
                }
            }

            // Gauge & Metric Split
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                // Modern Circular Gauge
                Box(
                    modifier = Modifier.size(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    val trackColor = Slate100
                    val gaugeColor = if (readinessResult.overallScore >= 75) FinTechGreen else FinTechAmber

                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 8.dp.toPx()
                        val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
                        val topLeft = Offset(strokeWidth / 2, strokeWidth / 2)

                        drawArc(
                            color = trackColor,
                            startAngle = 150f,
                            sweepAngle = 240f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )

                        drawArc(
                            color = gaugeColor,
                            startAngle = 150f,
                            sweepAngle = 240f * animatedProgress,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${readinessResult.overallScore}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = Slate900,
                            fontSize = 24.sp
                        )
                        Text(
                            text = "/ 100",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            fontSize = 9.sp
                        )
                    }
                }

                // Corpus Details
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Projected
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Projected Corpus",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate500
                        )
                        Text(
                            text = CurrencyFormatter.formatCompact(corpusBalanced.totalFutureValue),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = FinTechGreen
                        )
                    }

                    // Required
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Required Target",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate500
                        )
                        Text(
                            text = CurrencyFormatter.formatCompact(freedomResult.requiredCorpus),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate900
                        )
                    }

                    // Status Gap / Surplus
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (isSurplus) "Surplus" else "Shortfall",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate500
                        )
                        Text(
                            text = gapFormattedStr,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isSurplus) FinTechGreen else FinTechRose
                        )
                    }
                }
            }

            // Footer Link
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(Slate100)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "View complete 5-Pillar Financial Audit",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Slate700,
                    fontSize = 11.sp
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = FinTechBlue,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

/**
 * 4. PENSION & MONTHLY CASH FLOW DUAL CARD
 * Clean 2-column split presenting:
 * - 7th CPC Monthly Pension projection
 * - Monthly Savings vs Expenses discipline
 */
@Composable
fun FintechPensionAndCashflowCard(
    userProfile: UserProfile,
    onPensionClick: () -> Unit,
    onVaultClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalCashflow = userProfile.currentMonthlySip + userProfile.currentMonthlyExpense
    val savingsRate = if (totalCashflow > 0) {
        ((userProfile.currentMonthlySip / totalCashflow) * 100).toInt()
    } else 0

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Pension Pod
        Card(
            modifier = Modifier
                .weight(1f)
                .clickable(onClick = onPensionClick)
                .testTag("fintech_pension_pod"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "PENSION",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        fontSize = 10.sp,
                        letterSpacing = 0.8.sp
                    )
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = FinTechAmberContainer
                    ) {
                        Text(
                            text = "7th CPC",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = FinTechAmber,
                            fontSize = 8.5.sp,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = CurrencyFormatter.formatCompact(userProfile.expectedMonthlyPension),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = Slate900,
                        fontSize = 19.sp,
                        softWrap = false,
                        maxLines = 1
                    )
                    Text(
                        text = "Est. Monthly In-Hand",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500,
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = "Calculate commutation ➔",
                    style = MaterialTheme.typography.labelSmall,
                    color = FinTechBlue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 9.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Savings Discipline Pod
        Card(
            modifier = Modifier
                .weight(1f)
                .clickable(onClick = onVaultClick)
                .testTag("fintech_savings_pod"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SAVINGS RATE",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        fontSize = 10.sp,
                        letterSpacing = 0.8.sp
                    )
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = FinTechGreenContainer
                    ) {
                        Text(
                            text = "$savingsRate%",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = FinTechGreen,
                            fontSize = 8.5.sp,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = CurrencyFormatter.formatCompact(userProfile.currentMonthlySip) + "/mo",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = Slate900,
                        fontSize = 19.sp,
                        softWrap = false,
                        maxLines = 1
                    )
                    Text(
                        text = "Invested vs ${CurrencyFormatter.formatCompact(userProfile.currentMonthlyExpense)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500,
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = "Manage vault & debt ➔",
                    style = MaterialTheme.typography.labelSmall,
                    color = FinTechBlue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 9.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * 5. ASSET ALLOCATION OVERVIEW CARD
 * Clean multi-segment bar and legend showing portfolio asset breakdown.
 */
@Composable
fun FintechAssetAllocationCard(
    netWorthData: NetWorthData,
    onManageVault: () -> Unit,
    modifier: Modifier = Modifier
) {
    val liquid = netWorthData.bankSavings + netWorthData.cashOnHand
    val govt = netWorthData.gpfBalance + netWorthData.npsBalance + netWorthData.ppfBalance
    val growth = netWorthData.mutualFunds + netWorthData.goldValue
    val total = (liquid + govt + growth).coerceAtLeast(1.0)

    val liquidPct = ((liquid / total) * 100).toInt()
    val govtPct = ((govt / total) * 100).toInt()
    val growthPct = ((growth / total) * 100).toInt()

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onManageVault)
            .testTag("fintech_asset_allocation_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ASSET ALLOCATION",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate500,
                    letterSpacing = 1.sp,
                    fontSize = 11.sp
                )
                Text(
                    text = "Total ${CurrencyFormatter.formatCompact(total)}",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate900,
                    fontSize = 11.sp
                )
            }

            // Multi-segment horizontal bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
            ) {
                if (govt > 0) {
                    Box(
                        modifier = Modifier
                            .weight((govt / total).toFloat().coerceAtLeast(0.05f))
                            .fillMaxHeight()
                            .background(FinTechAmber)
                    )
                }
                if (growth > 0) {
                    Box(
                        modifier = Modifier
                            .weight((growth / total).toFloat().coerceAtLeast(0.05f))
                            .fillMaxHeight()
                            .background(FinTechGreen)
                    )
                }
                if (liquid > 0) {
                    Box(
                        modifier = Modifier
                            .weight((liquid / total).toFloat().coerceAtLeast(0.05f))
                            .fillMaxHeight()
                            .background(FinTechBlue)
                    )
                }
            }

            // Legend Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AssetLegendItem(
                    color = FinTechAmber,
                    label = "Govt (GPF/NPS)",
                    amount = CurrencyFormatter.formatCompact(govt),
                    pct = "$govtPct%"
                )
                AssetLegendItem(
                    color = FinTechGreen,
                    label = "Growth (MF/Gold)",
                    amount = CurrencyFormatter.formatCompact(growth),
                    pct = "$growthPct%"
                )
                AssetLegendItem(
                    color = FinTechBlue,
                    label = "Liquid",
                    amount = CurrencyFormatter.formatCompact(liquid),
                    pct = "$liquidPct%"
                )
            }
        }
    }
}

@Composable
fun AssetLegendItem(
    color: Color,
    label: String,
    amount: String,
    pct: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Slate500,
                fontSize = 9.5.sp
            )
        }
        Text(
            text = "$amount ($pct)",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = Slate900,
            fontSize = 11.sp
        )
    }
}
