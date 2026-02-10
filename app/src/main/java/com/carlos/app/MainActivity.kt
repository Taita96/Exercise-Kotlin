package com.carlos.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carlos.app.presentation.screens.appCaculator.CalculatorScreen
import com.carlos.app.presentation.screens.appCurrencyConverter.CurrencyConverterScreen
import com.carlos.app.presentation.screens.appList.ListScreen
import com.carlos.app.presentation.screens.opciones.OptionScreen
import com.carlos.app.ui.theme.KotlinProyectsTheme

class MainActivity : ComponentActivity() {

    private val startForResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            KotlinProyectsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainMenu(innerPadding,startForResult,context)
                }
            }
        }
    }
}

@Composable
fun MainMenu(
    padding: PaddingValues,
    startForResult: ActivityResultLauncher<Intent>?,
    context: Context
) {
    Column(
        modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Bienvenido",
                style = MaterialTheme.typography.headlineLarge
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Elige una opción para comenzar",
                style = MaterialTheme.typography.bodyMedium
            )
        }


        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        val intent = Intent(context, ListScreen::class.java)
                        startForResult?.launch(intent)
                    }
                ) {
                    Text("Lista de la compra")
                }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        val intent = Intent(context, CalculatorScreen::class.java)
                        startForResult?.launch(intent)
                    }
                ) {
                    Text("Calculadora")
                }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        val intent = Intent(context, CurrencyConverterScreen::class.java)
                        startForResult?.launch(intent)
                    }
                ) {
                    Text("Conversor divisas")
                }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        val intent = Intent(context, OptionScreen::class.java)
                        startForResult?.launch(intent)
                    }
                ) {
                    Text("Opciones")
                }
            }
        }

        Text(
            text = "2026 Kotlin Proyects",
            style = MaterialTheme.typography.bodySmall
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinProyectsTheme {
        MainMenu(
            padding = PaddingValues(),
            startForResult = null,
            context = LocalContext.current
        )
    }
}