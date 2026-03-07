package com.carlos.app.presentation.screens.appList.components

import android.content.Context
import android.graphics.drawable.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import com.carlos.app.presentation.components.openGoogleMaps

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(
    onOptionsClick: () -> Unit,
    onLocationClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    TopAppBar(
        title = {
            Text("Kotlin Projects")
        },
        actions = {

            IconButton(onClick = { expanded = true }) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Menú"
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {

                DropdownMenuItem(
                    text = { Text("Opciones") },
                    onClick = {
                        expanded = false
                        onOptionsClick()
                    }
                )

                DropdownMenuItem(
                    text = { Text("¿Dónde estás?") },
                    onClick = {
                        expanded = false
                        onLocationClick()
                    }
                )
            }
        }
    )
}
