package com.shivansh.conversion

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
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

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = input,
            onValueChange = { input = it },
            placeholder = { Text("Enter temperature") },
            modifier = Modifier.width(300.dp)
        )

        Column(modifier = Modifier.padding(top = 16.dp)) {
            TemperatureUnit.entries.forEach { unit ->
                UnitRadio(
                    unit = unit,
                    selected = selectedUnit == unit,
                    onClick = { selectedUnit = unit }
                )
            }
        }

        Button(
            onClick = {
                val validationError = InputValidator.validate(input, selectedUnit)
                if (validationError != null) {
                    Toast.makeText(context, validationError, Toast.LENGTH_SHORT).show()
                    return@Button
                }

                onValidConvert(input.toDouble(), selectedUnit!!)
            },
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("CONVERT")
        }
    }
}

@Composable
private fun UnitRadio(
    unit: TemperatureUnit,
    selected: Boolean,
    onClick: () -> Unit
) {
    androidx.compose.foundation.layout.Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Text(unit.label)
    }
}
