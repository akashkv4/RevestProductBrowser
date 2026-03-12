package com.example.revestproductbrowser.feature.product_detail.presentation

sealed interface ProductDetailAction {
    object Retry : ProductDetailAction
    object GoBack : ProductDetailAction
}
