package com.carlos.app.presentation.screens.appList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.carlos.app.data.PreferenceStore
import com.carlos.app.domain.db.DataManager

class ListViewModelFactory(
    private val db: DataManager,
    private val preferenceStore: PreferenceStore
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ListViewModel(db, preferenceStore) as T
    }
}