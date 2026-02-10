package com.carlos.app.presentation.screens.opciones

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carlos.app.data.PreferenceStore
import kotlinx.coroutines.launch

class OptionViewModel(
    private val preferenceStore: PreferenceStore
) : ViewModel() {

    var orderAlphabetical by mutableStateOf(false)
        private set

    init {
        viewModelScope.launch {
            preferenceStore.orderFlow.collect {
                orderAlphabetical = it
            }
        }
    }

    fun toggleOrder(value: Boolean) {
        viewModelScope.launch {
            preferenceStore.saveOrder(value)
        }
    }
}
