package com.carlos.app.domain.model

open class Product(
    val id: Int,
    val name: String,
    val quantity: Double,
    val imagePath: String = "",
    val imageSelect: Int = -1,
)