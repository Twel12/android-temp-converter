package com.shivansh.conversion.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.shivansh.conversion.R
import com.shivansh.conversion.domain.model.TemperatureUnit
import com.shivansh.conversion.domain.validation.InputValidationError
import com.shivansh.conversion.domain.validation.InputValidator
import com.shivansh.conversion.ui.result.ResultActivity
import com.shivansh.conversion.ui.system.applyStatusBarIconStyle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        applyStatusBarIconStyle()
        setContent {
            MaterialTheme {
                TemperatureInputScreen { inputValue, selectedUnit ->
                    val intent = Intent(this, ResultActivity::class.java).apply {
                        putExtra(ResultActivity.EXTRA_INPUT_VALUE, inputValue)
                        putExtra(ResultActivity.EXTRA_UNIT, selectedUnit.name)
                    }
                    startActivity(intent)
                }
            }
        }
    }
}

@Composable
fun TemperatureInputScreen(onValidConvert: (Double, TemperatureUnit) -> Unit) {
    val context = LocalContext.current
    var input by rememberSaveable { mutableStateOf("") }
    var selectedUnit by rememberSaveable { mutableStateOf<TemperatureUnit?>(null) }
    val emptyInputMessage = stringResource(R.string.error_input_empty)
    val unitNotSelectedMessage = stringResource(R.string.error_unit_not_selected)
    val negativeKelvinMessage = stringResource(R.string.error_negative_kelvin)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.screen_title_converter),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            TextField(
                value = input,
                onValueChange = { input = it },
                placeholder = { Text(stringResource(R.string.input_hint_temperature)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                modifier = Modifier.width(300.dp)
            )

            Column(modifier = Modifier.padding(top = 20.dp)) {
                TemperatureUnit.entries.forEach { unit ->
                    UnitRadio(
                label = unit.optionLabel(),
                        selected = selectedUnit == unit,
                        onClick = { selectedUnit = unit }
                    )
                }
            }

            Button(
                onClick = {
                    val validationError = InputValidator.validate(input, selectedUnit)
                    if (validationError != null) {
                        Toast.makeText(
                            context,
                            validationError.message(
                                emptyInputMessage = emptyInputMessage,
                                unitNotSelectedMessage = unitNotSelectedMessage,
                                negativeKelvinMessage = negativeKelvinMessage
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                        return@Button
                    }

                    onValidConvert(input.toDouble(), selectedUnit!!)
                },
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                modifier = Modifier.padding(top = 20.dp)
            ) {
                Text(stringResource(R.string.button_convert))
            }
        }
    }
}

private fun InputValidationError.message(
    emptyInputMessage: String,
    unitNotSelectedMessage: String,
    negativeKelvinMessage: String
): String {
    return when (this) {
        InputValidationError.EMPTY_INPUT -> emptyInputMessage
        InputValidationError.UNIT_NOT_SELECTED -> unitNotSelectedMessage
        InputValidationError.NEGATIVE_KELVIN -> negativeKelvinMessage
    }
}

@Composable
private fun UnitRadio(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected = selected, onClick = onClick)
        Text(label, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun TemperatureUnit.optionLabel(): String {
    val resId = when (this) {
        TemperatureUnit.CELSIUS -> R.string.option_celsius
        TemperatureUnit.FAHRENHEIT -> R.string.option_fahrenheit
        TemperatureUnit.KELVIN -> R.string.option_kelvin
    }
    return stringResource(resId)
}
