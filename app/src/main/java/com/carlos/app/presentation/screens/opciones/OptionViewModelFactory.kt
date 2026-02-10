package com.carlos.app.presentation.screens.opciones

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.carlos.app.data.PreferenceStore

class OptionViewModelFactory(
    private val preferenceStore: PreferenceStore
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return OptionViewModel(preferenceStore) as T
    }
}
