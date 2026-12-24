package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.domain.calculators.ArmedForcesRankCatalog
import com.example.domain.calculators.CorpusCalculator
import com.example.domain.calculators.PensionCalculator
import com.example.domain.calculators.RetirementDateCalculator
import com.example.model.ForceType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.time.LocalDate

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read app name string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Jawan Finance Sathi", appName)
  }

  @Test
  fun `verify Indian govt superannuation end-of-month rule`() {
    // Born 15 March 1983 -> Retires on 31 March 2043 at age 60
    val result = RetirementDateCalculator.calculateRetirement(
      birthYear = 1983,
      birthMonth = 3,
      birthDay = 15,
      joinYear = 2007,
      joinMonth = 8,
      joinDay = 1,
      retirementAge = 60,
      currentDate = LocalDate.of(2026, 8, 15)
    )
    assertEquals("31 March 2043", result.retirementDateStr)
    assertEquals(16, result.yearsRemaining)
    assertEquals(7, result.monthsRemaining)
  }

  @Test
  fun `verify specialized armed forces 7th CPC pension calculation`() {
    val havildarRank = ArmedForcesRankCatalog.getRankById("havildar")
    val result = PensionCalculator.calculatePension(
      rank = havildarRank,
      basicPay = 54000.0,
      militaryServicePay = 5200.0,
      qualifyingServiceYears = 24,
      dearnessReliefPercent = 50.0,
      commutationPercent = 50.0,
      retirementAge = 54,
      leaveEncashmentDays = 300
    )

    // Total emoluments = 54000 + 5200 = 59200
    // Basic pension = 59200 * 0.5 = 29600
    assertEquals(29600.0, result.basicPensionFull, 0.01)
    // 50% commutation = 14800
    assertEquals(14800.0, result.commutedPensionPerMonth, 0.01)
    // 50% DR on full 29600 = 14800
    assertEquals(14800.0, result.dearnessReliefPerMonth, 0.01)
    // Net Monthly in hand = (29600 - 14800) + 14800 = 29600
    assertEquals(29600.0, result.netMonthlyPensionInHand, 0.01)
    // Commutation lump sum = 14800 * 12 * 8.407 = 1493083.2
    assertTrue(result.commutationLumpSum > 1400000.0)
    // Total retirement bounty should include commutation, gratuity and leave encashment
    assertTrue(result.totalRetirementLumpSum > 3000000.0)
  }

  @Test
  fun `verify SIP future value calculation`() {
    val scenario = CorpusCalculator.calculateSipGrowth(
      initialCorpus = 100000.0,
      initialMonthlySip = 10000.0,
      stepUpPercent = 10.0,
      years = 10,
      annualReturnRate = 12.0
    )
    assertTrue(scenario.totalFutureValue > scenario.totalInvested)
  }

  @Test
  fun `verify UserProfilePreferences can edit and save user profile`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val initialProfile = com.example.model.UserProfilePreferences.loadUserProfile(context)
    assertEquals("Capt. Akash Sharma", initialProfile.name)

    // User edits their profile
    val updatedProfile = initialProfile.copy(
      name = "Akash Nagra",
      email = "akashnagra1991@gmail.com",
      serviceNumber = "IC-99214A"
    )
    com.example.model.UserProfilePreferences.saveUserProfile(context, updatedProfile)

    val reloadedProfile = com.example.model.UserProfilePreferences.loadUserProfile(context)
    assertEquals("Akash Nagra", reloadedProfile.name)
    assertEquals("akashnagra1991@gmail.com", reloadedProfile.email)
    assertEquals("IC-99214A", reloadedProfile.serviceNumber)
  }

  @Test
  fun `verify SavingsGoal progress and pace calculations`() {
    val goal = com.example.model.SavingsGoal(
      id = "test-1",
      title = "Himalayan Ride",
      category = com.example.model.SavingsCategory.VEHICLE,
      targetAmount = 200000.0,
      currentAmount = 140000.0,
      monthlyContribution = 10000.0
    )

    assertEquals(0.7f, goal.progressFraction, 0.001f)
    assertEquals(70, goal.progressPercent)
    assertEquals(60000.0, goal.remainingAmount, 0.001)
    assertEquals(6, goal.estimatedMonthsLeft)
    org.junit.Assert.assertFalse(goal.isCompleted)

    val completedGoal = goal.copy(currentAmount = 200000.0)
    assertEquals(1.0f, completedGoal.progressFraction, 0.001f)
    assertEquals(100, completedGoal.progressPercent)
    assertEquals(0.0, completedGoal.remainingAmount, 0.001)
    org.junit.Assert.assertTrue(completedGoal.isCompleted)
  }

  @Test
  fun `verify SavingsGoalsPreferences CRUD and contributions`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val defaultGoals = com.example.model.SavingsGoalsPreferences.loadGoals(context)
    assertTrue(defaultGoals.isNotEmpty())

    // Add a new goal
    val customGoal = com.example.model.SavingsGoal(
      id = "custom-goal-123",
      title = "Family Vacation",
      category = com.example.model.SavingsCategory.TRAVEL,
      targetAmount = 100000.0,
      currentAmount = 25000.0,
      monthlyContribution = 15000.0
    )
    val afterAdd = com.example.model.SavingsGoalsPreferences.upsertGoal(context, customGoal)
    assertTrue(afterAdd.any { it.id == "custom-goal-123" })

    // Contribute ₹10,000 to the goal
    val afterContrib = com.example.model.SavingsGoalsPreferences.addContribution(context, "custom-goal-123", 10000.0)
    val updatedGoal = afterContrib.first { it.id == "custom-goal-123" }
    assertEquals(35000.0, updatedGoal.currentAmount, 0.001)

    // Delete the goal
    val afterDelete = com.example.model.SavingsGoalsPreferences.deleteGoal(context, "custom-goal-123")
    org.junit.Assert.assertFalse(afterDelete.any { it.id == "custom-goal-123" })
  }

  @Test
  fun `verify confetti particle creation and celebration threshold`() {
    // Verify confetti particle generation produces valid, vibrant particles
    val particles = com.example.ui.components.createParticles(50, 200f, 100f, 300f)
    assertEquals(50, particles.size)
    particles.forEach { p ->
      assertTrue(p.alpha in 0f..1f)
      assertTrue(p.width > 0f)
      assertTrue(p.height > 0f)
      assertTrue(com.example.ui.components.ConfettiColors.contains(p.color))
    }

    // Verify 100% celebration boundary
    val almostGoal = com.example.model.SavingsGoal(
      id = "bike-fund",
      title = "Bullet 350",
      category = com.example.model.SavingsCategory.VEHICLE,
      targetAmount = 200000.0,
      currentAmount = 195000.0
    )
    org.junit.Assert.assertFalse(almostGoal.isCompleted)

    val completedGoal = almostGoal.copy(currentAmount = almostGoal.currentAmount + 5000.0)
    org.junit.Assert.assertTrue(completedGoal.isCompleted)
    assertEquals(100, completedGoal.progressPercent)
  }
}
