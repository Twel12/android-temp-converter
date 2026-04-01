package com.shivansh.conversion.domain.converter

import com.shivansh.conversion.domain.model.ConversionResult
import com.shivansh.conversion.domain.model.TemperatureUnit
import kotlin.math.round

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
