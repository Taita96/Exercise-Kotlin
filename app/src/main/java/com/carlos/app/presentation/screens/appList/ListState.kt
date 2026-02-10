package com.carlos.app.presentation.screens.appList

import com.carlos.app.domain.model.Product

data class ListState(
    val products: List<Product> = emptyList(),
    val orderAlphabetical: Boolean = false
)

