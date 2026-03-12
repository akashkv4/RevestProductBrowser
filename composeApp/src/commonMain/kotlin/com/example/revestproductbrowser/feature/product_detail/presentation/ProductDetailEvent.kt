package com.example.revestproductbrowser.feature.product_detail.presentation

sealed interface ProductDetailEvent {
    object NavigateBack : ProductDetailEvent
    data class ShowError(val message: String) : ProductDetailEvent
}
