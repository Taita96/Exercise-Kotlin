package com.carlos.app.presentation.screens.appList.components

import android.content.Context
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.carlos.app.domain.model.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListContent(
    listProducts: List<Product>,
    startForResult: ActivityResultLauncher<Intent>,
    order: Boolean,
    onToggleOrder: (Boolean) -> Unit,
    onDeleteProduct: (Product) -> Unit,
    context: Context
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                val intent = Intent(context, AddItemActivity::class.java)
                startForResult.launch(intent)
            }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        },
        topBar = {
            TopAppBar(
                title = { Text("Lista de Compra") }
            )
        }
    ) { innerPadding ->
        VerProducts(
            products = listProducts,
            modifier = Modifier.padding(innerPadding),
            onProductSwipe = { onDeleteProduct(it) }
        )
    }
}

@Composable
fun VerProducts(
    products: List<Product>,
    modifier: Modifier = Modifier,
    onProductClick: (Product) -> Unit = {},
    onProductSwipe: (Product) -> Unit = {}
) {
    val columnState = rememberLazyListState()

    LazyColumn(state = columnState, modifier = modifier) {
        items(products.size, key = { index -> products[index].id }) { index ->
            ProductSlider(
                product = products[index],
                onClick = { onProductClick(products[index]) },
                onSwipe = { onProductSwipe(products[index]) }
            )
        }
    }
}

