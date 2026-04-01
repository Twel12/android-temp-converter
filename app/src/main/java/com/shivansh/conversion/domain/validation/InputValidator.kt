package com.shivansh.conversion.domain.validation

import com.shivansh.conversion.domain.model.TemperatureUnit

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
