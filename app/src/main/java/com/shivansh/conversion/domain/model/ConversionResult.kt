package com.shivansh.conversion.domain.model

data class ConversionResult(
    val inputValue: Double,
    val inputUnit: TemperatureUnit,
    val celsius: Double,
    val fahrenheit: Double,
    val kelvin: Double
)
