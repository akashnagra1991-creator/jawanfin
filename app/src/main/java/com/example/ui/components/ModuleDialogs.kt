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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.domain.calculators.CurrencyFormatter
import com.example.model.*
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RetirementDateModal(
    profile: UserProfile,
    onSave: (UserProfile) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf(profile.name) }
    var selectedForce by remember { mutableStateOf(profile.forceType) }
    var birthYear by remember { mutableStateOf(profile.birthYear.toString()) }
    var birthMonth by remember { mutableStateOf(profile.birthMonth.toString()) }
    var birthDay by remember { mutableStateOf(profile.birthDay.toString()) }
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
                .fillMaxHeight(0.88f)
                .clip(RoundedCornerShape(28.dp)),
            color = LightSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(TacticalNavy.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🎖️", fontSize = 16.sp)
                            }
                            Text(
                                text = "Service & Retirement Rules",
                                style = MaterialTheme.typography.titleMedium,
                                color = TacticalObsidian,
                                fontWeight = FontWeight.ExtraBold,
                                maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = "Central Govt Superannuation Directives",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Slate500)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Officer / Personnel Name
                    Text(
                        text = "Officer / Personnel Name & Rank",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate800
                    )
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        placeholder = { Text("e.g. Capt. Akash Sharma") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("retirement_modal_name_input"),
                        shape = RoundedCornerShape(14.dp),
                        colors = jawanTextFieldColors(TacticalNavy),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )

                    // Force selector
                    Text(
                        text = "Force / Branch of Service",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate800
                    )
                    ExposedDropdownMenuBox(
                        expanded = expandedDropdown,
                        onExpandedChange = { expandedDropdown = !expandedDropdown }
                    ) {
                        OutlinedTextField(
                            value = selectedForce.displayName,
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedDropdown) },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = jawanTextFieldColors(TacticalNavy),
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
                                        expandedDropdown = false
                                    }
                                )
                            }
                        }
                    }

                    // DOB Row
                    Text(
                        text = "Date of Birth (DD / MM / YYYY)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate800
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = birthDay,
                            onValueChange = { birthDay = it },
                            label = { Text("Day", fontWeight = FontWeight.Bold) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = jawanTextFieldColors(TacticalNavy),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        OutlinedTextField(
                            value = birthMonth,
                            onValueChange = { birthMonth = it },
                            label = { Text("Month", fontWeight = FontWeight.Bold) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = jawanTextFieldColors(TacticalNavy),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        OutlinedTextField(
                            value = birthYear,
                            onValueChange = { birthYear = it },
                            label = { Text("Year", fontWeight = FontWeight.Bold) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1.4f),
                            shape = RoundedCornerShape(12.dp),
                            colors = jawanTextFieldColors(TacticalNavy),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }

                    // Joining Year
                    Text(
                        text = "Year of Joining Service",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate800
                    )
                    OutlinedTextField(
                        value = joinYear,
                        onValueChange = { joinYear = it },
                        placeholder = { Text("e.g. 2007") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = jawanTextFieldColors(TacticalNavy),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )

                    // Superannuation Age
                    Text(
                        text = "Superannuation Age (Standard: 60 Years)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Slate800
                    )
                    OutlinedTextField(
                        value = superannuationAge,
                        onValueChange = { superannuationAge = it },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = jawanTextFieldColors(TacticalNavy),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                    )

                    // Official Note Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(Navy50)
                            .border(1.dp, Navy100, RoundedCornerShape(14.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "🇮🇳 Official Rule: Central Govt personnel superannuate on the afternoon of the last calendar day of their birth month at age 60.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Navy800,
                            lineHeight = 16.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {
                        val bY = birthYear.toIntOrNull() ?: profile.birthYear
                        val bM = birthMonth.toIntOrNull() ?: profile.birthMonth
                        val bD = birthDay.toIntOrNull() ?: profile.birthDay
                        val jY = joinYear.toIntOrNull() ?: profile.joinYear
                        val sAge = superannuationAge.toIntOrNull() ?: profile.superannuationAge

                        onSave(
                            profile.copy(
                                name = if (name.isBlank()) profile.name else name.trim(),
                                forceType = selectedForce,
                                birthYear = bY,
                                birthMonth = bM,
                                birthDay = bD,
                                joinYear = jY,
                                superannuationAge = sAge
                            )
                        )
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("save_retirement_date_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = TacticalNavy),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Save & Recalculate Timeline", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun NetWorthModal(
    netWorthData: NetWorthData,
    onSave: (NetWorthData) -> Unit,
    onDismiss: () -> Unit
) {
    var savings by remember { mutableStateOf(netWorthData.bankSavings.toLong().toString()) }
    var gpf by remember { mutableStateOf(netWorthData.gpfBalance.toLong().toString()) }
    var nps by remember { mutableStateOf(netWorthData.npsBalance.toLong().toString()) }
    var mf by remember { mutableStateOf(netWorthData.mutualFunds.toLong().toString()) }
    var ppf by remember { mutableStateOf(netWorthData.ppfBalance.toLong().toString()) }
    var gold by remember { mutableStateOf(netWorthData.goldValue.toLong().toString()) }
    var lic by remember { mutableStateOf(netWorthData.licOrInsurancePremium.toLong().toString()) }
    var propertyVal by remember { mutableStateOf(netWorthData.propertyValue.toLong().toString()) }
    
    var homeLoan by remember { mutableStateOf(netWorthData.homeLoan.toLong().toString()) }
    var personalLoan by remember { mutableStateOf(netWorthData.personalLoan.toLong().toString()) }
    var vehicleLoan by remember { mutableStateOf(netWorthData.vehicleLoan.toLong().toString()) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.92f)
                .clip(RoundedCornerShape(28.dp)),
            color = LightSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Title
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(CyberEmerald.copy(alpha = 0.12f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("💼", fontSize = 16.sp)
                            }
                            Text(
                                text = "Wealth Vault & Liabilities",
                                style = MaterialTheme.typography.titleMedium,
                                color = TacticalObsidian,
                                fontWeight = FontWeight.ExtraBold,
                                maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = "Enter each asset value clearly with quick-steppers",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Slate500)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Category: Government & Superannuation Assets
                    Text(
                        "🛡️ GOVT & RETIREMENT FUNDS",
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldDark,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )

                    JawanNumericInputField(
                        label = "GPF / EPF Accumulation",
                        valueStr = gpf,
                        onValueChange = { gpf = it },
                        accentColor = GoldDark,
                        quickAddOptions = listOf(10000L, 50000L, 100000L, 500000L)
                    )

                    JawanNumericInputField(
                        label = "NPS Tier-1 Pension Corpus",
                        valueStr = nps,
                        onValueChange = { nps = it },
                        accentColor = CyberEmerald,
                        quickAddOptions = listOf(10000L, 50000L, 100000L, 500000L)
                    )

                    // Category: Market & Personal Assets
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "📈 MARKET & LIQUID ASSETS",
                        style = MaterialTheme.typography.labelMedium,
                        color = RoyalIndigo,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )

                    JawanNumericInputField(
                        label = "Mutual Funds & Equities",
                        valueStr = mf,
                        onValueChange = { mf = it },
                        accentColor = RoyalIndigo,
                        quickAddOptions = listOf(10000L, 50000L, 100000L, 200000L)
                    )

                    JawanNumericInputField(
                        label = "Bank Savings, FDs & Emergency Cash",
                        valueStr = savings,
                        onValueChange = { savings = it },
                        accentColor = TacticalNavy,
                        quickAddOptions = listOf(10000L, 25000L, 50000L, 100000L)
                    )

                    JawanNumericInputField(
                        label = "PPF / Post Office Savings",
                        valueStr = ppf,
                        onValueChange = { ppf = it },
                        accentColor = ElectricCyan,
                        quickAddOptions = listOf(10000L, 50000L, 100000L, 150000L)
                    )

                    JawanNumericInputField(
                        label = "Physical Gold & Sovereign Gold Bonds",
                        valueStr = gold,
                        onValueChange = { gold = it },
                        accentColor = GoldMetallic,
                        quickAddOptions = listOf(10000L, 50000L, 100000L, 200000L)
                    )
                    
                    JawanNumericInputField(
                        label = "LIC / Insurance Policy Value",
                        valueStr = lic,
                        onValueChange = { lic = it },
                        accentColor = Color(0xFF8B5CF6),
                        quickAddOptions = listOf(10000L, 50000L, 100000L, 200000L)
                    )
                    
                    JawanNumericInputField(
                        label = "Real Estate / Property Value",
                        valueStr = propertyVal,
                        onValueChange = { propertyVal = it },
                        accentColor = Color(0xFF14B8A6),
                        quickAddOptions = listOf(500000L, 1000000L, 2000000L, 5000000L)
                    )

                    // Category: Liabilities
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "⚠️ LIABILITIES & LOANS (DEDUCTED FROM WEALTH)",
                        style = MaterialTheme.typography.labelMedium,
                        color = SignalRose,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )

                    JawanNumericInputField(
                        label = "Home Loan Balance",
                        valueStr = homeLoan,
                        onValueChange = { homeLoan = it },
                        accentColor = SignalRose,
                        quickAddOptions = listOf(500000L, 1000000L, 2000000L, 5000000L)
                    )

                    JawanNumericInputField(
                        label = "Force Welfare / Personal Loan",
                        valueStr = personalLoan,
                        onValueChange = { personalLoan = it },
                        accentColor = SignalRose,
                        quickAddOptions = listOf(10000L, 50000L, 100000L, 200000L)
                    )

                    JawanNumericInputField(
                        label = "Vehicle / Other Loan Balance",
                        valueStr = vehicleLoan,
                        onValueChange = { vehicleLoan = it },
                        accentColor = SignalRose,
                        quickAddOptions = listOf(10000L, 50000L, 100000L, 200000L)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        onSave(
                            netWorthData.copy(
                                gpfBalance = gpf.toDoubleOrNull() ?: netWorthData.gpfBalance,
                                npsBalance = nps.toDoubleOrNull() ?: netWorthData.npsBalance,
                                mutualFunds = mf.toDoubleOrNull() ?: netWorthData.mutualFunds,
                                bankSavings = savings.toDoubleOrNull() ?: netWorthData.bankSavings,
                                ppfBalance = ppf.toDoubleOrNull() ?: netWorthData.ppfBalance,
                                goldValue = gold.toDoubleOrNull() ?: netWorthData.goldValue,
                                licOrInsurancePremium = lic.toDoubleOrNull() ?: netWorthData.licOrInsurancePremium,
                                propertyValue = propertyVal.toDoubleOrNull() ?: netWorthData.propertyValue,
                                homeLoan = homeLoan.toDoubleOrNull() ?: netWorthData.homeLoan,
                                personalLoan = personalLoan.toDoubleOrNull() ?: netWorthData.personalLoan,
                                vehicleLoan = vehicleLoan.toDoubleOrNull() ?: netWorthData.vehicleLoan
                            )
                        )
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("save_net_worth_btn"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TacticalNavy,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Save & Update Net Worth", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 15.sp)
                }
            }
        }
    }
}

@Composable
fun FinancialFreedomModal(
    profile: UserProfile,
    freedomResult: FinancialFreedomResult,
    onSave: (UserProfile) -> Unit,
    onDismiss: () -> Unit
) {
    var expense by remember { mutableStateOf(profile.currentMonthlyExpense.toLong().toString()) }
    var inflation by remember { mutableStateOf(profile.expectedInflationRate.toString()) }
    var pension by remember { mutableStateOf(profile.expectedMonthlyPension.toLong().toString()) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.90f)
                .clip(RoundedCornerShape(28.dp)),
            color = LightSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(RoyalIndigo.copy(alpha = 0.12f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🎯", fontSize = 16.sp)
                            }
                            Text(
                                text = "Freedom Target Calculator",
                                style = MaterialTheme.typography.titleMedium,
                                color = TacticalObsidian,
                                fontWeight = FontWeight.ExtraBold,
                                maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = "Post-Retirement Inflation & Expenses",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Slate500)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    JawanNumericInputField(
                        label = "Current Monthly Household Expense",
                        valueStr = expense,
                        onValueChange = { expense = it },
                        accentColor = TacticalNavy,
                        quickAddOptions = listOf(5000L, 10000L, 20000L, 50000L)
                    )

                    JawanNumericInputField(
                        label = "Expected Annual Inflation Rate (%)",
                        valueStr = inflation,
                        onValueChange = { inflation = it },
                        unitPrefix = "%",
                        accentColor = Amber500,
                        quickAddOptions = listOf(1L, 2L, 5L, 6L)
                    )

                    JawanNumericInputField(
                        label = "Expected Monthly Pension / Annuity",
                        valueStr = pension,
                        onValueChange = { pension = it },
                        accentColor = CyberEmerald,
                        quickAddOptions = listOf(5000L, 10000L, 20000L, 40000L)
                    )

                    // Freedom Summary Diagnostic Box
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Slate50),
                        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(Slate200))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Retirement Monthly Expense:", style = MaterialTheme.typography.bodySmall, color = Slate600, modifier = Modifier.weight(1f).padding(end = 8.dp), maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                Text(CurrencyFormatter.formatCompact(freedomResult.inflationAdjustedExpense), fontWeight = FontWeight.Bold, color = Slate900, maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Required Target Corpus:", style = MaterialTheme.typography.bodySmall, color = Slate600, modifier = Modifier.weight(1f).padding(end = 8.dp), maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                Text(CurrencyFormatter.formatCompact(freedomResult.requiredCorpus), fontWeight = FontWeight.ExtraBold, color = TacticalNavy, maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Freedom Status:", style = MaterialTheme.typography.bodySmall, color = Slate600, modifier = Modifier.weight(1f).padding(end = 8.dp), maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                Text(
                                    if (freedomResult.gapAmount >= 0) "Surplus (+${CurrencyFormatter.formatCompact(freedomResult.gapAmount)})"
                                    else "Gap (${CurrencyFormatter.formatCompact(freedomResult.gapAmount)})",
                                    fontWeight = FontWeight.Bold,
                                    color = if (freedomResult.gapAmount >= 0) CyberEmerald else SignalRose,
                                    maxLines = 1,
                                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        onSave(
                            profile.copy(
                                currentMonthlyExpense = expense.toDoubleOrNull() ?: profile.currentMonthlyExpense,
                                expectedInflationRate = inflation.toDoubleOrNull() ?: profile.expectedInflationRate,
                                expectedMonthlyPension = pension.toDoubleOrNull() ?: profile.expectedMonthlyPension
                            )
                        )
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("save_freedom_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = TacticalNavy),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Recalculate Freedom Corpus", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
