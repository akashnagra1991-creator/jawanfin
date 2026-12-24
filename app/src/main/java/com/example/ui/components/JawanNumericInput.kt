package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.calculators.CurrencyFormatter
import com.example.ui.theme.*

/**
 * High-contrast, beautifully styled numeric input field with quick-adjust stepper chips,
 * currency indicator, and Indian Lakh/Crore preview badge.
 */
@Composable
fun JawanNumericInputField(
    label: String,
    valueStr: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    unitPrefix: String = "₹",
    helperText: String? = null,
    accentColor: Color = TacticalNavy,
    quickAddOptions: List<Long> = listOf(5000L, 10000L, 50000L, 100000L)
) {
    val numericValue = valueStr.toDoubleOrNull() ?: 0.0
    val compactPreview = remember(numericValue) {
        if (numericValue > 0) CurrencyFormatter.formatCompact(numericValue) else ""
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Slate800,
                fontSize = 13.sp,
                modifier = Modifier.weight(1f).padding(end = 8.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (compactPreview.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = accentColor.copy(alpha = if (isDark()) 0.22f else 0.10f),
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = SolidColor(accentColor.copy(alpha = 0.4f))
                    )
                ) {
                    Text(
                        text = compactPreview,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace,
                        color = if (isDark()) Color.White else accentColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        }

        OutlinedTextField(
            value = valueStr,
            onValueChange = onValueChange,
            leadingIcon = {
                Text(
                    text = unitPrefix,
                    fontWeight = FontWeight.Black,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 18.sp,
                    color = accentColor,
                    modifier = Modifier.padding(start = 12.dp, end = 4.dp)
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = jawanTextFieldColors(accentColor),
            singleLine = true,
            textStyle = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                fontSize = 16.sp
            )
        )

        // Quick Stepper Chips for swift inputs
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            quickAddOptions.forEach { addAmount ->
                val labelFormatted = when {
                    addAmount >= 100000L -> "+${addAmount / 100000L}L"
                    addAmount >= 1000L -> "+${addAmount / 1000L}k"
                    else -> "+$addAmount"
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Slate100)
                        .border(1.dp, Slate300, RoundedCornerShape(8.dp))
                        .clickable {
                            val currentVal = valueStr.toDoubleOrNull() ?: 0.0
                            val newVal = (currentVal + addAmount).toLong()
                            onValueChange(newVal.toString())
                        }
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = labelFormatted,
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate800,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp
                    )
                }
            }
            // Clear or Reset
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Rose50)
                    .border(1.dp, Rose100, RoundedCornerShape(8.dp))
                    .clickable { onValueChange("0") }
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Clear",
                    style = MaterialTheme.typography.labelSmall,
                    color = SignalRose,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp
                )
            }
        }

        if (helperText != null) {
            Text(
                text = helperText,
                style = MaterialTheme.typography.labelSmall,
                color = Slate500,
                fontSize = 11.sp
            )
        }
    }
}
