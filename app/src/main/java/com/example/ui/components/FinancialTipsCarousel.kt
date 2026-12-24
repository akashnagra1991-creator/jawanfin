package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

data class FinancialTip(val icon: String, val tag: String, val title: String, val description: String)

val ArmedForcesTips = listOf(
    FinancialTip(
        icon = "📈", 
        tag = "CORPUS MULTIPLIER",
        title = "Maximize DSOPF / GPF", 
        description = "Your provident fund offers sovereign-backed compounding & tax-free interest. Maximize voluntary subscriptions during peak earning years."
    ),
    FinancialTip(
        icon = "⚖️", 
        tag = "PENSION TACTICS",
        title = "Smart Commutation Math", 
        description = "Commuting your pension yields an upfront lump sum. Reinvesting this lump sum into index/hybrid SIPs can easily outpace the 15-year deduction."
    ),
    FinancialTip(
        icon = "⏳", 
        tag = "POWER OF SIP",
        title = "Early SIP Alpha", 
        description = "A monthly SIP of ₹10,000 started at age 25 grows to ₹3.8+ Cr by age 54 (at 12%), whereas starting at age 45 yields only ₹35 Lakhs."
    ),
    FinancialTip(
        icon = "🛡️", 
        tag = "TAX EXEMPTIONS",
        title = "Military Pay Exemptions", 
        description = "Ensure accurate tax exemption claims on High Altitude, Field Area, Counter-Insurgency, and Gallantry Allowances under Section 10(14)."
    ),
    FinancialTip(
        icon = "🛒", 
        tag = "BUDGET DISCIPLINE",
        title = "CSD Canteen Arbitrage", 
        description = "Direct the 15-25% monthly savings from CSD liquor and grocery subsidies directly into an automated liquid mutual fund."
    )
)

@Composable
fun FinancialTipsCarousel(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(ArmedForcesTips) { tip ->
                TipCard(tip)
            }
        }
    }
}

@Composable
private fun TipCard(tip: FinancialTip) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = LightSurface,
        border = CardDefaults.outlinedCardBorder().copy(
            brush = Brush.linearGradient(
                listOf(LightBorder, GoldMetallic.copy(alpha = 0.25f))
            )
        ),
        modifier = Modifier
            .width(280.dp)
            .height(148.dp)
            .shadow(3.dp, shape = RoundedCornerShape(20.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(LightSurface, Slate50)
                    )
                )
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(TacticalNavy.copy(alpha = 0.08f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(tip.icon, fontSize = 16.sp)
                    }
                    Text(
                        text = tip.tag,
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldDark,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.8.sp,
                        fontSize = 9.sp
                    )
                }
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(CyberEmerald)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = tip.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = TacticalObsidian,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = tip.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate600,
                    fontSize = 11.5.sp,
                    lineHeight = 16.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
