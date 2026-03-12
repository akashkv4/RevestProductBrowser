package com.example.revestproductbrowser.feature.product.domain.usecase

import com.example.revestproductbrowser.core.util.Resource
import com.example.revestproductbrowser.feature.product.domain.model.Category
import com.example.revestproductbrowser.feature.product.domain.model.Product
import com.example.revestproductbrowser.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FakeProductRepository : ProductRepository {

    var productsToReturn: List<Product> = emptyList()
    var returnError: Boolean = false

    override fun getAllProductsFlow(limit: Int, skip: Int): Flow<Resource<List<Product>>> = flow {
        emit(Resource.Loading)
        if (returnError) {
            emit(Resource.Error(com.example.revestproductbrowser.core.util.ErrorType.Unknown("Test Error")))
        } else {
             emit(Resource.Success(productsToReturn.drop(skip).take(limit)))
        }
    }

    override fun searchProductsFlow(
        query: String,
        skip: Int,
        limit: Int
    ): Flow<Resource<List<Product>>> {
        TODO("Not yet implemented")
    }

    override fun getProductsByCategoryFlow(
        category: String,
        skip: Int,
        limit: Int
    ): Flow<Resource<List<Product>>> {
        TODO("Not yet implemented")
    }

    override suspend fun getProductById(id: Int): Resource<Product> {
        TODO("Not yet implemented")
    }

    override suspend fun refreshProducts(
        skip: Int,
        limit: Int,
        query: String?,
        category: String?
    ): Resource<Boolean> {
        TODO("Not yet implemented")
    }

    override suspend fun getLocalProductsCount(
        query: String?,
        category: String?
    ): Int {
        TODO("Not yet implemented")
    }

    override fun getCategories(): Flow<Resource<List<Category>>> {
        TODO("Not yet implemented")
    }
}
