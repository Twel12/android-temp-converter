package com.shivansh.conversion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class ResultActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val inputValue = intent.getDoubleExtra(EXTRA_INPUT_VALUE, 0.0)
        val unitName = intent.getStringExtra(EXTRA_UNIT) ?: TemperatureUnit.CELSIUS.name
        val unit = TemperatureUnit.valueOf(unitName)
        val result = TemperatureConverter.convert(inputValue, unit)

        setContent {
            MaterialTheme {
                ResultScreen(result = result)
            }
        }
    }

    companion object {
        const val EXTRA_INPUT_VALUE = "extra_input_value"
        const val EXTRA_UNIT = "extra_unit"
    }
}

@Composable
fun ResultScreen(result: ConversionResult) {
    val convertedLines = listOf(
        "Celsius: ${TemperatureConverter.format(result.celsius)} ${TemperatureUnit.CELSIUS.symbol}" to TemperatureUnit.CELSIUS,
        "Fahrenheit: ${TemperatureConverter.format(result.fahrenheit)} ${TemperatureUnit.FAHRENHEIT.symbol}" to TemperatureUnit.FAHRENHEIT,
        "Kelvin: ${TemperatureConverter.format(result.kelvin)} ${TemperatureUnit.KELVIN.symbol}" to TemperatureUnit.KELVIN
    ).filter { it.second != result.inputUnit }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp)
    ) {
        Text("Input value: ${TemperatureConverter.format(result.inputValue)} ${result.inputUnit.symbol}")
        convertedLines.forEach { (line, _) ->
            Text(line)
        }
    }
}
