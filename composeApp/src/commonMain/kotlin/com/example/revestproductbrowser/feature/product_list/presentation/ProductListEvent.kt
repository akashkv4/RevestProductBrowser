package com.example.revestproductbrowser.feature.product_list.presentation

sealed interface ProductListEvent {
    data class GoToProductDetail(val productId: Int) : ProductListEvent
    data class ShowError(val message: String) : ProductListEvent
}
