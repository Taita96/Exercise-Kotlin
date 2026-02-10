package com.carlos.app.presentation.screens.appList.components

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import com.carlos.app.R
import com.carlos.app.presentation.screens.appList.ListScreen
import com.carlos.app.ui.theme.KotlinProyectsTheme
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

class AddItemActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinProyectsTheme {
                AddItemScreen { nombre, cantidad, imagePath, imgDraw ->
                    val resultIntent = android.content.Intent().apply {
                        putExtra(ListScreen.NAME, nombre)
                        putExtra(ListScreen.QUANTITY, cantidad)
                        putExtra(ListScreen.IMAGE, imagePath ?: "")
                        putExtra(ListScreen.IMAGESELECT, imgDraw ?: -1)
                    }
                    setResult(Activity.RESULT_OK, resultIntent)
                    finish()
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemScreen(
    onSave: (String, Double, String?, Int?) -> Unit
) {
    val context = LocalContext.current

    var nombre by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var imagePath by remember { mutableStateOf<String?>(null) }
    var imgDraw by remember { mutableIntStateOf(R.drawable.default_image) }

    // Lanzador galería
    val pickImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            imageUri = uri
            imagePath = saveImageToInternalStorage(context, uri)
        }
    }

    // aqui va el launcher de SelectResourceActivity
    val selectResourceLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            imgDraw = result.data?.getIntExtra("selectedDrawable", -1) ?: -1
            imagePath = null
            imageUri = null
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Agregar Producto") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Botón galería
            Button(
                onClick = { pickImageLauncher.launch("image/*") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Elegir desde Galería") }

            // Botón abrir Activity de recursos
            Button(
                onClick = { selectResourceLauncher.launch(Intent(context, SelectResourceActivity::class.java)) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Elegir imagen predeterminada") }

            // Imagen seleccionada
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                val painter = when {
                    imagePath != null -> rememberAsyncImagePainter(imagePath)
                    imgDraw != -1 -> painterResource(imgDraw)
                    else -> null
                }

                if (painter != null) {
                    Image(
                        painter = painter,
                        contentDescription = "Imagen seleccionada",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            // Campos de texto
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                label = { Text("Cantidad") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            // Botón guardar
            Button(
                onClick = {
                    val cantDouble = cantidad.toDoubleOrNull() ?: 0.0
                    if (nombre.isNotBlank() && cantDouble > 0) {
                        onSave(nombre, cantDouble, imagePath, imgDraw)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Guardar") }
        }
    }
}

// Guardar imagen de galería en almacenamiento interno
fun saveImageToInternalStorage(context: Context, uri: Uri): String? {
    return try {
        val inputStream: InputStream? = context.contentResolver.openInputStream(uri)
        val imagesDir = File(context.filesDir, "imagenes_producto")
        if (!imagesDir.exists()) imagesDir.mkdir()
        val file = File(imagesDir, "img_${System.currentTimeMillis()}.jpg")
        val outputStream = FileOutputStream(file)
        inputStream?.copyTo(outputStream)
        inputStream?.close()
        outputStream.close()
        file.absolutePath
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}
