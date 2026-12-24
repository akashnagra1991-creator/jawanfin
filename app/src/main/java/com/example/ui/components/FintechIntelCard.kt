package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

/**
 * Modern FinTech Financial Intel & Guides Hub
 * Curated knowledge base for Armed Forces & Paramilitary personnel:
 * - Defense Salary Package (DSP / PMSP) benefits & free accidental insurance
 * - Tax Optimization (Section 80C, 80CCD 1B, Field Allowance Exemption)
 * - Pension Commutation 15-Year Restoration rule
 * - ECHS / CGHS Healthcare provisions
 * - CSD Canteen AFD Car & Two-Wheeler Quota
 */
@Composable
fun FintechIntelView(
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf("ALL") }

    val categories = listOf("ALL", "BENEFITS", "TAX", "PENSION", "HEALTH")

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("fintech_intel_hero_card"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = LightSurface),
            border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(FinTechBlueContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = FinTechBlue,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "FINANCIAL INTEL & PROTOCOLS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Slate500,
                            letterSpacing = 1.sp,
                            fontSize = 11.sp
                        )
                        Text(
                            text = "Forces Wealth & Policy Guides",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Slate900
                        )
                    }
                }

                Text(
                    text = "Official guidelines, defense banking privileges, tax optimization tips, and retirement entitlements tailored for Indian Uniformed Services.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate600,
                    fontSize = 12.sp
                )
            }
        }

        // Category Filter Chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { cat ->
                val isSelected = selectedCategory == cat
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { selectedCategory = cat },
                    color = if (isSelected) FinTechBlue else Slate100,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = cat,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color.White else Slate700,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        fontSize = 10.5.sp
                    )
                }
            }
        }

        // Intel Guide Cards
        if (selectedCategory in listOf("ALL", "BENEFITS")) {
            IntelCardItem(
                icon = "🎖️",
                title = "Defense Salary Package (DSP / PMSP)",
                tag = "BANKING",
                tagColor = FinTechBlue,
                description = "SBI/PNB Defense Salary accounts provide up to ₹1.0 Crore complimentary personal accidental insurance (Air/Rail/Road), zero balance maintenance, unlimited free ATM transactions, and concessional loan rates."
            )
        }

        if (selectedCategory in listOf("ALL", "TAX")) {
            IntelCardItem(
                icon = "🛡️",
                title = "Section 80CCD(1B) NPS ₹50,000 Extra Deduction",
                tag = "TAX EXEMPTION",
                tagColor = FinTechGreen,
                description = "Contributing ₹50,000 annually to NPS Tier-I qualifies for an exclusive tax deduction beyond the standard ₹1.5 Lakh 80C limit, saving up to ₹15,600/year under the Old Tax Regime."
            )
        }

        if (selectedCategory in listOf("ALL", "PENSION")) {
            IntelCardItem(
                icon = "⏳",
                title = "15-Year Pension Commutation Restoration",
                tag = "7th CPC",
                tagColor = FinTechAmber,
                description = "Commuted pension portion (up to 50% for armed forces, 40% for civil) is automatically restored to full 100% pension after exactly 15 years from the date of commutation disbursement."
            )
        }

        if (selectedCategory in listOf("ALL", "HEALTH")) {
            IntelCardItem(
                icon = "🏥",
                title = "ECHS / CGHS Cashless Healthcare",
                tag = "MEDICAL",
                tagColor = FinTechBlue,
                description = "Lifetime comprehensive cashless medical treatment for veterans and eligible dependents across empaneled multispecialty super-specialty hospitals with zero out-of-pocket expenses."
            )
        }

        if (selectedCategory in listOf("ALL", "BENEFITS")) {
            IntelCardItem(
                icon = "🚗",
                title = "CSD Canteen AFD-I Car Purchase Quota",
                tag = "CSD CANTEEN",
                tagColor = FinTechGreen,
                description = "Officers can purchase four-wheelers once every 8 years up to 2500cc (₹20 Lakhs limit). JCOs/OR can purchase cars after 5 years of service with significant GST concession."
            )
        }
    }
}

@Composable
private fun IntelCardItem(
    icon: String,
    title: String,
    tag: String,
    tagColor: Color,
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(brush = SolidColor(LightBorder))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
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
                    Text(text = icon, fontSize = 16.sp)
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate900,
                        maxLines = 2,
                        lineHeight = 18.sp
                    )
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = tagColor.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = tag,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = tagColor,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        fontSize = 8.5.sp,
                        softWrap = false
                    )
                }
            }

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Slate600,
                lineHeight = 18.sp,
                fontSize = 12.sp
            )
        }
    }
}
