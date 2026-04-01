package com.shivansh.conversion.domain.converter

import com.shivansh.conversion.domain.model.TemperatureUnit
import org.junit.Assert.assertEquals
import org.junit.Test

class TemperatureConverterTest {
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
}
