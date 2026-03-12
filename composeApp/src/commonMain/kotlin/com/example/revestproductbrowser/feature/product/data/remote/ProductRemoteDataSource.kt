package com.example.revestproductbrowser.feature.product.data.remote

import com.example.revestproductbrowser.feature.product.data.remote.dto.ProductResponseDto
import com.example.revestproductbrowser.feature.product.data.remote.dto.CategoryDto
import com.example.revestproductbrowser.feature.product.data.remote.dto.ProductDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ProductRemoteDataSource(
    private val client: HttpClient
) {
    suspend fun getProducts(skip: Int, limit: Int): ProductResponseDto {
        return client.get("https://dummyjson.com/products") {
            parameter("skip", skip)
            parameter("limit", limit)
        }.body()
    }

    suspend fun getCategories(): List<CategoryDto> {
        return client.get("https://dummyjson.com/products/categories").body()
    }

    suspend fun getProductsByCategory(url: String, skip: Int, limit: Int): ProductResponseDto {
        return client.get(url) {
            parameter("skip", skip)
            parameter("limit", limit)
        }.body()
    }

    suspend fun searchProducts(query: String, skip: Int, limit: Int): ProductResponseDto {
        return client.get("https://dummyjson.com/products/search") {
            parameter("q", query)
            parameter("skip", skip)
            parameter("limit", limit)
        }.body()
    }

    suspend fun getProductById(id: Int): ProductDto {
        return client.get("https://dummyjson.com/products/$id").body()
    }
}
