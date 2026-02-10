package com.carlos.app.presentation.screens.appCaculator

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.carlos.app.presentation.screens.appCaculator.components.CalculatorContent
import com.carlos.app.ui.theme.KotlinProyectsTheme

class CalculatorScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinProyectsTheme {
                var context = LocalContext.current
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculatorContent(paddingValues = innerPadding,onBack = {(context as Activity).finish()})
                }

            }
        }
    }
}
