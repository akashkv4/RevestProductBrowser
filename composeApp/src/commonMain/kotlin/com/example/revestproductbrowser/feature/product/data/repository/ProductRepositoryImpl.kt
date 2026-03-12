package com.example.revestproductbrowser.feature.product.data.repository

import com.example.revestproductbrowser.feature.product.data.local.CategoryDao
import com.example.revestproductbrowser.feature.product.data.local.ProductDao
import com.example.revestproductbrowser.feature.product.data.mapper.*
import com.example.revestproductbrowser.feature.product.data.remote.ProductRemoteDataSource
import com.example.revestproductbrowser.core.util.ErrorType
import com.example.revestproductbrowser.core.util.Resource
import com.example.revestproductbrowser.feature.product.domain.model.Category
import com.example.revestproductbrowser.feature.product.domain.model.Product
import com.example.revestproductbrowser.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class ProductRepositoryImpl(
    private val localDataSource: ProductDao,
    private val categoryDao: CategoryDao,
    private val remoteDataSource: ProductRemoteDataSource
) : ProductRepository {

    override fun getAllProductsFlow(limit: Int, skip: Int): Flow<Resource<List<Product>>> {
        return localDataSource.getAllProductsFlow(limit, skip).map { entities ->
            Resource.Success(entities.map { it.toDomain() })
        }
    }

    override fun searchProductsFlow(query: String, skip: Int, limit: Int): Flow<Resource<List<Product>>> {
        return localDataSource.searchProductsFlow(query, limit, skip).map { entities ->
            Resource.Success(entities.map { it.toDomain() })
        }
    }

    override fun getProductsByCategoryFlow(category: String, skip: Int, limit: Int): Flow<Resource<List<Product>>> {
        return localDataSource.getProductsByCategoryFlow(category, limit, skip).map { entities ->
            Resource.Success(entities.map { it.toDomain() })
        }
    }

    override suspend fun getProductById(id: Int): Resource<Product> {
        return try {
            val remoteProduct = remoteDataSource.getProductById(id)
            val entity = remoteProduct.toEntity()
            localDataSource.insertProducts(listOf(entity))
            Resource.Success(entity.toDomain())
        } catch (e: Exception) {
            e.printStackTrace()
            // Fallback to local
            val entity = localDataSource.getProductById(id)
            if (entity != null) {
                Resource.Success(entity.toDomain())
            } else {
                Resource.Error(ErrorType.Unknown("Product not found locally"))
            }
        }
    }

    override suspend fun refreshProducts(
        skip: Int,
        limit: Int,
        query: String?,
        category: String?
    ): Resource<Boolean> {
        return try {
            val response = when {
                query != null -> remoteDataSource.searchProducts(query, skip, limit)
                category != null -> {
                    val categoryEntity = categoryDao.getCategoryBySlug(category)
                    val url = categoryEntity?.url ?: "https://dummyjson.com/products/category/$category"
                    remoteDataSource.getProductsByCategory(url, skip, limit)
                }
                else -> remoteDataSource.getProducts(skip, limit)
            }
            val entities = response.products.map { it.toEntity() }
            localDataSource.insertProducts(entities)
            
            val hasReachedEnd = (response.skip + response.products.size >= response.total)
            Resource.Success(hasReachedEnd)
        } catch (e: Exception) {
            e.printStackTrace()
            Resource.Error(ErrorType.Network)
        }
    }

    override suspend fun getLocalProductsCount(query: String?, category: String?): Int {
        return when {
            query != null -> localDataSource.getSearchProductsCount(query)
            category != null -> localDataSource.getProductsCountByCategory(category)
            else -> localDataSource.getProductsCount()
        }
    }

    override fun getCategories(): Flow<Resource<List<Category>>> = flow {
        emit(Resource.Loading)
        try {
            val cachedCount = categoryDao.getCategoriesCount()
            if (cachedCount == 0) {
                val remoteCategories = remoteDataSource.getCategories()
                categoryDao.insertCategories(remoteCategories.map { it.toCategoryEntity() })
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emit(Resource.Error(ErrorType.Network))
        }
        
        categoryDao.getAllCategories().collect { entities ->
            emit(Resource.Success(entities.map { it.toDomainModel() }))
        }
    }
}
