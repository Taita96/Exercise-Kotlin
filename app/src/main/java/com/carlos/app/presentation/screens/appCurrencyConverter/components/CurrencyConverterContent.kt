package com.carlos.app.presentation.screens.appCurrencyConverter.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CurrencyConverterContent(
    paddingValues: PaddingValues,
    onBack: () -> Unit
) {
    var amount by remember { mutableStateOf("") }
    var fromCurrency by remember { mutableStateOf("EUR") }
    var toCurrency by remember { mutableStateOf("USD") }
    var result by remember { mutableStateOf("") }

    // Tasas base respecto a EUR
    val rates = mapOf(
        "EUR" to 1.0,
        "USD" to 1.09,
        "GBP" to 0.86,
        "JPY" to 168.0
    )

    val currencies = rates.keys.toList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Conversor de Divisas", fontSize = 24.sp)

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Cantidad") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        CurrencyDropdown(
            label = "De",
            selected = fromCurrency,
            options = currencies,
            onSelect = { fromCurrency = it }
        )

        CurrencyDropdown(
            label = "A",
            selected = toCurrency,
            options = currencies,
            onSelect = { toCurrency = it }
        )

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val value = amount.toDoubleOrNull()
                if (value != null) {
                    val eurValue = value / rates[fromCurrency]!!
                    val converted = eurValue * rates[toCurrency]!!
                    result = "%.2f $toCurrency".format(converted)
                }
            }
        ) {
            Text("Convertir")
        }

        if (result.isNotEmpty()) {
            Text("Resultado: $result", fontSize = 20.sp, color = Color.Blue)
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onBack
        ) {
            Text("Volver")
        }
    }
}
