package com.shivansh.conversion.domain.validation

import com.shivansh.conversion.domain.model.TemperatureUnit
import org.junit.Assert.assertEquals
import org.junit.Test

class InputValidatorTest {
    @Test
    fun rejectsEmptyInput() {
        val error = InputValidator.validate("", TemperatureUnit.CELSIUS)
        assertEquals(InputValidationError.EMPTY_INPUT, error)
    }

    @Test
    fun rejectsNoUnitSelected() {
        val error = InputValidator.validate("100", null)
        assertEquals(InputValidationError.UNIT_NOT_SELECTED, error)
    }

    @Test
    fun rejectsNegativeKelvin() {
        val error = InputValidator.validate("-1", TemperatureUnit.KELVIN)
        assertEquals(InputValidationError.NEGATIVE_KELVIN, error)
    }

    @Test
    fun acceptsValidInput() {
        val error = InputValidator.validate("100", TemperatureUnit.CELSIUS)
        assertEquals(null, error)
    }
}
