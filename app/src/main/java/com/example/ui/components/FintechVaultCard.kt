package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.calculators.CurrencyFormatter
import com.example.model.NetWorthData
import com.example.ui.theme.*

/**
 * Modern FinTech Wealth Vault & Portfolio Manager
 * Structured, clean asset and liability breakdown:
 * - Liquid Assets & Emergency Fund
 * - Government Retirement Schemes (GPF, NPS, PPF)
 * - Market Investments & Gold
 * - Outstanding Loans & Liabilities
 */
@Composable
fun FintechVaultView(
    netWorthData: NetWorthData,
    onEditVaultClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalAssets = netWorthData.totalAssets
    val totalLiabilities = netWorthData.totalLiabilities
    val netWorth = netWorthData.netWorth

    val liquidTotal = netWorthData.bankSavings + netWorthData.cashOnHand
    val govtTotal = netWorthData.gpfBalance + netWorthData.npsBalance + netWorthData.ppfBalance
    val growthTotal = netWorthData.mutualFunds + netWorthData.goldValue

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Balance Sheet Overview Summary Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("fintech_vault_summary_card"),
            shape = RoundedCornerShape(20.dp),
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
                    Text(
                        text = "BALANCE SHEET OVERVIEW",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate500,
                        letterSpacing = 1.sp,
                        fontSize = 11.sp
                    )

                    Button(
                        onClick = onEditVaultClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FinTechBlue,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(34.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Edit Values",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = CurrencyFormatter.format(netWorth),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Black,
                        color = Slate900,
                        fontSize = 28.sp,
                        softWrap = false,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Net Worth = Total Assets minus Total Liabilities",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate500,
                        fontSize = 11.5.sp
                    )
                }

                // Visually Distinct Asset & Liability Totals
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Total Assets Pill (Green tint)
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        color = FinTechGreenContainer,
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = SolidColor(FinTechGreen.copy(alpha = 0.25f))
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                                    contentDescription = null,
                                    tint = FinTechGreen,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "Total Assets",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = FinTechGreen,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.5.sp,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                            Text(
                                text = CurrencyFormatter.formatCompact(totalAssets),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = Slate900,
                                softWrap = false,
                                maxLines = 1
                            )
                        }
                    }

                    // Total Liabilities Pill (Rose tint)
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        color = if (totalLiabilities > 0) FinTechRoseContainer else Slate100,
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = SolidColor(if (totalLiabilities > 0) FinTechRose.copy(alpha = 0.25f) else LightBorderSubtle)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CreditCard,
                                    contentDescription = null,
                                    tint = if (totalLiabilities > 0) FinTechRose else Slate500,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "Total Liabilities",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (totalLiabilities > 0) FinTechRose else Slate600,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.5.sp,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                            Text(
                                text = CurrencyFormatter.formatCompact(totalLiabilities),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = if (totalLiabilities > 0) FinTechRose else Slate900,
                                softWrap = false,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }

        // Section 1: Liquid Assets & Emergency Fund
        VaultCategoryCard(
            categoryTitle = "Liquid Funds & Emergency Reserve",
            icon = "🏦",
            totalAmount = CurrencyFormatter.formatCompact(liquidTotal),
            accentColor = FinTechBlue,
            items = listOf(
                VaultItem("Bank Savings Accounts", netWorthData.bankSavings),
                VaultItem("Cash in Hand / Emergency Fund", netWorthData.cashOnHand)
            )
        )

        // Section 2: Government Retirement Schemes
        VaultCategoryCard(
            categoryTitle = "Government Schemes (GPF / NPS / PPF)",
            icon = "📜",
            totalAmount = CurrencyFormatter.formatCompact(govtTotal),
            accentColor = FinTechAmber,
            items = listOf(
                VaultItem("General Provident Fund (GPF)", netWorthData.gpfBalance),
                VaultItem("National Pension System (NPS Tier-I)", netWorthData.npsBalance),
                VaultItem("Public Provident Fund (PPF)", netWorthData.ppfBalance)
            )
        )

        // Section 3: Market Growth & Gold
        VaultCategoryCard(
            categoryTitle = "Market Investments & Gold",
            icon = "📈",
            totalAmount = CurrencyFormatter.formatCompact(growthTotal),
            accentColor = FinTechGreen,
            items = listOf(
                VaultItem("Mutual Funds & Equities", netWorthData.mutualFunds),
                VaultItem("Gold (SGB & Physical)", netWorthData.goldValue)
            )
        )

        // Section 4: Liabilities & Outstanding Loans
        if (totalLiabilities > 0) {
            VaultCategoryCard(
                categoryTitle = "Outstanding Loans & Liabilities",
                icon = "💳",
                totalAmount = CurrencyFormatter.formatCompact(totalLiabilities),
                accentColor = FinTechRose,
                isLiability = true,
                items = listOf(
                    VaultItem("Personal Loan Balance", netWorthData.personalLoan),
                    VaultItem("Vehicle Loan Balance", netWorthData.vehicleLoan)
                )
            )
        }
    }
}

data class VaultItem(
    val name: String,
    val amount: Double
)

@Composable
private fun VaultCategoryCard(
    categoryTitle: String,
    icon: String,
    totalAmount: String,
    accentColor: Color,
    items: List<VaultItem>,
    isLiability: Boolean = false,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LightSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = SolidColor(if (isLiability) FinTechRose.copy(alpha = 0.3f) else LightBorder)
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header: Category Title (wraps naturally) and Right-Aligned Total Amount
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
                        text = categoryTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Slate900,
                        maxLines = 2,
                        lineHeight = 18.sp
                    )
                }
                Text(
                    text = totalAmount,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    softWrap = false,
                    maxLines = 1
                )
            }

            HorizontalDivider(color = LightBorderSubtle, thickness = 1.dp)

            // Individual Breakdown Items
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items.forEach { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Slate600,
                            modifier = Modifier.weight(1f).padding(end = 12.dp),
                            lineHeight = 18.sp
                        )
                        Text(
                            text = CurrencyFormatter.format(item.amount),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isLiability) FinTechRose else Slate900,
                            softWrap = false,
                            maxLines = 1,
                            textAlign = TextAlign.End
                        )
                    }
                }
            }
        }
    }
}
