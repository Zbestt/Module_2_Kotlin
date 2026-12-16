package com.example.firstapplication

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.firstapplication.ui.theme.FirstApplicationTheme
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private val addText = "+250 мл"
    private val finishText = "Завершить день"

    private fun streakText(days: Int): String {
        return "Дней подряд с нормой 1500 мл: $days"
    }

    @Before
    fun setup() {
        composeTestRule.setContent {
            FirstApplicationTheme {
                WaterTracker()
            }
        }
    }

    private fun addWater(times: Int) {
        repeat(times) {
            composeTestRule.onNodeWithText(addText).performClick()
        }
    }

    @Test
    fun addButton_exists_and_enabled() {
        composeTestRule.onNodeWithText(addText).assertIsDisplayed().assertIsEnabled()
    }

    @Test
    fun finishButton_exists_and_enabled() {
        composeTestRule.onNodeWithText(finishText).assertIsDisplayed().assertIsEnabled()
    }

    @Test
    fun streakText_initially_zero() {
        composeTestRule.onNodeWithText(streakText(0)).assertIsDisplayed()
    }

    @Test
    fun addButton_click_adds250() {
        composeTestRule.onNodeWithText(addText).performClick()
        composeTestRule.onNodeWithText("250 мл").assertIsDisplayed()
    }

    @Test
    fun streakText_increases_whenGoalReached() {
        addWater(6) // 6 * 250 = 1500 мл
        composeTestRule.onNodeWithText("1500 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText(finishText).performClick()
        composeTestRule.onNodeWithText(streakText(1)).assertIsDisplayed()
    }

    @Test
    fun streakText_notIncreased_whenBelowGoal() {
        addWater(5) // 1250 мл < 1500
        composeTestRule.onNodeWithText(finishText).performClick()
        composeTestRule.onNodeWithText(streakText(0)).assertIsDisplayed()
    }
}