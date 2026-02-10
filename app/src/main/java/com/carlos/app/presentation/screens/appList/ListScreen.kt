package com.carlos.app.presentation.screens.appList

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.carlos.app.data.PreferenceStore
import com.carlos.app.domain.db.DataManager
import com.carlos.app.domain.model.Product
import com.carlos.app.presentation.screens.appList.components.ListContent
import com.carlos.app.ui.theme.KotlinProyectsTheme

class ListScreen : ComponentActivity() {


    private val viewModel: ListViewModel by viewModels {
        ListViewModelFactory(DataManager(this), PreferenceStore(this))
    }

    private val startForResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                if (data != null) {
                    val product = Product(
                        id = 0,
                        name = data.getStringExtra(NAME) ?: "",
                        quantity = data.getDoubleExtra(QUANTITY, 0.0),
                        imagePath = data.getStringExtra(IMAGE) ?: "",
                        imageSelect = data.getIntExtra(IMAGESELECT, -1)
                    )
                    viewModel.addProduct(product)
                }
            }

        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinProyectsTheme {
                val state = viewModel.state
                var context = LocalContext.current
                    ListContent(
                        listProducts = state.products,
                        startForResult = startForResult,
                        order = state.orderAlphabetical,
                        onToggleOrder = { viewModel.toggleOrder(it) },
                        onDeleteProduct = { viewModel.deleteProduct(it) },
                        context = context
                    )

            }
        }

    }

    companion object {
        const val NAME = "NOMBRE"
        const val QUANTITY = "CANTIDAD"
        const val IMAGE = "IMAGE"
        const val IMAGESELECT = "IMAGESELECTOR"
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinProyectsTheme {

    }
}