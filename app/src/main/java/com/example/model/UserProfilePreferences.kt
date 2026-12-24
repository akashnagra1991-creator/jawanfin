package com.example.model

import android.content.Context

object UserProfilePreferences {
    private const val PREFS_NAME = "jawan_finance_prefs"

    private const val KEY_NAME = "profile_name"
    private const val KEY_EMAIL = "profile_email"
    private const val KEY_SERVICE_NUMBER = "profile_service_number"
    private const val KEY_RANK_TITLE = "profile_rank_title"
    private const val KEY_FORCE_TYPE = "profile_force_type"
    private const val KEY_BIRTH_YEAR = "profile_birth_year"
    private const val KEY_BIRTH_MONTH = "profile_birth_month"
    private const val KEY_BIRTH_DAY = "profile_birth_day"
    private const val KEY_JOIN_YEAR = "profile_join_year"
    private const val KEY_JOIN_MONTH = "profile_join_month"
    private const val KEY_JOIN_DAY = "profile_join_day"
    private const val KEY_SUPERANNUATION_AGE = "profile_superannuation_age"
    private const val KEY_MONTHLY_SIP = "profile_monthly_sip"
    private const val KEY_STEP_UP_PERCENT = "profile_step_up_percent"
    private const val KEY_MONTHLY_EXPENSE = "profile_monthly_expense"
    private const val KEY_INFLATION_RATE = "profile_inflation_rate"
    private const val KEY_MONTHLY_PENSION = "profile_monthly_pension"

    fun loadUserProfile(context: Context): UserProfile {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val defaultProfile = UserProfile()

        val savedName = prefs.getString(KEY_NAME, null) ?: defaultProfile.name
        val savedEmail = prefs.getString(KEY_EMAIL, null) ?: defaultProfile.email
        val savedServiceNo = prefs.getString(KEY_SERVICE_NUMBER, null) ?: defaultProfile.serviceNumber
        val savedRankTitle = prefs.getString(KEY_RANK_TITLE, null) ?: defaultProfile.rankTitle
        val savedForceName = prefs.getString(KEY_FORCE_TYPE, null)

        val forceType = if (savedForceName != null) {
            try {
                ForceType.valueOf(savedForceName)
            } catch (e: Exception) {
                defaultProfile.forceType
            }
        } else {
            defaultProfile.forceType
        }

        return UserProfile(
            name = savedName,
            email = savedEmail,
            serviceNumber = savedServiceNo,
            rankTitle = savedRankTitle,
            forceType = forceType,
            birthYear = prefs.getInt(KEY_BIRTH_YEAR, defaultProfile.birthYear),
            birthMonth = prefs.getInt(KEY_BIRTH_MONTH, defaultProfile.birthMonth),
            birthDay = prefs.getInt(KEY_BIRTH_DAY, defaultProfile.birthDay),
            joinYear = prefs.getInt(KEY_JOIN_YEAR, defaultProfile.joinYear),
            joinMonth = prefs.getInt(KEY_JOIN_MONTH, defaultProfile.joinMonth),
            joinDay = prefs.getInt(KEY_JOIN_DAY, defaultProfile.joinDay),
            superannuationAge = prefs.getInt(KEY_SUPERANNUATION_AGE, defaultProfile.superannuationAge),
            currentMonthlySip = prefs.getFloat(KEY_MONTHLY_SIP, defaultProfile.currentMonthlySip.toFloat()).toDouble(),
            annualStepUpPercent = prefs.getFloat(KEY_STEP_UP_PERCENT, defaultProfile.annualStepUpPercent.toFloat()).toDouble(),
            currentMonthlyExpense = prefs.getFloat(KEY_MONTHLY_EXPENSE, defaultProfile.currentMonthlyExpense.toFloat()).toDouble(),
            expectedInflationRate = prefs.getFloat(KEY_INFLATION_RATE, defaultProfile.expectedInflationRate.toFloat()).toDouble(),
            expectedMonthlyPension = prefs.getFloat(KEY_MONTHLY_PENSION, defaultProfile.expectedMonthlyPension.toFloat()).toDouble()
        )
    }

    fun saveUserProfile(context: Context, profile: UserProfile) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().apply {
            putString(KEY_NAME, profile.name)
            putString(KEY_EMAIL, profile.email)
            putString(KEY_SERVICE_NUMBER, profile.serviceNumber)
            putString(KEY_RANK_TITLE, profile.rankTitle)
            putString(KEY_FORCE_TYPE, profile.forceType.name)
            putInt(KEY_BIRTH_YEAR, profile.birthYear)
            putInt(KEY_BIRTH_MONTH, profile.birthMonth)
            putInt(KEY_BIRTH_DAY, profile.birthDay)
            putInt(KEY_JOIN_YEAR, profile.joinYear)
            putInt(KEY_JOIN_MONTH, profile.joinMonth)
            putInt(KEY_JOIN_DAY, profile.joinDay)
            putInt(KEY_SUPERANNUATION_AGE, profile.superannuationAge)
            putFloat(KEY_MONTHLY_SIP, profile.currentMonthlySip.toFloat())
            putFloat(KEY_STEP_UP_PERCENT, profile.annualStepUpPercent.toFloat())
            putFloat(KEY_MONTHLY_EXPENSE, profile.currentMonthlyExpense.toFloat())
            putFloat(KEY_INFLATION_RATE, profile.expectedInflationRate.toFloat())
            putFloat(KEY_MONTHLY_PENSION, profile.expectedMonthlyPension.toFloat())
            apply()
        }
    }
}
