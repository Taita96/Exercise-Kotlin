package com.carlos.app.presentation.screens.opciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.carlos.app.data.PreferenceStore
import com.carlos.app.presentation.screens.opciones.components.OptionContent
import com.carlos.app.ui.theme.KotlinProyectsTheme

class OptionScreen : ComponentActivity() {

    private val viewModel: OptionViewModel by viewModels() {
        OptionViewModelFactory(PreferenceStore(this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinProyectsTheme {
                OptionContent(
                    order = viewModel.orderAlphabetical,
                    onToggleOrder = { viewModel.toggleOrder(it) }
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinProyectsTheme {
    }
}