package com.shivansh.conversion.ui.system

import android.app.Activity
import androidx.core.view.WindowCompat

fun Activity.applyStatusBarIconStyle() {
    val nightModeFlags = resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK
    val isDarkMode = nightModeFlags == android.content.res.Configuration.UI_MODE_NIGHT_YES
    WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = !isDarkMode
}
