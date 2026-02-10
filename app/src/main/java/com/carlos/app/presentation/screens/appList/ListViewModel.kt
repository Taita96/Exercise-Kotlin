package com.carlos.app.presentation.screens.appList

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carlos.app.data.PreferenceStore
import com.carlos.app.domain.db.DataManager
import com.carlos.app.domain.model.Product
import kotlinx.coroutines.launch

class ListViewModel(
    private val db: DataManager,
    private val preferenceStore: PreferenceStore
) : ViewModel() {

    var state by mutableStateOf(ListState())
        private set

    init {
        observeOrder()
        loadProducts()
    }

    private fun observeOrder() {
        viewModelScope.launch {
            preferenceStore.orderFlow.collect { order ->
                state = state.copy(orderAlphabetical = order)
                loadProducts(order)
            }
        }
    }

    private fun loadProducts(order: Boolean = state.orderAlphabetical) {
        val products = db.getAll()
        state = state.copy(
            products = if (order) products.sortedBy { it.name } else products
        )
    }

    fun toggleOrder(newOrder: Boolean) {
        viewModelScope.launch {
            preferenceStore.saveOrder(newOrder)
        }
    }

    fun addProduct(product: Product) {
        db.insert(product)
        loadProducts()
    }

    fun deleteProduct(product: Product) {
        db.delete(product.id)
        loadProducts()
    }
}