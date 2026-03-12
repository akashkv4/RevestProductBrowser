package com.example.revestproductbrowser.feature.product.domain.repository

import com.example.revestproductbrowser.core.util.Resource
import com.example.revestproductbrowser.feature.product.domain.model.Category
import com.example.revestproductbrowser.feature.product.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getAllProductsFlow(limit: Int, skip: Int): Flow<Resource<List<Product>>>
    fun searchProductsFlow(query: String, skip: Int, limit: Int): Flow<Resource<List<Product>>>
    fun getProductsByCategoryFlow(category: String, skip: Int, limit: Int): Flow<Resource<List<Product>>>
    suspend fun getProductById(id: Int): Resource<Product>
    suspend fun refreshProducts(
        skip: Int = 0,
        limit: Int = 20,
        query: String? = null,
        category: String? = null
    ): Resource<Boolean>
    fun getCategories(): Flow<Resource<List<Category>>>
}
