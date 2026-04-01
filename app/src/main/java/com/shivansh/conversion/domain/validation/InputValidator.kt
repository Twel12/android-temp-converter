package com.shivansh.conversion.domain.validation

import com.shivansh.conversion.domain.model.TemperatureUnit

enum class InputValidationError {
    EMPTY_INPUT,
    UNIT_NOT_SELECTED,
    NEGATIVE_KELVIN
}

object InputValidator {
    fun validate(inputText: String, selectedUnit: TemperatureUnit?): InputValidationError? {
        if (inputText.isBlank()) return InputValidationError.EMPTY_INPUT
        if (selectedUnit == null) return InputValidationError.UNIT_NOT_SELECTED

        val inputValue = inputText.toDoubleOrNull() ?: return InputValidationError.EMPTY_INPUT
        if (selectedUnit == TemperatureUnit.KELVIN && inputValue < 0.0) {
            return InputValidationError.NEGATIVE_KELVIN
        }
        return null
    }
}
