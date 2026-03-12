package com.example.revestproductbrowser.feature.product.di

import com.example.revestproductbrowser.feature.product.data.remote.ProductRemoteDataSource
import com.example.revestproductbrowser.feature.product.domain.repository.ProductRepository
import com.example.revestproductbrowser.feature.product.data.repository.ProductRepositoryImpl
import com.example.revestproductbrowser.feature.product.domain.usecase.*
import com.example.revestproductbrowser.feature.product_list.presentation.ProductListViewModel
import com.example.revestproductbrowser.feature.product_detail.presentation.ProductDetailViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val productModule = module {
    single { ProductRemoteDataSource(get()) }
    single<ProductRepository> { ProductRepositoryImpl(get(), get(), get()) }

    // UseCases
    factory { GetProductsUseCase(get()) }
    factory { SearchProductsUseCase(get()) }
    factory { FilterProductsByCategoryUseCase(get()) }
    factory { RefreshProductsUseCase(get()) }
    factory { GetProductByIdUseCase(get()) }
    factory { GetCategoriesUseCase(get()) }
    factory { GetLocalProductsCountUseCase(get()) }

    viewModelOf(::ProductListViewModel)
    factory { params -> ProductDetailViewModel(productId = params.get(), getProductByIdUseCase = get()) }
}
