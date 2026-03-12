package com.example.revestproductbrowser.feature.product_detail.presentation

import com.example.revestproductbrowser.feature.product.domain.model.Product

data class ProductDetailState(
    val product: Product? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
