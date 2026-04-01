package com.shivansh.conversion.ui.system

import android.app.Activity
import android.graphics.Color
import androidx.core.view.WindowCompat

fun Activity.applyLightStatusBar() {
    window.statusBarColor = Color.WHITE
    WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
}
