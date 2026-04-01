package com.shivansh.conversion

import com.shivansh.conversion.domain.converter.TemperatureConverter
import com.shivansh.conversion.domain.model.TemperatureUnit
import com.shivansh.conversion.domain.validation.InputValidator
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun celsiusConversionsAreCorrect() {
        val result = TemperatureConverter.convert(100.0, TemperatureUnit.CELSIUS)

        assertEquals(100.0, result.celsius, 0.0)
        assertEquals(212.0, result.fahrenheit, 0.0)
        assertEquals(373.15, result.kelvin, 0.0)
    }

    @Test
    fun fahrenheitConversionsAreCorrect() {
        val result = TemperatureConverter.convert(32.0, TemperatureUnit.FAHRENHEIT)

        assertEquals(0.0, result.celsius, 0.0)
        assertEquals(32.0, result.fahrenheit, 0.0)
        assertEquals(273.15, result.kelvin, 0.0)
    }

    @Test
    fun kelvinConversionsAreCorrect() {
        val result = TemperatureConverter.convert(273.15, TemperatureUnit.KELVIN)

        assertEquals(0.0, result.celsius, 0.0)
        assertEquals(32.0, result.fahrenheit, 0.0)
        assertEquals(273.15, result.kelvin, 0.0)
    }

    @Test
    fun validationRejectsNegativeKelvin() {
        val error = InputValidator.validate("-1", TemperatureUnit.KELVIN)

        assertEquals("Temperature in Kelvin cannot be negative!", error)
    }

    @Test
    fun validationRejectsMissingInput() {
        val error = InputValidator.validate("", TemperatureUnit.CELSIUS)

        assertEquals("Input field cannot be empty!", error)
    }
}