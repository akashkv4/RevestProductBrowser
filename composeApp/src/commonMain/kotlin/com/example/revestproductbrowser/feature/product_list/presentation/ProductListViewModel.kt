package com.example.revestproductbrowser.feature.product_list.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.revestproductbrowser.core.util.Resource
import com.example.revestproductbrowser.feature.product.domain.usecase.FilterProductsByCategoryUseCase
import com.example.revestproductbrowser.feature.product.domain.usecase.GetCategoriesUseCase
import com.example.revestproductbrowser.feature.product.domain.usecase.GetProductsUseCase
import com.example.revestproductbrowser.feature.product.domain.usecase.RefreshProductsUseCase
import com.example.revestproductbrowser.feature.product.domain.usecase.SearchProductsUseCase
import com.example.revestproductbrowser.feature.product.domain.usecase.GetLocalProductsCountUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ProductListViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val searchProductsUseCase: SearchProductsUseCase,
    private val filterProductsByCategoryUseCase: FilterProductsByCategoryUseCase,
    private val refreshProductsUseCase: RefreshProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getLocalProductsCountUseCase: GetLocalProductsCountUseCase
) : ViewModel() {

    private val _event = MutableSharedFlow<ProductListEvent>()
    val event = _event.asSharedFlow()

    private val _state = MutableStateFlow(ProductListState())
    val state = _state
        .onStart {
            if (_state.value.categories.isEmpty() || _state.value.isCategoryError) {
                initializeData()
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = ProductListState()
        )

    private var searchJob: Job? = null
    private var dataObservationJob: Job? = null
    private var isInitializing = false

    private fun initializeData() {
        if (isInitializing) return
        isInitializing = true
        viewModelScope.launch {
            try {
                _state.update { it.copy(isLoading = true, isCategoryError = false) }
                
                 val categoryResult = getCategoriesUseCase()
                    .filter { it !is Resource.Loading }
                    .first()
                
                if (categoryResult is Resource.Error) {
                    _state.update { it.copy(isLoading = false, isCategoryError = true) }
                    return@launch
                }

                if (categoryResult is Resource.Success) {
                    _state.update { it.copy(categories = categoryResult.data) }
                }
                
                 observeCategories()

                 loadData()

                 refreshFromNetworkInternal(isInitial = true)
            } finally {
                isInitializing = false
            }
        }
    }

    private fun observeCategories() {
        viewModelScope.launch {
            getCategoriesUseCase().collectLatest { resource ->
                if (resource is Resource.Success) {
                    _state.update { it.copy(categories = resource.data) }
                }
            }
        }
    }

    private fun loadData() {
        dataObservationJob?.cancel()
        dataObservationJob = viewModelScope.launch {
            val query = _state.value.searchQuery
            val category = _state.value.selectedCategory

            val currentLimit = _state.value.skip + 10
            val flow = when {
                query.isNotBlank() -> searchProductsUseCase(query, skip = 0, limit = currentLimit)
                category != null -> filterProductsByCategoryUseCase(category, skip = 0, limit = currentLimit)
                else -> getProductsUseCase(skip = 0, limit = currentLimit)
            }

            flow.collectLatest { resource ->
                when (resource) {
                    is Resource.Success -> {
                        _state.update { it.copy(products = resource.data) }
                    }
                    is Resource.Error -> {
                        val message = "Unable to fetch data"
                        _state.update { it.copy(error = message) }
                        _event.emit(ProductListEvent.ShowError(message))
                    }
                    Resource.Loading -> { }
                }
            }
        }
    }

    private suspend fun refreshFromNetworkInternal(isInitial: Boolean = false, isRefresh: Boolean = false) {
        if (_state.value.isLoading && !isInitial || _state.value.isRefreshing) return
        
        if (isRefresh) {
            _state.update { it.copy(isRefreshing = true, skip = 0, hasReachedEnd = false, error = null) }
        } else if (isInitial) {
            _state.update { it.copy(isLoading = true, error = null) }
        } else {
            _state.update { it.copy(isLoading = true, error = null) }
        }

        val query = _state.value.searchQuery
        val category = _state.value.selectedCategory
        val result = refreshProductsUseCase(
            skip = _state.value.skip,
            limit = 10,
            query = if (query.isNotBlank()) query else null,
            category = category
        )
        
        when (result) {
            is Resource.Success -> {
                _state.update { 
                    it.copy(
                        skip = it.skip + 10,
                        isLoading = false,
                        isRefreshing = false,
                        hasReachedEnd = result.data
                    ) 
                }
                loadData()
            }
            is Resource.Error -> {

                if (isInitial && _state.value.products.isEmpty()) {
                    kotlinx.coroutines.delay(300) 
                }

                // Check DB if we have more actual local items
                val targetLimit = _state.value.skip + 10
                val queryVal = if (_state.value.searchQuery.isNotBlank()) _state.value.searchQuery else null
                val localCount = getLocalProductsCountUseCase(query = queryVal, category = _state.value.selectedCategory)
                val canLoadMoreFromDb = localCount > _state.value.products.size

                if (canLoadMoreFromDb) {
                    _state.update { 
                        it.copy(
                            skip = it.skip + 10,
                            isLoading = false,
                            isRefreshing = false,
                            hasReachedEnd = false
                        )
                    }
                    loadData()
                } else {
                    val hasItems = _state.value.products.isNotEmpty()
                    val errorMessage = when {
                        hasItems -> "Unable to load more products"
                        isInitial || isRefresh -> "Unable to get latest products. Please check your internet connection."
                        else -> "Unable to load more products"
                    }

                    _state.update { it.copy(isLoading = false, isRefreshing = false, error = errorMessage) }
                    
                     when {
                        isRefresh -> {
                            _event.emit(ProductListEvent.ShowError("Unable to update data"))
                        }
                        isInitial -> {
                            val toastMessage = if (hasItems) {
                                "Unable to update data"
                            } else {
                                "Unable to get latest products. Please check your internet connection."
                            }
                            _event.emit(ProductListEvent.ShowError(toastMessage))
                        }
                     }
                }
            }
            Resource.Loading -> { }
        }
    }

    private fun refreshFromNetwork(isInitial: Boolean = false, isRefresh: Boolean = false) {
        viewModelScope.launch {
            refreshFromNetworkInternal(isInitial, isRefresh)
        }
    }

    fun onAction(action: ProductListAction) {
        when (action) {
            is ProductListAction.CategorySelected -> {
                if (_state.value.searchQuery.isEmpty()) {
                    _state.update { it.copy(selectedCategory = action.category, skip = 0, hasReachedEnd = false) }
                    loadData()
                    refreshFromNetwork(isInitial = true)
                }
            }
            ProductListAction.LoadMore -> {
                refreshFromNetwork()
            }
            is ProductListAction.ProductClicked -> {
                viewModelScope.launch {
                    _event.emit(ProductListEvent.GoToProductDetail(action.productId))
                }
            }
            ProductListAction.Refresh -> {
                refreshFromNetwork(isRefresh = true)
            }
            is ProductListAction.SearchQueryChanged -> {
                _state.update { 
                    it.copy(
                        searchQuery = action.query, 
                        skip = 0, 
                        hasReachedEnd = false 
                    ) 
                }
                searchJob?.cancel()
                searchJob = viewModelScope.launch {
                    kotlinx.coroutines.delay(500)
                    loadData()
                    refreshFromNetwork(isInitial = true)
                }
            }
            ProductListAction.Init -> {
                initializeData()
            }
        }
    }
}
