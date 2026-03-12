package com.example.revestproductbrowser.feature.product_list.presentation

sealed interface ProductListAction {
    data class SearchQueryChanged(val query: String) : ProductListAction
    data class CategorySelected(val category: String?) : ProductListAction
    object LoadMore : ProductListAction
    object Refresh : ProductListAction
    data class ProductClicked(val productId: Int) : ProductListAction
    object Init : ProductListAction
}
