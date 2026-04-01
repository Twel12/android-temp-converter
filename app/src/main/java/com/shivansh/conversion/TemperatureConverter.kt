package com.shivansh.conversion

import kotlin.math.round

enum class TemperatureUnit(val label: String, val symbol: String) {
    CELSIUS("Celsius (\u00B0C)", "\u00B0C"),
    FAHRENHEIT("Fahrenheit (\u00B0F)", "\u00B0F"),
    KELVIN("Kelvin (K)", "K");
}

data class ConversionResult(
    val inputValue: Double,
    val inputUnit: TemperatureUnit,
    val celsius: Double,
    val fahrenheit: Double,
    val kelvin: Double
)

object InputValidator {
    private const val INPUT_EMPTY_ERROR = "Input field cannot be empty!"
    private const val UNIT_NOT_SELECTED_ERROR = "You must select a temperature unit!"
    private const val NEGATIVE_KELVIN_ERROR = "Temperature in Kelvin cannot be negative!"

    fun validate(inputText: String, selectedUnit: TemperatureUnit?): String? {
        if (inputText.isBlank()) return INPUT_EMPTY_ERROR
        if (selectedUnit == null) return UNIT_NOT_SELECTED_ERROR

        val inputValue = inputText.toDoubleOrNull() ?: return INPUT_EMPTY_ERROR
        if (selectedUnit == TemperatureUnit.KELVIN && inputValue < 0.0) {
            return NEGATIVE_KELVIN_ERROR
        }
        return null
    }
}

object TemperatureConverter {
    fun convert(inputValue: Double, inputUnit: TemperatureUnit): ConversionResult {
        val celsius = when (inputUnit) {
            TemperatureUnit.CELSIUS -> inputValue
            TemperatureUnit.FAHRENHEIT -> (inputValue - 32.0) * 5.0 / 9.0
            TemperatureUnit.KELVIN -> inputValue - 273.15
        }

        val fahrenheit = (celsius * 9.0 / 5.0) + 32.0
        val kelvin = celsius + 273.15

        return ConversionResult(
            inputValue = inputValue,
            inputUnit = inputUnit,
            celsius = roundTo2(celsius),
            fahrenheit = roundTo2(fahrenheit),
            kelvin = roundTo2(kelvin)
        )
    }

    fun format(value: Double): String = String.format("%.2f", value)

    private fun roundTo2(value: Double): Double = round(value * 100.0) / 100.0
}
