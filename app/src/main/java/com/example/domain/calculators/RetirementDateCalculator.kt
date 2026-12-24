package com.example.domain.calculators

import com.example.model.RetirementDateResult
import java.time.LocalDate
import java.time.Period
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

object RetirementDateCalculator {

    /**
     * Calculates government superannuation date and service duration.
     * Indian Govt Rule:
     * - A government servant retires on the afternoon of the last day of the month in which they attain 60 years.
     * - Exception: If DOB is the 1st of a month, they retire on the last day of the PREVIOUS month.
     */
    fun calculateRetirement(
        birthYear: Int,
        birthMonth: Int,
        birthDay: Int,
        joinYear: Int,
        joinMonth: Int,
        joinDay: Int,
        retirementAge: Int = 60,
        currentDate: LocalDate = LocalDate.now()
    ): RetirementDateResult {
        val dob = LocalDate.of(birthYear, birthMonth.coerceIn(1, 12), birthDay.coerceIn(1, 28))
        val doj = LocalDate.of(joinYear, joinMonth.coerceIn(1, 12), joinDay.coerceIn(1, 28))

        val superannuationYear = dob.year + retirementAge
        val retirementMonth: Int
        val retirementYearActual: Int

        if (dob.dayOfMonth == 1) {
            val prevMonthDate = dob.minusMonths(1)
            retirementMonth = prevMonthDate.monthValue
            retirementYearActual = if (prevMonthDate.monthValue == 12) superannuationYear - 1 else superannuationYear
        } else {
            retirementMonth = dob.monthValue
            retirementYearActual = superannuationYear
        }

        val yearMonth = YearMonth.of(retirementYearActual, retirementMonth)
        val retirementDate = yearMonth.atEndOfMonth()

        // Time remaining
        val periodRemaining = if (currentDate.isBefore(retirementDate)) {
            Period.between(currentDate, retirementDate)
        } else {
            Period.ZERO
        }

        // Service completed
        val periodCompleted = if (currentDate.isAfter(doj)) {
            Period.between(doj, if (currentDate.isBefore(retirementDate)) currentDate else retirementDate)
        } else {
            Period.ZERO
        }

        val totalService = Period.between(doj, retirementDate)

        val totalDays = java.time.temporal.ChronoUnit.DAYS.between(doj, retirementDate).coerceAtLeast(1)
        val passedDays = java.time.temporal.ChronoUnit.DAYS.between(doj, currentDate).coerceAtLeast(0)
        val progress = (passedDays.toFloat() / totalDays.toFloat()).coerceIn(0f, 1f)

        val formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH)

        return RetirementDateResult(
            retirementDateStr = retirementDate.format(formatter),
            yearsRemaining = periodRemaining.years,
            monthsRemaining = periodRemaining.months,
            daysRemaining = periodRemaining.days,
            completedYears = periodCompleted.years,
            completedMonths = periodCompleted.months,
            totalServiceYears = totalService.years,
            progressFraction = progress
        )
    }
}
