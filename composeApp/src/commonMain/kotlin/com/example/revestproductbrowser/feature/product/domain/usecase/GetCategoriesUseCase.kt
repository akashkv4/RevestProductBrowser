package com.example.revestproductbrowser.feature.product.domain.usecase

import com.example.revestproductbrowser.core.util.Resource
import com.example.revestproductbrowser.feature.product.domain.model.Category
import com.example.revestproductbrowser.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

class GetCategoriesUseCase(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<Resource<List<Category>>> {
        return repository.getCategories()
    }
}
