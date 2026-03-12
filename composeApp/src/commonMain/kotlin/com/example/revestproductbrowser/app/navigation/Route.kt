package com.example.revestproductbrowser.app.navigation

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object ProductList : Route

    @Serializable
    data class ProductDetail(val productId: Int) : Route
}
