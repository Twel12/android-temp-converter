package com.shivansh.conversion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shivansh.conversion.domain.converter.TemperatureConverter
import com.shivansh.conversion.domain.model.ConversionResult
import com.shivansh.conversion.domain.model.TemperatureUnit
import com.shivansh.conversion.ui.system.applyLightStatusBar

class ResultActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        applyLightStatusBar()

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
    data class DisplayLine(val label: String, val value: String, val unit: TemperatureUnit)
    val convertedLines = listOf(
        DisplayLine("Celsius", "${TemperatureConverter.format(result.celsius)} ${TemperatureUnit.CELSIUS.symbol}", TemperatureUnit.CELSIUS),
        DisplayLine("Fahrenheit", "${TemperatureConverter.format(result.fahrenheit)} ${TemperatureUnit.FAHRENHEIT.symbol}", TemperatureUnit.FAHRENHEIT),
        DisplayLine("Kelvin", "${TemperatureConverter.format(result.kelvin)} ${TemperatureUnit.KELVIN.symbol}", TemperatureUnit.KELVIN)
    ).filter { it.unit != result.inputUnit }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Conversion Result",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )
        HorizontalDivider()
        ResultRow(
            label = "Input value",
            value = "${TemperatureConverter.format(result.inputValue)} ${result.inputUnit.symbol}"
        )
        convertedLines.forEach { line ->
            ResultRow(label = line.label, value = line.value)
        }
    }
}

@Composable
private fun ResultRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "$label:", style = MaterialTheme.typography.bodyLarge)
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}
