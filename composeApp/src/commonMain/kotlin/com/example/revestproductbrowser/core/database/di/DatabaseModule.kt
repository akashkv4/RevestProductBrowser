package com.example.revestproductbrowser.core.database.di

import com.example.revestproductbrowser.core.database.AppDatabase
import org.koin.dsl.module

val databaseModule = module {
    single { get<AppDatabase>().productDao() }
    single { get<AppDatabase>().categoryDao() }
}
