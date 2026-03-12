package com.example.revestproductbrowser.app.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

import com.example.revestproductbrowser.core.database.di.databaseModule
import com.example.revestproductbrowser.core.network.di.networkModule
import com.example.revestproductbrowser.feature.product.di.productModule

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            platformModule,
            sharedModule,
            networkModule,
            databaseModule,
            productModule
        )
    }
}
