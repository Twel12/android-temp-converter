package com.shivansh.conversion.ui.main

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.platform.app.InstrumentationRegistry
import com.shivansh.conversion.R
import org.junit.Rule
import org.junit.Test

class MainScreenTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun firstScreenShowsRequiredViews() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        composeRule.onNodeWithText(context.getString(R.string.input_hint_temperature)).assertIsDisplayed()
        composeRule.onNodeWithText(context.getString(R.string.option_celsius)).assertIsDisplayed()
        composeRule.onNodeWithText(context.getString(R.string.option_fahrenheit)).assertIsDisplayed()
        composeRule.onNodeWithText(context.getString(R.string.option_kelvin)).assertIsDisplayed()
        composeRule.onNodeWithText(context.getString(R.string.button_convert)).assertIsDisplayed()
    }
}
