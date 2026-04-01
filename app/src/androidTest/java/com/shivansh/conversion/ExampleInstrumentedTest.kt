package com.shivansh.conversion

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Test
import org.junit.Rule

class ExampleInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun firstScreenShowsRequiredViews() {
        composeRule.onNodeWithText("Enter temperature").assertIsDisplayed()
        composeRule.onNodeWithText("Celsius (\u00B0C)").assertIsDisplayed()
        composeRule.onNodeWithText("Fahrenheit (\u00B0F)").assertIsDisplayed()
        composeRule.onNodeWithText("Kelvin (K)").assertIsDisplayed()
        composeRule.onNodeWithText("CONVERT").assertIsDisplayed()
    }
}