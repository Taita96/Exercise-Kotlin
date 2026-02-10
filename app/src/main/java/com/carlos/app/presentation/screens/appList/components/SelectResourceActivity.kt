package com.carlos.app.presentation.screens.appList.components

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.carlos.app.R
import com.carlos.app.ui.theme.KotlinProyectsTheme

class SelectResourceActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinProyectsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    ResourceSelectionScreen { selectedDrawable ->
                        val resultIntent = Intent().apply {
                            putExtra("selectedDrawable", selectedDrawable)
                        }
                        setResult(Activity.RESULT_OK, resultIntent)
                        finish()
                    }
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResourceSelectionScreen(onSelect: (Int) -> Unit) {
    val drawableList = listOf(
        R.drawable.default_image,
        R.drawable.pan,
        R.drawable.arroz,
        R.drawable.maiz,
        R.drawable.bolsa,
        R.drawable.mantequilla,
        R.drawable.leche,
        R.drawable.beber
    )

    val chunkedList = drawableList.chunked(2) // Divide la lista en pares

    Scaffold(
        topBar = { TopAppBar(title = { Text("Selecciona un Imagen") }) }
    ){innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(30.dp),
        ) {
            items(chunkedList) { rowItems ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(60.dp)
                ) {

                    for (item in rowItems) {
                        Image(
                            painter = painterResource(id = item),
                            contentDescription = null,
                            modifier = Modifier
                                .size(128.dp)
                                .aspectRatio(1f) // Mantiene las imágenes cuadradas
                                .clickable { onSelect(item) },
                            contentScale = ContentScale.Crop
                        )
                    }

                    // Si la fila tiene un solo item, pongo un Spacer para balancear
//                if (rowItems.size == 1) {
//                    Spacer(modifier = Modifier.weight(1f))
//                }
                }
            }
        }
    }



}
