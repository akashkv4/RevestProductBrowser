package com.example.revestproductbrowser.feature.product.domain.usecase

import com.example.revestproductbrowser.core.util.ErrorType
import com.example.revestproductbrowser.core.util.Resource
import com.example.revestproductbrowser.feature.product.domain.model.Product
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GetProductsUseCaseTest {

    private lateinit var getProductsUseCase: GetProductsUseCase
    private lateinit var fakeRepository: FakeProductRepository

    @BeforeTest
    fun setUp() {
        fakeRepository = FakeProductRepository()
        getProductsUseCase = GetProductsUseCase(fakeRepository)
    }

    @Test
    fun `invoke returns loading then success with products`() = runTest {
        // Arrange
        val mockProducts = listOf(
            Product(
                id = 1,
                title = "Test Product 1",
                description = "Desc 1",
                category = "cat 1",
                price = 10.0,
                discountPercentage = 0.0,
                rating = 4.5,
                stock = 10,
                thumbnail = "thumb1.jpg",
                images = emptyList(),
                reviewCount = 5
            ),
            Product(
                id = 2,
                title = "Test Product 2",
                description = "Desc 2",
                category = "cat 2",
                price = 20.0,
                discountPercentage = 0.0,
                rating = 4.0,
                stock = 5,
                thumbnail = "thumb2.jpg",
                images = emptyList(),
                reviewCount = 2
            )
        )
        fakeRepository.productsToReturn = mockProducts


        val results = getProductsUseCase(skip = 0, limit = 10).toList()


        assertEquals(2, results.size)
        assertTrue(results[0] is Resource.Loading)
        assertTrue(results[1] is Resource.Success)
        assertEquals(mockProducts, (results[1] as Resource.Success).data)
    }


    @Test
    fun `invoke returns loading then error when repository fails`() = runTest {

        fakeRepository.returnError = true


        val results = getProductsUseCase(skip = 0, limit = 10).toList()


        assertEquals(2, results.size)
        assertTrue(results[0] is Resource.Loading)
        assertTrue(results[1] is Resource.Error)
        assertEquals(ErrorType.Unknown("Test Error"), (results[1] as Resource.Error).errorType)
    }
}
