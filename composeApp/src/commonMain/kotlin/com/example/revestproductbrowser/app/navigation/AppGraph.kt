package com.example.revestproductbrowser.app.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.revestproductbrowser.feature.product_list.presentation.ProductListScreenRoot
import com.example.revestproductbrowser.feature.product_detail.presentation.ProductDetailScreenRoot

fun NavGraphBuilder.registerAppGraph(
    nav: NavHostController
) {
    composable<Route.ProductList> {
        ProductListScreenRoot(
            onNavigateToProductDetail = { productId ->
                nav.navigate(Route.ProductDetail(productId))
            }
        )
    }
    
    composable<Route.ProductDetail> { backStackEntry ->
        val route = backStackEntry.toRoute<Route.ProductDetail>()
        ProductDetailScreenRoot(
            productId = route.productId,
            onNavigateBack = { nav.popBackStack() }
        )
    }
}
