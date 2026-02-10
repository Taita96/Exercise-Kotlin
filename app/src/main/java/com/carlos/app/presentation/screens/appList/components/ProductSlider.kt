package com.carlos.app.presentation.screens.appList.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import com.carlos.app.domain.model.Product
import kotlin.math.roundToInt

@Composable
fun ProductSlider(
    product: Product,
    onClick: () -> Unit = {},
    onSwipe: () -> Unit = {}
) {
    // Estado de arrastre para el swipe
    val dragState = remember { AnchoredDraggableState(initialValue = DragAnchors.START) }

    // Detecta cuando el drag se ha completado hacia el END
    LaunchedEffect(dragState.settledValue) {
        if (dragState.settledValue == DragAnchors.END) {
            onSwipe()
        }
    }

    Row(
        modifier = Modifier
            .clickable { onClick() }
            .onSizeChanged { layoutSize ->
                dragState.updateAnchors(
                    DraggableAnchors {
                        DragAnchors.START at 0f
                        DragAnchors.END at layoutSize.width.toFloat()
                    }
                )
            }
            .offset {
                IntOffset(
                    x = dragState.requireOffset().roundToInt(),
                    y = 0
                )
            }
            .anchoredDraggable(
                state = dragState,
                orientation = Orientation.Horizontal
            )
    ) {

        // Imagen del product: prioriza imagePath (URI o URL), si no usa imageSelecto (recurso)
        when {
            product.imagePath.isNotEmpty() -> {
                // Imagen cargada desde galería o URL
                Image(
                    painter = rememberAsyncImagePainter(product.imagePath),
                    contentDescription = product.name,
                    modifier = Modifier.size(64.dp)
                )
            }
            product.imageSelect != -1 -> {
                // Imagen de recurso local
                Image(
                    painter = painterResource(product.imageSelect),
                    contentDescription = product.name,
                    modifier = Modifier.size(64.dp)
                )
            }
            else -> {
                // Si no hay imagen, un placeholder
                Spacer(modifier = Modifier.size(64.dp))
            }
        }

        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(color = Color.White, text = product.name)
            Text(color = Color.White, text = product.quantity.toString())
        }
    }
}

private enum class DragAnchors {
    START,
    END
}