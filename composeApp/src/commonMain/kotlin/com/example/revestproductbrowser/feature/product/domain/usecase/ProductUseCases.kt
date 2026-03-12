package com.example.revestproductbrowser.feature.product.domain.usecase

import com.example.revestproductbrowser.core.util.Resource
import com.example.revestproductbrowser.feature.product.domain.model.Product
import com.example.revestproductbrowser.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

class GetProductsUseCase(
    private val repository: ProductRepository
) {
    operator fun invoke(skip: Int, limit: Int): Flow<Resource<List<Product>>> {
        return repository.getAllProductsFlow(limit, skip)
    }
}

class SearchProductsUseCase(
    private val repository: ProductRepository
) {
    operator fun invoke(query: String, skip: Int, limit: Int): Flow<Resource<List<Product>>> {
        return repository.searchProductsFlow(query, skip, limit)
    }
}

class FilterProductsByCategoryUseCase(
    private val repository: ProductRepository
) {
    operator fun invoke(category: String, skip: Int, limit: Int): Flow<Resource<List<Product>>> {
        return repository.getProductsByCategoryFlow(category, skip, limit)
    }
}

class RefreshProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(skip: Int, limit: Int = 20, query: String? = null, category: String? = null): Resource<Boolean> {
        return repository.refreshProducts(skip, limit, query, category)
    }
}

class GetProductByIdUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Int): Resource<Product> {
        return repository.getProductById(id)
    }
}

class GetLocalProductsCountUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(query: String? = null, category: String? = null): Int {
        return repository.getLocalProductsCount(query, category)
    }
}
