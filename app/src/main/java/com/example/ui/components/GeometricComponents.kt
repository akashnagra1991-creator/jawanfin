package com.example.ui.components

import androidx.compose.animation.animateColorAsState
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
 * Top Command Header: Luxury Military-Fintech aesthetic with Indian tricolor ribbon,
 * insignia monogram, force badge chip, and quick theme/rules switches.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TacticalCommandHeader(
    forceName: String,
    isDarkTheme: Boolean = false,
    onToggleTheme: () -> Unit = {},
    onRulesClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .shadow(6.dp, shape = RoundedCornerShape(bottomStart = 26.dp, bottomEnd = 26.dp)),
        color = LightSurface,
        shape = RoundedCornerShape(bottomStart = 26.dp, bottomEnd = 26.dp),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = Brush.verticalGradient(
                listOf(LightBorder, GoldMetallic.copy(alpha = 0.25f))
            )
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Subtle Indian Tricolor Status Ribbon
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.5.dp)
            ) {
                Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFFFF9933))) // Saffron
                Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color.White)) // White
                Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFF138808))) // Green
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Top Row: Monogram, App Title & Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Left Brand Monogram & Title
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f).clickable(onClick = onProfileClick)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Brush.radialGradient(
                                        listOf(TacticalNavyLight, TacticalNavy)
                                    )
                                )
                                .border(1.5.dp, GoldMetallic, RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "J",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 20.sp,
                                    color = GoldMetallic,
                                    fontFamily = FontFamily.Monospace
                                )
                                Text(
                                    text = "₹",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 20.sp,
                                    color = CyberEmeraldBright,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "JAWAN FINANCE SATHI",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TacticalObsidian,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 1.sp,
                                    fontSize = 14.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Text(
                                text = "Tactical Wealth & Superannuation Sathi",
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate500,
                                fontSize = 10.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    // Top Right Quick Controls
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Night / Day Mode Tactical Pill Toggle
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isDarkTheme) Color(0xFF111C2E) else Color(0xFFF1F5F9),
                            border = CardDefaults.outlinedCardBorder().copy(
                                brush = SolidColor(if (isDarkTheme) GoldMetallic.copy(alpha = 0.5f) else LightBorder)
                            ),
                            modifier = Modifier
                                .height(32.dp)
                                .clickable(
                                    onClick = onToggleTheme,
                                    onClickLabel = if (isDarkTheme) "Switch to Field Daylight" else "Switch to Night Ops"
                                )
                                .testTag("theme_toggle_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (isDarkTheme) "🌙" else "☀️",
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = if (isDarkTheme) "NIGHT" else "DAY",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (isDarkTheme) GoldMetallic else TacticalNavy,
                                    fontSize = 9.sp
                                )
                            }
                        }

                        // Rules / War Chest Button
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = GoldContainer,
                            border = CardDefaults.outlinedCardBorder().copy(
                                brush = SolidColor(GoldMetallic.copy(alpha = 0.4f))
                            ),
                            modifier = Modifier
                                .height(32.dp)
                                .clickable(onClick = onRulesClick)
                                .testTag("header_info_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(text = "📜", fontSize = 11.sp)
                                Text(
                                    text = "RULES",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = GoldDark,
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }
                }

                // Second Row: Force Badge & Profile Trigger Pill
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Navy50,
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = SolidColor(TacticalNavy.copy(alpha = 0.2f))
                        ),
                        modifier = Modifier.clickable(onClick = onProfileClick)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "🎖️", fontSize = 11.sp)
                            Text(
                                text = forceName.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = TacticalNavy,
                                fontWeight = FontWeight.Black,
                                fontSize = 9.5.sp,
                                letterSpacing = 0.6.sp
                            )
                            Text(
                                text = "▼",
                                color = Slate400,
                                fontSize = 8.sp
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(CyberEmerald)
                        )
                        Text(
                            text = "7th CPC LIVE CALC",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyberEmerald,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 8.5.sp,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }
        }
    }
}

/**
 * Modern High-Precision Military Readiness Circular HUD Gauge
 */
@Composable
fun TacticalRadarGauge(
    score: Int,
    statusText: String,
    projectedCorpusStr: String,
    targetCorpusStr: String,
    isSurplus: Boolean,
    gapFormattedStr: String,
    onAuditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = (score / 100f).coerceIn(0f, 1f),
        animationSpec = spring(stiffness = 300f),
        label = "radar_gauge"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(5.dp, shape = RoundedCornerShape(26.dp))
            .clickable(onClick = onAuditClick)
            .testTag("readiness_radar_card"),
        shape = RoundedCornerShape(26.dp),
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
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Bar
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
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(if (score >= 70) CyberEmerald else if (score >= 50) Amber500 else SignalRose)
                    )
                    Text(
                        text = "RETIREMENT READINESS RADAR",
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
                    color = if (score >= 75) Emerald50 else if (score >= 50) Amber50 else Rose50,
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = SolidColor(
                            if (score >= 75) CyberEmerald.copy(alpha = 0.4f) else if (score >= 50) Amber500.copy(alpha = 0.4f) else SignalRose.copy(alpha = 0.4f)
                        )
                    )
                ) {
                    Text(
                        text = statusText.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (score >= 75) CyberEmerald else if (score >= 50) GoldDark else SignalRose,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 9.5.sp
                    )
                }
            }

            // High Precision Modern Arc Gauge
            Box(
                modifier = Modifier
                    .size(190.dp)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                val trackColor = Slate200
                val emeraldColor = CyberEmerald
                val goldColor = GoldMetallic
                val roseColor = SignalRose

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val strokeWidth = 14.dp.toPx()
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
                        score >= 80 -> emeraldColor
                        score >= 60 -> goldColor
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
                        text = "$score",
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Black,
                        color = TacticalObsidian,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 42.sp
                    )
                    Text(
                        text = "READINESS SCORE",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Slate500,
                        fontSize = 9.sp,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isSurplus) Emerald50 else Rose50,
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = SolidColor(if (isSurplus) CyberEmerald.copy(alpha = 0.3f) else SignalRose.copy(alpha = 0.3f))
                        )
                    ) {
                        Text(
                            text = if (isSurplus) "🛡️ FULLY DEFENDED" else "⚠️ GAP DEFICIT",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isSurplus) CyberEmerald else SignalRose,
                            fontSize = 9.5.sp,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            // Dual Metric Comparison Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Navy50)
                    .border(1.dp, LightBorder, RoundedCornerShape(16.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f).padding(end = 4.dp)) {
                    Text(
                        text = "PROJECTED CORPUS",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = projectedCorpusStr,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace,
                        color = TacticalNavy,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Box(modifier = Modifier.height(28.dp).width(1.dp).background(LightBorder))

                Column(
                    modifier = Modifier.weight(1f).padding(start = 4.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = if (isSurplus) "SURPLUS BUFFER" else "SHORTFALL GAP",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isSurplus) CyberEmerald else SignalRose,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = gapFormattedStr,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace,
                        color = if (isSurplus) CyberEmerald else SignalRose,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

/**
 * Superannuation Military HUD Card with 3 digital countdown pillars & milestone progress
 */
@Composable
fun SuperannuationHUDCard(
    retirementDate: String,
    yearsRemaining: Int,
    monthsRemaining: Int,
    daysRemaining: Int,
    progressFraction: Float,
    forceDisplayName: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(targetValue = progressFraction, label = "progress")

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .testTag("retirement_timeline_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = SolidColor(LightBorder)
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically, 
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(TacticalNavy.copy(alpha = 0.08f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("⏳", fontSize = 18.sp)
                    }
                    Column {
                        Text(
                            text = "SUPERANNUATION TIMELINE",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate700,
                            letterSpacing = 0.8.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = retirementDate,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.Monospace,
                            color = Slate900,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = GoldContainer,
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = SolidColor(GoldMetallic.copy(alpha = 0.4f))
                    )
                ) {
                    Text(
                        text = forceDisplayName,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = GoldDark,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 10.sp
                    )
                }
            }

            // 3-Pillar Digital Countdown Matrix
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CountdownPillar(number = "$yearsRemaining", unit = "YEARS", modifier = Modifier.weight(1f))
                CountdownPillar(number = "$monthsRemaining", unit = "MONTHS", modifier = Modifier.weight(1f))
                CountdownPillar(number = "$daysRemaining", unit = "DAYS", modifier = Modifier.weight(1f))
            }

            // Milestone Progress Bar
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(Slate100)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = animatedProgress.coerceIn(0.02f, 1f))
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(5.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(TacticalNavy, CyberEmerald)
                                )
                            )
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "Commission / Enlistment",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Superannuation Day",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun CountdownPillar(
    number: String,
    unit: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Slate50)
            .border(1.dp, LightBorder, RoundedCornerShape(14.dp))
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = number,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.Monospace,
                color = TacticalNavy
            )
            Text(
                text = unit,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.ExtraBold,
                color = Slate600,
                fontSize = 9.sp
            )
        }
    }
}

/**
 * Wealth Vault Section with Net Worth Hero and categorized asset cards
 */
@Composable
fun WealthVaultSection(
    netWorthData: NetWorthData,
    onEditVaultClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalAssets = netWorthData.totalAssets
    val totalLiabilities = netWorthData.totalLiabilities
    val netWorth = netWorthData.netWorth

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Vault Header with Total Net Worth
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, shape = RoundedCornerShape(24.dp))
                .clickable(onClick = onEditVaultClick)
                .testTag("current_wealth_card"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                        Text(
                            text = "TOTAL NET WORTH",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate500,
                            letterSpacing = 1.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = CurrencyFormatter.format(netWorth),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.Monospace,
                            color = TacticalNavy,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Button(
                        onClick = onEditVaultClick,
                        colors = ButtonDefaults.buttonColors(containerColor = TacticalNavy),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("✏️ Edit Vault", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.White)
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Slate50)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Total Assets: ${CurrencyFormatter.formatCompact(totalAssets)}",
                        fontWeight = FontWeight.Bold,
                        color = CyberEmerald,
                        fontSize = 12.sp,
                        modifier = Modifier.weight(1f).padding(end = 4.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Liabilities: -${CurrencyFormatter.formatCompact(totalLiabilities)}",
                        fontWeight = FontWeight.Bold,
                        color = SignalRose,
                        fontSize = 12.sp,
                        modifier = Modifier.weight(1f).padding(start = 4.dp),
                        textAlign = TextAlign.End,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Color-Coded Entry Cards
        Text(
            text = "YOUR ASSET & LIABILITY VAULT PILLARS",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.ExtraBold,
            color = Slate600,
            letterSpacing = 1.sp
        )

        // 2-Column Grid of High-Contrast Entry Badges
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                WealthEntryCard(
                    title = "GPF / EPF",
                    amount = netWorthData.gpfBalance,
                    totalAssets = totalAssets,
                    accentColor = GoldDark,
                    bgColor = GoldLight,
                    icon = "🏛️",
                    modifier = Modifier.weight(1f)
                )
                WealthEntryCard(
                    title = "NPS Tier-1",
                    amount = netWorthData.npsBalance,
                    totalAssets = totalAssets,
                    accentColor = CyberEmerald,
                    bgColor = Emerald50,
                    icon = "📈",
                    modifier = Modifier.weight(1f)
                )
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                WealthEntryCard(
                    title = "Mutual Funds",
                    amount = netWorthData.mutualFunds,
                    totalAssets = totalAssets,
                    accentColor = RoyalIndigo,
                    bgColor = Indigo50,
                    icon = "📊",
                    modifier = Modifier.weight(1f)
                )
                WealthEntryCard(
                    title = "Bank FDs & Cash",
                    amount = netWorthData.bankSavings + netWorthData.cashOnHand,
                    totalAssets = totalAssets,
                    accentColor = TacticalNavy,
                    bgColor = Navy50,
                    icon = "🏦",
                    modifier = Modifier.weight(1f)
                )
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                WealthEntryCard(
                    title = "PPF & Postal",
                    amount = netWorthData.ppfBalance,
                    totalAssets = totalAssets,
                    accentColor = ElectricCyan,
                    bgColor = ElectricCyanContainer,
                    icon = "📮",
                    modifier = Modifier.weight(1f)
                )
                WealthEntryCard(
                    title = "Gold & SGBs",
                    amount = netWorthData.goldValue,
                    totalAssets = totalAssets,
                    accentColor = GoldDark,
                    bgColor = Amber50,
                    icon = "🪙",
                    modifier = Modifier.weight(1f)
                )
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                WealthEntryCard(
                    title = "LIC / Insurance",
                    amount = netWorthData.licOrInsurancePremium,
                    totalAssets = totalAssets,
                    accentColor = Color(0xFF8B5CF6),
                    bgColor = Color(0xFFEDE9FE),
                    icon = "🛡️",
                    modifier = Modifier.weight(1f)
                )
                WealthEntryCard(
                    title = "Property",
                    amount = netWorthData.propertyValue,
                    totalAssets = totalAssets,
                    accentColor = Color(0xFF14B8A6),
                    bgColor = Color(0xFFCCFBF1),
                    icon = "🏠",
                    modifier = Modifier.weight(1f)
                )
            }

            if (totalLiabilities > 0) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    WealthEntryCard(
                        title = "Home Loan",
                        amount = netWorthData.homeLoan,
                        totalAssets = totalAssets,
                        accentColor = SignalRose,
                        bgColor = Rose50,
                        icon = "🏚️",
                        isLiability = true,
                        modifier = Modifier.weight(1f)
                    )
                    WealthEntryCard(
                        title = "Personal Loan",
                        amount = netWorthData.personalLoan,
                        totalAssets = totalAssets,
                        accentColor = SignalRose,
                        bgColor = Rose50,
                        icon = "⚠️",
                        isLiability = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    WealthEntryCard(
                        title = "Vehicle / Other Loan",
                        amount = netWorthData.vehicleLoan,
                        totalAssets = totalAssets,
                        accentColor = SignalRose,
                        bgColor = Rose50,
                        icon = "🚗",
                        isLiability = true,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun WealthEntryCard(
    title: String,
    amount: Double,
    totalAssets: Double,
    accentColor: Color,
    bgColor: Color,
    icon: String,
    isLiability: Boolean = false,
    modifier: Modifier = Modifier
) {
    val sharePercent = if (totalAssets > 0 && !isLiability) {
        ((amount / totalAssets) * 100).toInt()
    } else 0

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(bgColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(icon, fontSize = 18.sp)
                }

                if (!isLiability && sharePercent > 0) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = bgColor
                    ) {
                        Text(
                            text = "$sharePercent% Share",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = accentColor,
                            fontSize = 9.sp,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Slate700,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (isLiability) "-${CurrencyFormatter.formatCompact(amount)}" else CurrencyFormatter.formatCompact(amount),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    fontFamily = FontFamily.Monospace,
                    color = if (isLiability) SignalRose else Slate900,
                    fontSize = 17.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = CurrencyFormatter.format(amount),
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate500,
                    fontSize = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * Interactive Live SIP & Corpus Launchpad Card
 */
@Composable
fun InteractiveSipLaunchpad(
    currentSip: Double,
    stepUpPercent: Double,
    yearsRemaining: Int,
    onSipChange: (Double) -> Unit,
    onStepUpChange: (Double) -> Unit,
    conservativeCorpusStr: String,
    balancedCorpusStr: String,
    optimisticCorpusStr: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(24.dp))
            .testTag("corpus_scenarios_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically, 
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(RoyalIndigo.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🚀", fontSize = 18.sp)
                    }
                    Column {
                        Text(
                            text = "SIP & CORPUS LAUNCHPAD",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate500,
                            letterSpacing = 0.8.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Live Compounding Engine",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate900,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Indigo50
                ) {
                    Text(
                        text = "$yearsRemaining Yrs Horizon",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = RoyalIndigo,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 11.sp
                    )
                }
            }

            // Live Slider 1: Monthly SIP
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "Monthly SIP Investment",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate700,
                        modifier = Modifier.weight(1f).padding(end = 8.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        "₹${currentSip.toInt()} / mo",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace,
                        color = TacticalNavy,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Slider(
                    value = currentSip.toFloat(),
                    onValueChange = { onSipChange(it.toDouble()) },
                    valueRange = 5000f..100000f,
                    steps = 18,
                    colors = SliderDefaults.colors(
                        thumbColor = TacticalNavy,
                        activeTrackColor = TacticalNavy,
                        inactiveTrackColor = Slate200
                    )
                )
            }

            // Live Slider 2: Annual Step-Up %
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "Annual SIP Step-Up (with DA / Increment)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate700,
                        modifier = Modifier.weight(1f).padding(end = 8.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        "${stepUpPercent.toInt()}% p.a.",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace,
                        color = CyberEmerald,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Slider(
                    value = stepUpPercent.toFloat(),
                    onValueChange = { onStepUpChange(it.toDouble()) },
                    valueRange = 0f..25f,
                    steps = 4,
                    colors = SliderDefaults.colors(
                        thumbColor = CyberEmerald,
                        activeTrackColor = CyberEmerald,
                        inactiveTrackColor = Slate200
                    )
                )
            }

            // 3 Scenarios
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ScenarioBox(
                    title = "Conservative",
                    rate = "8.0%",
                    value = conservativeCorpusStr,
                    accentColor = Slate700,
                    modifier = Modifier.weight(1f)
                )
                ScenarioBox(
                    title = "Balanced",
                    rate = "10.5%",
                    value = balancedCorpusStr,
                    accentColor = CyberEmerald,
                    isHighlighted = true,
                    modifier = Modifier.weight(1.1f)
                )
                ScenarioBox(
                    title = "Optimistic",
                    rate = "12.5%",
                    value = optimisticCorpusStr,
                    accentColor = RoyalIndigo,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun ScenarioBox(
    title: String,
    rate: String,
    value: String,
    accentColor: Color,
    isHighlighted: Boolean = false,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (isHighlighted) Emerald50 else Slate50,
        border = CardDefaults.outlinedCardBorder().copy(
            brush = SolidColor(if (isHighlighted) CyberEmerald.copy(alpha = 0.5f) else LightBorder)
        ),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = if (isHighlighted) CyberEmerald else Slate600,
                fontWeight = FontWeight.Bold,
                fontSize = 9.5.sp
            )
            Text(
                text = rate,
                style = MaterialTheme.typography.labelSmall,
                color = Slate500,
                fontSize = 8.5.sp
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.Monospace,
                color = if (isHighlighted) CyberEmerald else TacticalNavy,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Ultra-Attractive Premium Floating Segmented Navigation Matrix with Inset Safe Padding
 */
@Composable
fun TacticalNavMatrix(
    currentTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .shadow(12.dp, shape = RoundedCornerShape(26.dp)),
        color = LightSurface,
        shape = RoundedCornerShape(26.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TacticalPillItem(
                icon = "🎯",
                label = "Radar",
                badge = null,
                activeColor = TacticalNavy,
                isSelected = currentTab == "DECK",
                onClick = { onTabSelected("DECK") },
                modifier = Modifier.weight(1f)
            )
            TacticalPillItem(
                icon = "🎖️",
                label = "Pension",
                badge = "7th CPC",
                activeColor = GoldDark,
                isSelected = currentTab == "PENSION",
                onClick = { onTabSelected("PENSION") },
                modifier = Modifier.weight(1.15f)
            )
            TacticalPillItem(
                icon = "💼",
                label = "Vault",
                badge = null,
                activeColor = CyberEmerald,
                isSelected = currentTab == "VAULT",
                onClick = { onTabSelected("VAULT") },
                modifier = Modifier.weight(1f)
            )
            TacticalPillItem(
                icon = "🚀",
                label = "SIP",
                badge = null,
                activeColor = RoyalIndigo,
                isSelected = currentTab == "SIP",
                onClick = { onTabSelected("SIP") },
                modifier = Modifier.weight(0.9f)
            )
            TacticalPillItem(
                icon = "🛡️",
                label = "Freedom",
                badge = null,
                activeColor = ElectricCyan,
                isSelected = currentTab == "FREEDOM",
                onClick = { onTabSelected("FREEDOM") },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun TacticalPillItem(
    icon: String,
    label: String,
    badge: String?,
    activeColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedBg by animateColorAsState(
        targetValue = if (isSelected) activeColor else Color.Transparent,
        label = "pill_bg"
    )

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = animatedBg,
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("nav_${label.lowercase()}"),
        shadowElevation = if (isSelected) 4.dp else 0.dp
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 2.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(icon, fontSize = 16.sp)
                if (badge != null && !isSelected) {
                    Spacer(modifier = Modifier.width(2.dp))
                    Box(
                        modifier = Modifier
                            .size(5.dp)
                            .clip(CircleShape)
                            .background(GoldMetallic)
                    )
                }
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (isSelected) Color.White else Slate600,
                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold,
                fontSize = 10.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun SavingsDisciplineCard(
    monthlySavings: Double,
    monthlyExpense: Double,
    modifier: Modifier = Modifier
) {
    val totalIncome = monthlySavings + monthlyExpense
    val savingsPercent = if (totalIncome > 0) (monthlySavings / totalIncome) * 100 else 0.0
    val expensePercent = if (totalIncome > 0) (monthlyExpense / totalIncome) * 100 else 0.0

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically, 
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(CyberEmerald.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("⚖️", fontSize = 18.sp)
                    }
                    Column {
                        Text(
                            text = "SAVINGS OVERVIEW",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate700,
                            letterSpacing = 0.8.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Monthly Cash Flow",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate900,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Savings", style = MaterialTheme.typography.labelMedium, color = CyberEmerald, fontWeight = FontWeight.Bold)
                        Text(
                            CurrencyFormatter.formatCompact(monthlySavings),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.Monospace,
                            color = Slate900
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Expenses", style = MaterialTheme.typography.labelMedium, color = Amber500, fontWeight = FontWeight.Bold)
                        Text(
                            CurrencyFormatter.formatCompact(monthlyExpense),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.Monospace,
                            color = Slate900
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(Amber500.copy(alpha = 0.3f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = (savingsPercent / 100).toFloat().coerceIn(0f, 1f))
                            .fillMaxHeight()
                            .background(CyberEmerald)
                    )
                }
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("${savingsPercent.toInt()}% Saved", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = CyberEmerald)
                    Text("${expensePercent.toInt()}% Spent", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Amber500)
                }
            }
        }
    }
}

@Composable
fun FinancialFreedomCard(
    userProfile: UserProfile,
    freedomResult: FinancialFreedomResult,
    corpusBalancedFutureValue: Double,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isSurplus = freedomResult.gapAmount >= 0
    val gapString = if (isSurplus) "+${CurrencyFormatter.formatCompact(freedomResult.gapAmount)}"
                    else "-${CurrencyFormatter.formatCompact(kotlin.math.abs(freedomResult.gapAmount))}"

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(24.dp))
            .testTag("freedom_matrix_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically, 
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Indigo50),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🎯", fontSize = 18.sp)
                    }
                    Column {
                        Text(
                            text = "FINANCIAL FREEDOM MATRIX",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate500,
                            letterSpacing = 1.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Post-Retirement Runway",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate900,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Button(
                    onClick = onEditClick,
                    colors = ButtonDefaults.buttonColors(containerColor = TacticalNavy),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier.height(34.dp)
                ) {
                    Text("✏️ Edit", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color.White)
                }
            }

            // Target vs Progress Visualization
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        text = "Funded: ${freedomResult.freedomPercentage}%",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isSurplus) CyberEmerald else Amber500
                    )
                    Text(
                        text = "Target: ${CurrencyFormatter.formatCompact(freedomResult.requiredCorpus)}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate600
                    )
                }
                
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(16.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Slate200)
                ) {
                    val progressFraction = (freedomResult.freedomPercentage / 100f).coerceIn(0f, 1f)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = progressFraction)
                            .fillMaxHeight()
                            .background(if (isSurplus) CyberEmerald else if (freedomResult.freedomPercentage > 60) Amber500 else SignalRose)
                    )
                }
            }

            // Gap & Action Panel
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (isSurplus) Emerald50 else Rose50)
                    .border(1.dp, if (isSurplus) Emerald100 else Rose100, RoundedCornerShape(16.dp))
                    .padding(14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isSurplus) "SURPLUS BUFFER" else "CORPUS SHORTFALL",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isSurplus) CyberEmerald else SignalRose,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = gapString,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.Monospace,
                            color = if (isSurplus) CyberEmerald else SignalRose,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (!isSurplus && freedomResult.additionalMonthlySipRequired > 0) {
                        Text(
                            text = "💡 Increase SIP by ${CurrencyFormatter.format(freedomResult.additionalMonthlySipRequired)}/mo to close gap.",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = SignalRose.copy(alpha = 0.8f)
                        )
                    } else if (isSurplus) {
                        Text(
                            text = "✅ Your runway outlives your targets. Stay the course.",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = CyberEmerald.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            // 2x2 Grid for core metrics
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MetricCard(
                    title = "Inflated Expense (${userProfile.expectedInflationRate}%)",
                    value = "₹${freedomResult.inflationAdjustedExpense.toInt()}/mo",
                    modifier = Modifier.weight(1f)
                )
                MetricCard(
                    title = "Est. Pension",
                    value = "₹${userProfile.expectedMonthlyPension.toInt()}/mo",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun MetricCard(title: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Slate50)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(title, style = MaterialTheme.typography.labelSmall, color = Slate500, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(
            value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Black,
            fontFamily = FontFamily.Monospace,
            color = Slate900,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
