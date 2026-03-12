package com.example.revestproductbrowser.feature.product.domain.model

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val discountPercentage: Double,
    val rating: Double,
    val stock: Int,
    val brand: String? = null,
    val thumbnail: String,
    val images: List<String>,
    val reviewCount: Int
)
