package com.example.revestproductbrowser.feature.product_list.presentation

import com.example.revestproductbrowser.feature.product.domain.model.Category
import com.example.revestproductbrowser.feature.product.domain.model.Product

data class ProductListState(
    val products: List<Product> = emptyList(),
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val searchQuery: String = "",
    val selectedCategory: String? = null,
    val hasReachedEnd: Boolean = false,
    val skip: Int = 0,
    val error: String? = null,
    val isCategoryError: Boolean = false
)
