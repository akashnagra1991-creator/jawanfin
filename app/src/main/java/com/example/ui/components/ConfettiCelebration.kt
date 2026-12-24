package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.domain.calculators.CurrencyFormatter
import com.example.model.SavingsGoal
import com.example.ui.theme.*
import kotlinx.coroutines.isActive
import kotlin.random.Random

enum class ParticleShape {
    RECTANGLE, CIRCLE, RIBBON
}

data class ConfettiParticle(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    var rotation: Float,
    var vRot: Float,
    var width: Float,
    var height: Float,
    val color: Color,
    val shape: ParticleShape,
    var alpha: Float = 1f,
    var life: Float = 1f,
    val decay: Float = 0.003f + Random.nextFloat() * 0.005f
)

/**
 * GenZ vibrant confetti palette colors
 */
val ConfettiColors = listOf(
    Color(0xFF20E58A), // Electric Mint
    Color(0xFF2563EB), // Primary Blue
    Color(0xFF00E5FF), // Neon Cyan
    Color(0xFFC084FC), // Cyber Violet
    Color(0xFFFFB800), // Neon Amber
    Color(0xFFFF3366), // Neon Rose
    Color(0xFFFFFFFF), // Crisp White
    Color(0xFF10B981)  // Emerald
)

fun createParticles(count: Int, startX: Float, startY: Float, spreadX: Float): List<ConfettiParticle> {
    return List(count) {
        val shape = when (Random.nextInt(3)) {
            0 -> ParticleShape.RECTANGLE
            1 -> ParticleShape.CIRCLE
            else -> ParticleShape.RIBBON
        }
        val size = Random.nextFloat() * 14f + 8f
        val color = ConfettiColors[Random.nextInt(ConfettiColors.size)]
        val angle = Random.nextFloat() * Math.PI.toFloat() * 2f
        val speed = Random.nextFloat() * 12f + 4f

        ConfettiParticle(
            x = startX + (Random.nextFloat() - 0.5f) * spreadX,
            y = startY + (Random.nextFloat() - 0.5f) * 60f,
            vx = kotlin.math.cos(angle) * speed * 0.8f,
            vy = (kotlin.math.sin(angle) * speed * 0.6f) - 6f, // burst upward first
            rotation = Random.nextFloat() * 360f,
            vRot = (Random.nextFloat() - 0.5f) * 16f,
            width = if (shape == ParticleShape.RIBBON) size * 0.5f else size,
            height = if (shape == ParticleShape.RIBBON) size * 1.8f else size,
            color = color,
            shape = shape,
            alpha = 1f,
            life = 1f
        )
    }
}

/**
 * Fullscreen / Container Confetti Canvas Overlay
 * Simulates physics with initial explosion velocity, gravity, air resistance, and flutter rotation.
 */
@Composable
fun ConfettiCanvas(
    modifier: Modifier = Modifier,
    particleCount: Int = 90,
    burstKey: Int = 0
) {
    var particles by remember { mutableStateOf<List<ConfettiParticle>>(emptyList()) }

    // Re-initialize particles whenever burstKey changes
    LaunchedEffect(burstKey) {
        val initialList = mutableListOf<ConfettiParticle>()
        // Top burst
        initialList.addAll(createParticles(particleCount / 2, 400f, 150f, 600f))
        // Center burst
        initialList.addAll(createParticles(particleCount / 2, 400f, 400f, 400f))
        particles = initialList

        var lastNanos = 0L
        while (isActive && particles.any { it.alpha > 0f }) {
            withFrameNanos { frameNanos ->
                if (lastNanos == 0L) lastNanos = frameNanos
                val dt = ((frameNanos - lastNanos) / 1_000_000_000f).coerceIn(0.008f, 0.033f)
                lastNanos = frameNanos

                particles.forEach { p ->
                    p.x += p.vx * 60f * dt
                    p.y += p.vy * 60f * dt
                    p.vy += 9.8f * 1.4f * dt // gravity
                    p.vx *= 0.985f // air drag
                    p.rotation += p.vRot
                    p.life -= p.decay
                    p.alpha = p.life.coerceIn(0f, 1f)
                }
            }
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        particles.forEach { p ->
            if (p.alpha > 0.02f) {
                rotate(p.rotation, pivot = Offset(p.x + p.width / 2f, p.y + p.height / 2f)) {
                    val pColor = p.color.copy(alpha = p.alpha)
                    when (p.shape) {
                        ParticleShape.CIRCLE -> {
                            drawCircle(
                                color = pColor,
                                radius = p.width / 2f,
                                center = Offset(p.x, p.y)
                            )
                        }
                        ParticleShape.RECTANGLE -> {
                            drawRect(
                                color = pColor,
                                topLeft = Offset(p.x, p.y),
                                size = Size(p.width, p.height)
                            )
                        }
                        ParticleShape.RIBBON -> {
                            drawRoundRect(
                                color = pColor,
                                topLeft = Offset(p.x, p.y),
                                size = Size(p.width, p.height),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(2f, 2f)
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Goal Completion Celebration Dialog
 * Full visual celebration modal triggered when a savings target reaches 100%.
 */
@Composable
fun GoalCompletionCelebrationDialog(
    goal: SavingsGoal,
    onDismiss: () -> Unit
) {
    var burstKey by remember { mutableStateOf(1) }
    val goalColor = Color(goal.colorHex)

    // Pulsing animation for the trophy icon
    val infiniteTransition = rememberInfiniteTransition(label = "trophy_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.72f))
                .testTag("dialog_goal_celebration"),
            contentAlignment = Alignment.Center
        ) {
            // Confetti animation rain across the entire screen
            ConfettiCanvas(
                modifier = Modifier.fillMaxSize(),
                burstKey = burstKey,
                particleCount = 100
            )

            // Centered Celebratory Card
            Surface(
                shape = RoundedCornerShape(26.dp),
                color = LightSurface,
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = SolidColor(FinTechGreen.copy(alpha = 0.75f))
                ),
                shadowElevation = 24.dp,
                modifier = Modifier
                    .fillMaxWidth(0.90f)
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Close button top right
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Slate500,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    // Pulsing Trophy Badge with glowing neon halo
                    Box(
                        modifier = Modifier
                            .scale(pulseScale)
                            .size(86.dp)
                            .clip(CircleShape)
                            .background(FinTechGreenContainer)
                            .border(3.dp, FinTechGreen, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = "Trophy",
                            tint = FinTechGreen,
                            modifier = Modifier.size(48.dp)
                        )
                    }

                    // Celebration Tag
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = FinTechGreenContainer
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = FinTechGreen,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = "100% TARGET CRUSHED! 🎉",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Black,
                                color = FinTechGreen,
                                fontSize = 11.sp,
                                letterSpacing = 1.sp
                            )
                        }
                    }

                    // Goal Headline
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = goal.title,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Black,
                            color = Slate900,
                            textAlign = TextAlign.Center,
                            fontSize = 22.sp
                        )
                        Text(
                            text = "Mission Target: ${CurrencyFormatter.format(goal.targetAmount)}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = goalColor,
                            fontSize = 16.sp
                        )
                    }

                    // Congratulatory Tribute Text
                    Text(
                        text = "Outstanding financial discipline! You have successfully accumulated the complete corpus for this goal. Your defense financial freedom readiness just leveled up!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Slate600,
                        textAlign = TextAlign.Center,
                        fontSize = 12.5.sp,
                        lineHeight = 18.sp
                    )

                    // Stats Snapshot Pod
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = LightSurfaceVariant,
                        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "FUNDED",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Slate500,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "100%",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = FinTechGreen,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 17.sp,
                                    fontFamily = FontFamily.SansSerif
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(26.dp)
                                    .background(LightBorder)
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "TOTAL SAVED",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Slate500,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = CurrencyFormatter.formatCompact(goal.currentAmount),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Slate900,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 17.sp
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(26.dp)
                                    .background(LightBorder)
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "STATUS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Slate500,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "READY",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = FinTechBlue,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 17.sp
                                )
                            }
                        }
                    }

                    // Action Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { burstKey++ },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_replay_confetti")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Celebration,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = FinTechAmber
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Confetti!", fontSize = 12.sp, color = Slate700, fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = FinTechGreen,
                                contentColor = Color.Black
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_claim_goal_victory")
                        ) {
                            Text(
                                text = "Claim Victory",
                                fontWeight = FontWeight.Black,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
