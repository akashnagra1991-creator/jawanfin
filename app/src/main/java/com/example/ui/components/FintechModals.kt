package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.domain.calculators.CurrencyFormatter
import com.example.model.FinancialFreedomResult
import com.example.model.ForceType
import com.example.model.ReadinessScoreResult
import com.example.model.UserProfile
import com.example.ui.theme.*

/**
 * Modern FinTech 5-Pillar Financial Audit Modal
 */
@Composable
fun ReadinessScoreAuditModal(
    readinessResult: ReadinessScoreResult,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.85f)
                .clip(RoundedCornerShape(24.dp)),
            color = LightSurface,
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "5-PILLAR FINANCIAL AUDIT",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate500,
                            letterSpacing = 1.sp,
                            fontSize = 11.sp
                        )
                        Text(
                            text = "Readiness Score: ${readinessResult.overallScore}/100",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate900
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Slate100)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Slate600,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)

                // Dynamic Pillars List
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    readinessResult.pillars.forEach { pillar ->
                        AuditPillarCard(
                            title = pillar.title,
                            score = pillar.score,
                            weight = "${(pillar.weight * 100).toInt()}% Weight",
                            description = pillar.observation
                        )
                    }
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FinTechBlue,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Understood & Close",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun AuditPillarCard(
    title: String,
    score: Int,
    weight: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Slate100,
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorderSubtle))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Slate900,
                    fontSize = 13.sp
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (score >= 70) FinTechGreenContainer else FinTechAmberContainer
                ) {
                    Text(
                        text = "$score/100",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (score >= 70) FinTechGreen else FinTechAmber,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        fontSize = 10.sp
                    )
                }
            }

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Slate600,
                fontSize = 11.5.sp
            )

            // Progress Bar
            LinearProgressIndicator(
                progress = { (score / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = if (score >= 70) FinTechGreen else FinTechAmber,
                trackColor = LightBorder,
            )
        }
    }
}

/**
 * Modern FinTech Financial Freedom Simulation Modal
 */
@Composable
fun FreedomSimulationModal(
    freedomResult: FinancialFreedomResult,
    userProfile: UserProfile,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.80f)
                .clip(RoundedCornerShape(24.dp)),
            color = LightSurface,
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "FINANCIAL FREEDOM TARGET",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate500,
                            letterSpacing = 1.sp,
                            fontSize = 11.sp
                        )
                        Text(
                            text = "Post-Retirement Diagnostics",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate900
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Slate100)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Slate600,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DiagnosticItemRow("Current Monthly Expenses", CurrencyFormatter.format(userProfile.currentMonthlyExpense))
                    DiagnosticItemRow("Inflation Rate Assumed", "${userProfile.expectedInflationRate}% / year")
                    DiagnosticItemRow("Future Inflated Expenses", CurrencyFormatter.format(freedomResult.inflationAdjustedExpense) + "/mo")
                    DiagnosticItemRow("Expected Monthly Pension", CurrencyFormatter.format(userProfile.expectedMonthlyPension) + "/mo")
                    DiagnosticItemRow("Net Monthly Deficit After Pension", CurrencyFormatter.format(freedomResult.monthlyShortfall) + "/mo")
                    DiagnosticItemRow("Required Freedom Corpus", CurrencyFormatter.format(freedomResult.requiredCorpus))
                    DiagnosticItemRow("Target Funding Status", "${freedomResult.freedomPercentage}% Funded")
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FinTechBlue,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Done",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun DiagnosticItemRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Slate100)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Slate600
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = Slate900
        )
    }
}

/**
 * Modern FinTech Directives & Rules Modal
 */
@Composable
fun RulesDirectivesModal(
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.85f)
                .clip(RoundedCornerShape(24.dp)),
            color = LightSurface,
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "REGULATORY GUIDELINES",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate500,
                            letterSpacing = 1.sp,
                            fontSize = 11.sp
                        )
                        Text(
                            text = "Defense & Govt Directives",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate900
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Slate100)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Slate600,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DirectiveRuleCard(
                        title = "7th CPC Service Pension (50% Basic Pay)",
                        description = "Pension is computed at 50% of the last drawn Basic Pay + MSP + NPA (if applicable), subject to minimum 20 years qualifying service for Officers and 15 years for JCO/OR."
                    )
                    DirectiveRuleCard(
                        title = "Maximum 50% Commutation for Armed Forces",
                        description = "Defense personnel can commute up to 50% of monthly basic pension into a lump-sum amount at the time of retirement. Full basic pension is restored after 15 years."
                    )
                    DirectiveRuleCard(
                        title = "DCRG Gratuity Cap of ₹25 Lakhs",
                        description = "Death-cum-Retirement Gratuity is capped at ₹25,00,000 as per latest Central Government orders following 50% DA benchmark revisions."
                    )
                    DirectiveRuleCard(
                        title = "300 Days Leave Encashment",
                        description = "Accumulated Earned Leave up to a maximum of 300 days is fully encashed at the time of superannuation, tax-exempt under Central Govt rules."
                    )
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FinTechBlue,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Close Directives",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun DirectiveRuleCard(
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Slate100,
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorderSubtle))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = Slate900,
                fontSize = 13.sp
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Slate600,
                fontSize = 11.5.sp,
                lineHeight = 17.sp
            )
        }
    }
}

/**
 * Modern FinTech Personnel Profile & Login Credentials Modal
 * Allows defense and central services personnel to edit their name,
 * rank, service identity, branch, login email, and superannuation parameters.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonnelProfileModal(
    profile: UserProfile,
    onSave: (UserProfile) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf(profile.name) }
    var email by remember { mutableStateOf(profile.email) }
    var serviceNumber by remember { mutableStateOf(profile.serviceNumber) }
    var selectedForce by remember { mutableStateOf(profile.forceType) }
    var birthDay by remember { mutableStateOf(profile.birthDay.toString()) }
    var birthMonth by remember { mutableStateOf(profile.birthMonth.toString()) }
    var birthYear by remember { mutableStateOf(profile.birthYear.toString()) }
    var joinYear by remember { mutableStateOf(profile.joinYear.toString()) }
    var superannuationAge by remember { mutableStateOf(profile.superannuationAge.toString()) }
    var expandedDropdown by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.92f)
                .clip(RoundedCornerShape(26.dp)),
            color = LightSurface,
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(FinTechBlueContainer)
                                .border(1.dp, FinTechBlue.copy(alpha = 0.3f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🪖", fontSize = 20.sp)
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                            Text(
                                text = "PERSONNEL PROFILE & LOGIN",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Slate500,
                                letterSpacing = 1.sp,
                                fontSize = 10.5.sp
                            )
                            Text(
                                text = "Edit Service Credentials",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Slate900
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Slate100)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Slate600,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)

                // Scrollable Form
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Quick Identity Presets Banner
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = Slate100,
                        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorderSubtle))
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "⚡ Quick Profile Autofill",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate700
                                )
                                Text(
                                    text = "Tap to load",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Slate500,
                                    fontSize = 10.sp
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                SuggestionChip(
                                    onClick = {
                                        name = "Akash Nagra"
                                        email = "akashnagra1991@gmail.com"
                                        serviceNumber = "IC-78241M"
                                        selectedForce = ForceType.INDIAN_ARMY
                                    },
                                    label = { Text("My Login (Akash Nagra)", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                                    colors = SuggestionChipDefaults.suggestionChipColors(
                                        containerColor = LightSurface,
                                        labelColor = FinTechBlue
                                    ),
                                    border = SuggestionChipDefaults.suggestionChipBorder(
                                        enabled = true,
                                        borderColor = FinTechBlue.copy(alpha = 0.4f)
                                    )
                                )
                                SuggestionChip(
                                    onClick = {
                                        name = "Capt. Akash Sharma"
                                        email = "akash.sharma@def.in"
                                        serviceNumber = "IC-78241M"
                                        selectedForce = ForceType.INDIAN_ARMY
                                    },
                                    label = { Text("Capt. Akash Sharma", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                                    colors = SuggestionChipDefaults.suggestionChipColors(
                                        containerColor = LightSurface,
                                        labelColor = Slate800
                                    )
                                )
                            }
                        }
                    }

                    // Section 1: Identity & Name
                    Text(
                        text = "1. OFFICER / PERSONNEL NAME",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        letterSpacing = 0.8.sp
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Full Name with Rank") },
                        placeholder = { Text("e.g. Capt. Akash Sharma or Akash Nagra") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("profile_name_input"),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(FinTechBlue),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )

                    // Quick Rank prefix chips
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Add Rank:",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            fontSize = 11.sp
                        )
                        val rankPrefixes = listOf("Capt.", "Maj.", "Lt. Col.", "Col.", "Subedar", "Havildar")
                        rankPrefixes.forEach { rank ->
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Slate200.copy(alpha = 0.6f),
                                modifier = Modifier.clickable {
                                    val cleaned = name.replace(Regex("^(Capt\\.|Maj\\.|Lt\\. Col\\.|Col\\.|Subedar|Havildar)\\s*"), "").trim()
                                    name = "$rank $cleaned"
                                }
                            ) {
                                Text(
                                    text = rank,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Slate800,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }

                    // Section 2: Account & Service Number
                    Text(
                        text = "2. LOGIN CREDENTIALS & SERVICE NO.",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        letterSpacing = 0.8.sp
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Account Login Email") },
                        placeholder = { Text("akashnagra1991@gmail.com") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("profile_email_input"),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(FinTechBlue),
                        textStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                    )

                    OutlinedTextField(
                        value = serviceNumber,
                        onValueChange = { serviceNumber = it },
                        label = { Text("Service Number / Personnel ID") },
                        placeholder = { Text("e.g. IC-78241M") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("profile_service_number_input"),
                        shape = RoundedCornerShape(12.dp),
                        colors = jawanTextFieldColors(FinTechBlue),
                        textStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                    )

                    // Section 3: Branch of Service
                    Text(
                        text = "3. BRANCH OF SERVICE",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        letterSpacing = 0.8.sp
                    )

                    ExposedDropdownMenuBox(
                        expanded = expandedDropdown,
                        onExpandedChange = { expandedDropdown = !expandedDropdown }
                    ) {
                        OutlinedTextField(
                            value = selectedForce.displayName,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Force / Organization") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedDropdown) },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                                .testTag("profile_force_dropdown"),
                            shape = RoundedCornerShape(12.dp),
                            colors = jawanTextFieldColors(FinTechBlue),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        ExposedDropdownMenu(
                            expanded = expandedDropdown,
                            onDismissRequest = { expandedDropdown = false }
                        ) {
                            ForceType.values().forEach { force ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            force.displayName,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Slate900
                                        )
                                    },
                                    onClick = {
                                        selectedForce = force
                                        superannuationAge = force.defaultRetirementAge.toString()
                                        expandedDropdown = false
                                    }
                                )
                            }
                        }
                    }

                    // Section 4: Date of Birth & Service Dates
                    Text(
                        text = "4. SERVICE TIMELINE & RETIREMENT AGE",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        letterSpacing = 0.8.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = birthDay,
                            onValueChange = { birthDay = it },
                            label = { Text("Day") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = jawanTextFieldColors(FinTechBlue),
                            textStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        OutlinedTextField(
                            value = birthMonth,
                            onValueChange = { birthMonth = it },
                            label = { Text("Month") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = jawanTextFieldColors(FinTechBlue),
                            textStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        OutlinedTextField(
                            value = birthYear,
                            onValueChange = { birthYear = it },
                            label = { Text("Birth Year") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1.3f),
                            shape = RoundedCornerShape(10.dp),
                            colors = jawanTextFieldColors(FinTechBlue),
                            textStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = joinYear,
                            onValueChange = { joinYear = it },
                            label = { Text("Commission / Join Year") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = jawanTextFieldColors(FinTechBlue),
                            textStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        OutlinedTextField(
                            value = superannuationAge,
                            onValueChange = { superannuationAge = it },
                            label = { Text("Retirement Age") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = jawanTextFieldColors(FinTechBlue),
                            textStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }

                HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)

                // Bottom Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Cancel",
                            fontWeight = FontWeight.SemiBold,
                            color = Slate700
                        )
                    }

                    Button(
                        onClick = {
                            val bY = birthYear.toIntOrNull() ?: profile.birthYear
                            val bM = (birthMonth.toIntOrNull() ?: profile.birthMonth).coerceIn(1, 12)
                            val bD = (birthDay.toIntOrNull() ?: profile.birthDay).coerceIn(1, 31)
                            val jY = joinYear.toIntOrNull() ?: profile.joinYear
                            val sAge = superannuationAge.toIntOrNull() ?: profile.superannuationAge

                            val finalName = if (name.isBlank()) "Capt. Akash Sharma" else name.trim()
                            val finalEmail = if (email.isBlank()) profile.email else email.trim()
                            val finalServiceNo = if (serviceNumber.isBlank()) profile.serviceNumber else serviceNumber.trim()

                            onSave(
                                profile.copy(
                                    name = finalName,
                                    email = finalEmail,
                                    serviceNumber = finalServiceNo,
                                    forceType = selectedForce,
                                    birthYear = bY,
                                    birthMonth = bM,
                                    birthDay = bD,
                                    joinYear = jY,
                                    superannuationAge = sAge
                                )
                            )
                        },
                        modifier = Modifier
                            .weight(1.5f)
                            .height(48.dp)
                            .testTag("save_profile_btn"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FinTechBlue,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Save & Update Profile",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

