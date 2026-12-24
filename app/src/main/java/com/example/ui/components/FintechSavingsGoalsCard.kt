package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.domain.calculators.CurrencyFormatter
import com.example.model.AvailableSavingsThemeColors
import com.example.model.SavingsCategory
import com.example.model.SavingsGoal
import com.example.ui.theme.*
import java.util.UUID

/**
 * GenZ Circular Progress Indicator
 * Modern animated circular progress ring with neon stroke, smooth easing,
 * background track, and center content (percentage / completion checkmark).
 */
@Composable
fun GenZCircularProgressIndicator(
    progress: Float, // 0f to 1f
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 7.dp,
    trackColor: Color = LightBorder.copy(alpha = 0.4f),
    progressColor: Color = FinTechGreen,
    showGlow: Boolean = true,
    centerContent: @Composable BoxScope.() -> Unit = {}
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing),
        label = "circular_progress_anim"
    )

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = strokeWidth.toPx()
            val diameter = size.minDimension - strokePx
            val radius = diameter / 2f
            val centerOffset = Offset(size.width / 2f, size.height / 2f)
            val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
            val arcSize = Size(diameter, diameter)

            // Background full circular track
            drawCircle(
                color = trackColor,
                radius = radius,
                center = centerOffset,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )

            // Outer subtle neon glow arc
            if (showGlow && animatedProgress > 0f) {
                drawArc(
                    color = progressColor.copy(alpha = 0.25f),
                    startAngle = -90f,
                    sweepAngle = 360f * animatedProgress,
                    useCenter = false,
                    topLeft = Offset(topLeft.x - 2f, topLeft.y - 2f),
                    size = Size(diameter + 4f, diameter + 4f),
                    style = Stroke(width = strokePx + 4f, cap = StrokeCap.Round)
                )
            }

            // Foreground animated progress arc
            if (animatedProgress > 0f) {
                drawArc(
                    color = progressColor,
                    startAngle = -90f,
                    sweepAngle = 360f * animatedProgress,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
            content = centerContent
        )
    }
}

/**
 * Returns a suitable icon for the given savings goal category.
 */
fun getCategoryIcon(category: SavingsCategory): ImageVector = when (category) {
    SavingsCategory.EMERGENCY -> Icons.Default.Shield
    SavingsCategory.VEHICLE -> Icons.Default.DirectionsCar
    SavingsCategory.HOME -> Icons.Default.Home
    SavingsCategory.TECH -> Icons.Default.Laptop
    SavingsCategory.TRAVEL -> Icons.Default.Flight
    SavingsCategory.INVESTMENT -> Icons.Default.TrendingUp
    SavingsCategory.EDUCATION -> Icons.Default.School
    SavingsCategory.CELEBRATION -> Icons.Default.CardGiftcard
}

/**
 * Main Overview Tab Savings Goals Card
 */
@Composable
fun FintechSavingsGoalsCard(
    goals: List<SavingsGoal>,
    onAddGoalClick: () -> Unit,
    onEditGoalClick: (SavingsGoal) -> Unit,
    onDeleteGoalClick: (String) -> Unit,
    onContributeGoalClick: (SavingsGoal) -> Unit,
    onCelebrateGoalClick: (SavingsGoal) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf("ALL") }

    val totalTarget = remember(goals) { goals.sumOf { it.targetAmount } }
    val totalSaved = remember(goals) { goals.sumOf { it.currentAmount } }
    val overallProgress = if (totalTarget > 0) (totalSaved / totalTarget).toFloat().coerceIn(0f, 1f) else 0f
    val overallPercent = (overallProgress * 100).toInt()
    val completedCount = remember(goals) { goals.count { it.isCompleted } }

    val filteredGoals = remember(goals, selectedFilter) {
        when (selectedFilter) {
            "ACTIVE" -> goals.filter { !it.isCompleted }
            "COMPLETED" -> goals.filter { it.isCompleted }
            else -> goals
        }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("fintech_savings_goals_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(FinTechGreen)
                        )
                        Text(
                            text = "SAVINGS GOALS & TARGETS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate500,
                            letterSpacing = 1.sp,
                            fontSize = 11.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = "Financial Mission Milestones",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = Slate900,
                        fontSize = 17.sp
                    )
                }

                // Add Goal CTA Button
                Button(
                    onClick = onAddGoalClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FinTechBlue,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("btn_add_savings_goal")
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Goal",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "New Target",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }

            // Overview Progress Summary Pod
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = LightSurfaceVariant,
                border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorderSubtle)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Mini circular progress ring for overall target progress
                    GenZCircularProgressIndicator(
                        progress = overallProgress,
                        modifier = Modifier.size(58.dp),
                        strokeWidth = 6.dp,
                        trackColor = LightBorder.copy(alpha = 0.5f),
                        progressColor = FinTechGreen
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "$overallPercent%",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Black,
                                color = Slate900,
                                fontSize = 13.sp,
                                fontFamily = FontFamily.SansSerif
                            )
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Total Target Corpus",
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate500,
                                fontSize = 11.sp
                            )
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = if (completedCount > 0) FinTechGreenContainer else FinTechBlueContainer
                            ) {
                                Text(
                                    text = "$completedCount/${goals.size} WON",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (completedCount > 0) FinTechGreen else FinTechBlue,
                                    fontSize = 9.sp,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Text(
                            text = "${CurrencyFormatter.formatCompact(totalSaved)} of ${CurrencyFormatter.formatCompact(totalTarget)}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = Slate900,
                            fontSize = 16.sp,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )

                        val remaining = (totalTarget - totalSaved).coerceAtLeast(0.0)
                        Text(
                            text = if (remaining > 0) "₹${CurrencyFormatter.formatCompact(remaining)} remaining across all targets" else "All targets crushed! Outstanding job! 🎉",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (remaining > 0) Slate600 else FinTechGreen,
                            fontSize = 11.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Quick Filter Tabs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    "ALL" to "All (${goals.size})",
                    "ACTIVE" to "In Progress (${goals.count { !it.isCompleted }})",
                    "COMPLETED" to "Completed ($completedCount)"
                ).forEach { (key, label) ->
                    val isSelected = selectedFilter == key
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) FinTechBlue else LightSurfaceSubtle,
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = SolidColor(if (isSelected) FinTechBlue else LightBorder)
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { selectedFilter = key }
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else Slate700,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Goals List
            if (filteredGoals.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Savings,
                            contentDescription = null,
                            tint = Slate400,
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = if (selectedFilter == "COMPLETED") "No completed targets yet. Keep pushing!" else "No savings targets found.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Slate600,
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center
                        )
                        if (selectedFilter != "COMPLETED") {
                            OutlinedButton(
                                onClick = onAddGoalClick,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Text("Define First Target", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    filteredGoals.forEach { goal ->
                        FintechGoalItemCard(
                            goal = goal,
                            onEdit = { onEditGoalClick(goal) },
                            onDelete = { onDeleteGoalClick(goal.id) },
                            onContribute = { onContributeGoalClick(goal) },
                            onCelebrate = { onCelebrateGoalClick(goal) }
                        )
                    }
                }
            }
        }
    }
}

/**
 * Individual Goal Card with Circular Progress Indicator, Pace, and Actions
 */
@Composable
fun FintechGoalItemCard(
    goal: SavingsGoal,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onContribute: () -> Unit,
    onCelebrate: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val goalColor = Color(goal.colorHex)
    val isCompleted = goal.isCompleted
    val progressPercent = goal.progressPercent

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = LightSurfaceVariant,
        border = CardDefaults.outlinedCardBorder().copy(
            brush = SolidColor(if (isCompleted) FinTechGreen.copy(alpha = 0.5f) else LightBorder)
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("savings_goal_card_${goal.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Category Badge & Actions Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f).padding(end = 4.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = goalColor.copy(alpha = 0.16f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        ) {
                            Icon(
                                imageVector = getCategoryIcon(goal.category),
                                contentDescription = null,
                                tint = goalColor,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = goal.category.displayName,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = goalColor,
                                fontSize = 10.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    if (isCompleted) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = FinTechGreenContainer,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { onCelebrate() }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp),
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "CRUSHED! 🎉",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = FinTechGreen,
                                    fontSize = 9.sp
                                )
                            }
                        }
                    } else if (goal.targetDateStr.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = LightSurfaceSubtle
                        ) {
                            Text(
                                text = goal.targetDateStr,
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate500,
                                fontSize = 9.sp,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                // Edit & Delete icons
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    IconButton(
                        onClick = onEdit,
                        modifier = Modifier
                            .size(28.dp)
                            .testTag("btn_edit_goal_${goal.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit Goal",
                            tint = Slate500,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier
                            .size(28.dp)
                            .testTag("btn_delete_goal_${goal.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete Goal",
                            tint = Slate500,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
            }

            // Main Goal Content Row: Circular Indicator + Numbers
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Circular Progress Indicator (70dp)
                GenZCircularProgressIndicator(
                    progress = goal.progressFraction,
                    modifier = Modifier.size(68.dp),
                    strokeWidth = 7.dp,
                    trackColor = LightBorder.copy(alpha = 0.5f),
                    progressColor = goalColor,
                    showGlow = true
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        if (isCompleted) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Completed",
                                tint = FinTechGreen,
                                modifier = Modifier.size(22.dp)
                            )
                        } else {
                            Text(
                                text = "$progressPercent%",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = Slate900,
                                fontSize = 15.sp,
                                fontFamily = FontFamily.SansSerif
                            )
                            Text(
                                text = "DONE",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate500,
                                fontSize = 8.5.sp,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                }

                // Details Column
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = goal.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate900,
                        fontSize = 15.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = CurrencyFormatter.format(goal.currentAmount),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate900,
                            fontSize = 13.5.sp
                        )
                        Text(
                            text = "/ ${CurrencyFormatter.format(goal.targetAmount)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            fontSize = 11.5.sp
                        )
                    }

                    if (!isCompleted) {
                        val remaining = goal.remainingAmount
                        val monthsLeft = goal.estimatedMonthsLeft
                        val paceText = buildString {
                            append("₹${CurrencyFormatter.formatCompact(remaining)} left")
                            if (monthsLeft != null && monthsLeft > 0) {
                                append(" • ~${monthsLeft}m at ₹${CurrencyFormatter.formatCompact(goal.monthlyContribution)}/mo")
                            } else if (goal.monthlyContribution > 0) {
                                append(" • ₹${CurrencyFormatter.formatCompact(goal.monthlyContribution)}/mo")
                            }
                        }
                        Text(
                            text = paceText,
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate600,
                            fontSize = 10.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    } else {
                        Text(
                            text = "Target fully funded & ready to deploy!",
                            style = MaterialTheme.typography.labelSmall,
                            color = FinTechGreen,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.5.sp
                        )
                    }

                    if (goal.note.isNotBlank()) {
                        Text(
                            text = goal.note,
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            fontSize = 10.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Bottom Action Row
            if (isCompleted) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = onCelebrate,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FinTechGreen,
                            contentColor = Color.Black
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("btn_celebrate_goal_${goal.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Celebration,
                            contentDescription = null,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Celebrate Victory! 🎉",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Black,
                            fontSize = 11.5.sp
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onContribute,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = LightSurface,
                            contentColor = goalColor
                        ),
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = SolidColor(goalColor.copy(alpha = 0.6f))
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("btn_contribute_goal_${goal.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Add Funds",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.5.sp
                        )
                    }
                }
            }
        }
    }
}

/**
 * Modal Dialog to Create or Edit a Savings Goal
 */
@Composable
fun CreateOrEditSavingsGoalModal(
    existingGoal: SavingsGoal? = null,
    onSave: (SavingsGoal) -> Unit,
    onDismiss: () -> Unit
) {
    var title by remember { mutableStateOf(existingGoal?.title ?: "") }
    var selectedCategory by remember { mutableStateOf(existingGoal?.category ?: SavingsCategory.EMERGENCY) }
    var targetAmountText by remember { mutableStateOf(existingGoal?.targetAmount?.toLong()?.toString() ?: "200000") }
    var currentAmountText by remember { mutableStateOf(existingGoal?.currentAmount?.toLong()?.toString() ?: "50000") }
    var monthlyContributionText by remember { mutableStateOf(existingGoal?.monthlyContribution?.toLong()?.toString() ?: "10000") }
    var targetDateStr by remember { mutableStateOf(existingGoal?.targetDateStr ?: "Dec 2026") }
    var selectedColorHex by remember { mutableStateOf(existingGoal?.colorHex ?: selectedCategory.defaultColorHex) }
    var note by remember { mutableStateOf(existingGoal?.note ?: "") }

    var errorMessage by remember { mutableStateOf<String?>(null) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = LightSurface,
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder)),
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .padding(vertical = 16.dp)
                .testTag("dialog_create_edit_goal")
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (existingGoal != null) "Edit Financial Target" else "New Savings Target",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = Slate900,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "Define targets, monthly allocations & track with circular rings",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            fontSize = 11.sp
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Slate500)
                    }
                }

                HorizontalDivider(color = LightBorderSubtle)

                // Error Banner if present
                if (errorMessage != null) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = FinTechRoseContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = errorMessage ?: "",
                            style = MaterialTheme.typography.labelSmall,
                            color = FinTechRose,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(8.dp),
                            fontSize = 11.sp
                        )
                    }
                }

                // Goal Title Input
                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        errorMessage = null
                    },
                    label = { Text("Target Name") },
                    placeholder = { Text("e.g. Royal Enfield Himalayan, Down-Payment") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_goal_title"),
                    shape = RoundedCornerShape(12.dp),
                    colors = jawanTextFieldColors(FinTechBlue),
                    singleLine = true
                )

                // Category Chips Selector
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Category & Mission Type",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate600,
                        fontSize = 11.sp
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val visibleCategories = listOf(
                            SavingsCategory.EMERGENCY,
                            SavingsCategory.VEHICLE,
                            SavingsCategory.HOME,
                            SavingsCategory.TECH
                        )
                        visibleCategories.forEach { cat ->
                            val isSelected = selectedCategory == cat
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSelected) Color(cat.defaultColorHex).copy(alpha = 0.18f) else LightSurfaceSubtle,
                                border = CardDefaults.outlinedCardBorder().copy(
                                    brush = SolidColor(if (isSelected) Color(cat.defaultColorHex) else LightBorder)
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable {
                                        selectedCategory = cat
                                        if (existingGoal == null) {
                                            selectedColorHex = cat.defaultColorHex
                                        }
                                    }
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 2.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Icon(
                                        imageVector = getCategoryIcon(cat),
                                        contentDescription = null,
                                        tint = if (isSelected) Color(cat.defaultColorHex) else Slate600,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = cat.displayName.split(" ").first(),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) Color(cat.defaultColorHex) else Slate700,
                                        fontSize = 9.5.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                // Target Amount & Current Saved Amount (Side by Side)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = targetAmountText,
                        onValueChange = { targetAmountText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Target (₹)") },
                        leadingIcon = { Text("₹", fontWeight = FontWeight.Bold, color = FinTechBlue) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("input_goal_target"),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(FinTechBlue),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = currentAmountText,
                        onValueChange = { currentAmountText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Saved Now (₹)") },
                        leadingIcon = { Text("₹", fontWeight = FontWeight.Bold, color = FinTechGreen) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("input_goal_saved"),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(FinTechGreen),
                        singleLine = true
                    )
                }

                // Monthly Allocation & Timeline
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = monthlyContributionText,
                        onValueChange = { monthlyContributionText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Monthly SIP (₹)") },
                        leadingIcon = { Text("₹", fontWeight = FontWeight.Bold, color = Slate500) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("input_goal_monthly"),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(FinTechBlue),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = targetDateStr,
                        onValueChange = { targetDateStr = it },
                        label = { Text("Timeline") },
                        placeholder = { Text("e.g. Dec 2026") },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("input_goal_timeline"),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(FinTechBlue),
                        singleLine = true
                    )
                }

                // Color Theme Palette Picker (GenZ neon accents)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "GenZ Accent Color Indicator",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate600,
                        fontSize = 11.sp
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AvailableSavingsThemeColors.forEach { option ->
                            val isColorSelected = selectedColorHex == option.colorHex
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color(option.colorHex))
                                    .border(
                                        width = if (isColorSelected) 3.dp else 1.dp,
                                        color = if (isColorSelected) Color.White else Color.Transparent,
                                        shape = CircleShape
                                    )
                                    .clickable { selectedColorHex = option.colorHex },
                                contentAlignment = Alignment.Center
                            ) {
                                if (isColorSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = option.name,
                                        tint = if (option.colorHex == 0xFF20E58A || option.colorHex == 0xFF00E5FF || option.colorHex == 0xFFFFB800) Color.Black else Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Optional Notes
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Notes / Motivation (Optional)") },
                    placeholder = { Text("e.g. Dedicated emergency fund for high-altitude deployment") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = jawanTextFieldColors(FinTechBlue),
                    maxLines = 2
                )

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel", color = Slate600)
                    }
                    Button(
                        onClick = {
                            if (title.isBlank()) {
                                errorMessage = "Please enter a target name"
                                return@Button
                            }
                            val targetAmt = targetAmountText.toDoubleOrNull() ?: 0.0
                            if (targetAmt <= 0) {
                                errorMessage = "Please specify a target amount greater than 0"
                                return@Button
                            }
                            val savedAmt = currentAmountText.toDoubleOrNull() ?: 0.0
                            val monthly = monthlyContributionText.toDoubleOrNull() ?: 0.0

                            val updated = SavingsGoal(
                                id = existingGoal?.id ?: UUID.randomUUID().toString(),
                                title = title.trim(),
                                category = selectedCategory,
                                targetAmount = targetAmt,
                                currentAmount = savedAmt,
                                monthlyContribution = monthly,
                                targetDateStr = targetDateStr.trim(),
                                colorHex = selectedColorHex,
                                note = note.trim()
                            )
                            onSave(updated)
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FinTechBlue,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("btn_save_goal")
                    ) {
                        Text("Save Target", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

/**
 * Quick Contribute / Add Funds Modal Dialog
 */
@Composable
fun QuickContributeSavingsGoalModal(
    goal: SavingsGoal,
    onConfirmContribution: (Double) -> Unit,
    onDismiss: () -> Unit
) {
    var depositAmountText by remember { mutableStateOf("10000") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val goalColor = Color(goal.colorHex)

    val depositAmount = depositAmountText.toDoubleOrNull() ?: 0.0
    val newTotal = goal.currentAmount + depositAmount
    val newProgress = if (goal.targetAmount > 0) (newTotal / goal.targetAmount).toFloat().coerceIn(0f, 1f) else 0f
    val newPercent = (newProgress * 100).toInt()

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = LightSurface,
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder)),
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .padding(vertical = 16.dp)
                .testTag("dialog_quick_contribute")
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Add Funds to Target",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = Slate900,
                            fontSize = 18.sp
                        )
                        Text(
                            text = goal.title,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = goalColor,
                            fontSize = 13.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Slate500)
                    }
                }

                HorizontalDivider(color = LightBorderSubtle)

                // Current vs Projected Indicator Pod
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = LightSurfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        GenZCircularProgressIndicator(
                            progress = newProgress,
                            modifier = Modifier.size(62.dp),
                            strokeWidth = 6.dp,
                            progressColor = goalColor
                        ) {
                            Text(
                                text = "$newPercent%",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = Slate900,
                                fontSize = 14.sp
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = "Current: ${CurrencyFormatter.format(goal.currentAmount)} (${goal.progressPercent}%)",
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate500,
                                fontSize = 11.sp
                            )
                            Text(
                                text = "After: ${CurrencyFormatter.format(newTotal)} of ${CurrencyFormatter.format(goal.targetAmount)}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate900,
                                fontSize = 13.sp
                            )
                            val remainingAfter = (goal.targetAmount - newTotal).coerceAtLeast(0.0)
                            Text(
                                text = if (remainingAfter > 0) "Remaining: ${CurrencyFormatter.format(remainingAfter)}" else "🎉 Target fully unlocked!",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (remainingAfter > 0) Slate600 else FinTechGreen,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }
                    }
                }

                // Quick Preset Chips (+₹5k, +₹10k, +₹25k, +₹50k)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Quick Addition",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate600,
                        fontSize = 11.sp
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(5000L, 10000L, 25000L, 50000L).forEach { preset ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = LightSurfaceSubtle,
                                border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder)),
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable {
                                        depositAmountText = preset.toString()
                                        errorMessage = null
                                    }
                            ) {
                                Text(
                                    text = "+₹${preset / 1000}k",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = FinTechBlue,
                                    fontSize = 11.sp,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                        }
                    }
                }

                // Custom Amount Input Field
                OutlinedTextField(
                    value = depositAmountText,
                    onValueChange = {
                        depositAmountText = it.filter { ch -> ch.isDigit() }
                        errorMessage = null
                    },
                    label = { Text("Deposit Amount (₹)") },
                    leadingIcon = { Text("₹", fontWeight = FontWeight.Bold, color = FinTechGreen) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_deposit_amount"),
                    shape = RoundedCornerShape(12.dp),
                    colors = jawanTextFieldColors(FinTechGreen),
                    singleLine = true
                )

                if (errorMessage != null) {
                    Text(
                        text = errorMessage ?: "",
                        style = MaterialTheme.typography.labelSmall,
                        color = FinTechRose,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                }

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel", color = Slate600)
                    }
                    Button(
                        onClick = {
                            val amt = depositAmountText.toDoubleOrNull() ?: 0.0
                            if (amt <= 0) {
                                errorMessage = "Please enter an amount greater than 0"
                                return@Button
                            }
                            onConfirmContribution(amt)
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FinTechGreen,
                            contentColor = Color.Black
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("btn_confirm_contribution")
                    ) {
                        Text("Add Funds", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
