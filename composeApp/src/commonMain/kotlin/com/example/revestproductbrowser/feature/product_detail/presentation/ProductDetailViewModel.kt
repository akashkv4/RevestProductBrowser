package com.example.revestproductbrowser.feature.product_detail.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.revestproductbrowser.core.util.Resource
import com.example.revestproductbrowser.feature.product.domain.usecase.GetProductByIdUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ProductDetailViewModel(
    private val productId: Int,
    private val getProductByIdUseCase: GetProductByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProductDetailState())
    val state = _state.onStart {
        loadData()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = ProductDetailState()
    )

    private val _event = MutableSharedFlow<ProductDetailEvent>()
    val event = _event.asSharedFlow()

    private fun loadData() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            val resource = getProductByIdUseCase(productId)
            when (resource) {
                is Resource.Success -> {
                    _state.update { it.copy(product = resource.data, isLoading = false) }
                }
                is Resource.Error -> {
                    val msg = "Unable to fetch the latest data"
                    _state.update { it.copy(isLoading = false, error = msg) }
                    _event.emit(ProductDetailEvent.ShowError(msg))
                }
                Resource.Loading -> { }
            }
        }
    }

    fun onAction(action: ProductDetailAction) {
        when(action) {
            ProductDetailAction.GoBack -> {
                viewModelScope.launch {
                    _event.emit(ProductDetailEvent.NavigateBack)
                }
            }
            ProductDetailAction.Retry -> loadData()
        }
    }
}
