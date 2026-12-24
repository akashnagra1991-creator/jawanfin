package com.example.model

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

object SavingsGoalsPreferences {
    private const val PREFS_NAME = "jawan_savings_goals_prefs"
    private const val KEY_GOALS_JSON = "saved_goals_list"

    fun getDefaultGoals(): List<SavingsGoal> = listOf(
        SavingsGoal(
            id = "goal-emergency",
            title = "6-Month Emergency Buffer",
            category = SavingsCategory.EMERGENCY,
            targetAmount = 300000.0,
            currentAmount = 210000.0,
            monthlyContribution = 15000.0,
            targetDateStr = "Oct 2026",
            colorHex = 0xFF20E58A,
            note = "Instant liquidity reserve for field postings and family emergencies"
        ),
        SavingsGoal(
            id = "goal-vehicle",
            title = "Royal Enfield Himalayan",
            category = SavingsCategory.VEHICLE,
            targetAmount = 280000.0,
            currentAmount = 196000.0,
            monthlyContribution = 12000.0,
            targetDateStr = "Jan 2027",
            colorHex = 0xFF2563EB,
            note = "High-altitude touring motorcycle for Ladakh & mountain trails"
        ),
        SavingsGoal(
            id = "goal-home",
            title = "Hometown Plot Down-Payment",
            category = SavingsCategory.HOME,
            targetAmount = 1500000.0,
            currentAmount = 675000.0,
            monthlyContribution = 35000.0,
            targetDateStr = "Mar 2028",
            colorHex = 0xFFC084FC,
            note = "Initial capital for residential plot allocation near cantonment"
        ),
        SavingsGoal(
            id = "goal-tech",
            title = "Pro MacBook & Tactical Tech",
            category = SavingsCategory.TECH,
            targetAmount = 140000.0,
            currentAmount = 112000.0,
            monthlyContribution = 10000.0,
            targetDateStr = "Dec 2026",
            colorHex = 0xFF00E5FF,
            note = "Creative workstation for investment analysis & certifications"
        )
    )

    fun loadGoals(context: Context): List<SavingsGoal> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonStr = prefs.getString(KEY_GOALS_JSON, null) ?: return getDefaultGoals()
        return try {
            val jsonArray = JSONArray(jsonStr)
            val list = mutableListOf<SavingsGoal>()
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val catName = obj.optString("category", SavingsCategory.EMERGENCY.name)
                val category = try {
                    SavingsCategory.valueOf(catName)
                } catch (e: Exception) {
                    SavingsCategory.EMERGENCY
                }
                list.add(
                    SavingsGoal(
                        id = obj.optString("id", UUID.randomUUID().toString()),
                        title = obj.optString("title", "Goal"),
                        category = category,
                        targetAmount = obj.optDouble("targetAmount", 100000.0),
                        currentAmount = obj.optDouble("currentAmount", 0.0),
                        monthlyContribution = obj.optDouble("monthlyContribution", 0.0),
                        targetDateStr = obj.optString("targetDateStr", ""),
                        colorHex = obj.optLong("colorHex", category.defaultColorHex),
                        note = obj.optString("note", "")
                    )
                )
            }
            if (list.isEmpty()) getDefaultGoals() else list
        } catch (e: Exception) {
            getDefaultGoals()
        }
    }

    fun saveGoals(context: Context, goals: List<SavingsGoal>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonArray = JSONArray()
        for (g in goals) {
            val obj = JSONObject().apply {
                put("id", g.id)
                put("title", g.title)
                put("category", g.category.name)
                put("targetAmount", g.targetAmount)
                put("currentAmount", g.currentAmount)
                put("monthlyContribution", g.monthlyContribution)
                put("targetDateStr", g.targetDateStr)
                put("colorHex", g.colorHex)
                put("note", g.note)
            }
            jsonArray.put(obj)
        }
        prefs.edit().putString(KEY_GOALS_JSON, jsonArray.toString()).apply()
    }

    fun addContribution(context: Context, goalId: String, amount: Double): List<SavingsGoal> {
        val currentGoals = loadGoals(context).map { goal ->
            if (goal.id == goalId) {
                goal.copy(currentAmount = (goal.currentAmount + amount).coerceAtLeast(0.0))
            } else {
                goal
            }
        }
        saveGoals(context, currentGoals)
        return currentGoals
    }

    fun upsertGoal(context: Context, newGoal: SavingsGoal): List<SavingsGoal> {
        val current = loadGoals(context).toMutableList()
        val index = current.indexOfFirst { it.id == newGoal.id }
        if (index >= 0) {
            current[index] = newGoal
        } else {
            current.add(0, newGoal)
        }
        saveGoals(context, current)
        return current
    }

    fun deleteGoal(context: Context, goalId: String): List<SavingsGoal> {
        val updated = loadGoals(context).filterNot { it.id == goalId }
        saveGoals(context, updated)
        return updated
    }
}
