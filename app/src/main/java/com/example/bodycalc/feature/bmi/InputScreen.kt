package com.example.bodycalc.feature.bmi

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.bodycalc.core.LocalBackStack
import com.example.bodycalc.core.Route

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputScreen() {
    val backStack = LocalBackStack.current
    var weightInput by remember { mutableStateOf("") }
    var heightInput by remember { mutableStateOf("") }
    var weightError by remember { mutableStateOf(false) }
    var heightError by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("BMI Calculator") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = weightInput,
                onValueChange = {
                    weightInput = it
                    weightError = false
                },
                label = { Text("Weight (kg)") },
                modifier = Modifier.fillMaxWidth(),
                isError = weightError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )
            if (weightError) {
                Text(
                    text = "Please enter a valid weight > 0",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            OutlinedTextField(
                value = heightInput,
                onValueChange = {
                    heightInput = it
                    heightError = false
                },
                label = { Text("Height (cm)") },
                modifier = Modifier.fillMaxWidth(),
                isError = heightError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )
            if (heightError) {
                Text(
                    text = "Please enter a valid height > 0",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                onClick = {
                    val weight = weightInput.toDoubleOrNull()
                    val height = heightInput.toDoubleOrNull()

                    val isWeightValid = weight != null && weight > 0
                    val isHeightValid = height != null && height > 0

                    if (isWeightValid && isHeightValid) {
                        val heightInMeters = height!! / 100.0
                        val bmi = weight!! / (heightInMeters * heightInMeters)
                        val category = when {
                            bmi < 18.5 -> "Underweight"
                            bmi < 25.0 -> "Normal"
                            bmi < 30.0 -> "Overweight"
                            else -> "Obesity"
                        }

                        val minIdealWeight = 18.5 * (heightInMeters * heightInMeters)
                        val maxIdealWeight = 25.0 * (heightInMeters * heightInMeters)

                        backStack.add(
                            Route.Result(
                                bmiScore = bmi,
                                category = category,
                                minIdealWeight = minIdealWeight,
                                maxIdealWeight = maxIdealWeight
                            )
                        )
                    } else {
                        weightError = !isWeightValid
                        heightError = !isHeightValid
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate BMI")
            }
        }
    }
}
