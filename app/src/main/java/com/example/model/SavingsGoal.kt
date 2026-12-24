package com.example.model

enum class SavingsCategory(
    val displayName: String,
    val iconKey: String,
    val defaultColorHex: Long
) {
    EMERGENCY("Emergency Buffer", "shield", 0xFF20E58A),       // Electric Mint #20E58A
    VEHICLE("Ride & Vehicle", "ride", 0xFF2563EB),             // Primary Blue #2563EB
    HOME("Home & Land", "home", 0xFFC084FC),                   // Cyber Violet #C084FC
    TECH("Gadgets & Gear", "tech", 0xFF00E5FF),                // Neon Cyan #00E5FF
    TRAVEL("Travel & Adventure", "travel", 0xFFFFB800),        // Neon Amber #FFB800
    INVESTMENT("Wealth Multiplier", "wealth", 0xFF10B981),     // Emerald #10B981
    EDUCATION("Upskilling & Family", "education", 0xFF388BFF), // Cobalt #388BFF
    CELEBRATION("Celebration & Milestone", "celebration", 0xFFFF3366) // Neon Rose #FF3366
}

data class SavingsGoalThemeOption(
    val name: String,
    val colorHex: Long
)

val AvailableSavingsThemeColors = listOf(
    SavingsGoalThemeOption("Electric Green", 0xFF20E58A),
    SavingsGoalThemeOption("Primary Blue", 0xFF2563EB),
    SavingsGoalThemeOption("Neon Cyan", 0xFF00E5FF),
    SavingsGoalThemeOption("Cyber Violet", 0xFFC084FC),
    SavingsGoalThemeOption("Electric Amber", 0xFFFFB800),
    SavingsGoalThemeOption("Neon Rose", 0xFFFF3366)
)

data class SavingsGoal(
    val id: String,
    val title: String,
    val category: SavingsCategory,
    val targetAmount: Double,
    val currentAmount: Double,
    val monthlyContribution: Double = 0.0,
    val targetDateStr: String = "",
    val colorHex: Long = category.defaultColorHex,
    val note: String = ""
) {
    val progressFraction: Float
        get() = if (targetAmount > 0) (currentAmount / targetAmount).toFloat().coerceIn(0f, 1f) else 0f

    val progressPercent: Int
        get() = (progressFraction * 100).toInt()

    val remainingAmount: Double
        get() = (targetAmount - currentAmount).coerceAtLeast(0.0)

    val isCompleted: Boolean
        get() = currentAmount >= targetAmount && targetAmount > 0

    val estimatedMonthsLeft: Int?
        get() = if (monthlyContribution > 0 && remainingAmount > 0) {
            kotlin.math.ceil(remainingAmount / monthlyContribution).toInt()
        } else null
}
