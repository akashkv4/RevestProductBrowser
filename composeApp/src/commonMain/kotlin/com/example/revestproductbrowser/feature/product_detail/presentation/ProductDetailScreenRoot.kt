package com.example.revestproductbrowser.feature.product_detail.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun ProductDetailScreenRoot(
    productId: Int,
    onNavigateBack: () -> Unit
) {
    val viewModel = koinViewModel<ProductDetailViewModel>(
        parameters = { parametersOf(productId) }
    )
    
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    
    LaunchedEffect(viewModel) {
        viewModel.event.collect { event ->
            when (event) {
                ProductDetailEvent.NavigateBack -> onNavigateBack()
                is ProductDetailEvent.ShowError -> {
                    snackbarHostState.showSnackbar(event.message)
                }
            }
        }
    }
    
    ProductDetailScreen(
        state = state,
        snackbarHostState = snackbarHostState,
        onAction = viewModel::onAction
    )
}
