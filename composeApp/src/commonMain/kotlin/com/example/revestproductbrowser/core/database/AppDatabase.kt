package com.example.revestproductbrowser.core.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.example.revestproductbrowser.feature.product.data.local.CategoryDao
import com.example.revestproductbrowser.feature.product.data.local.CategoryEntity
import com.example.revestproductbrowser.feature.product.data.local.ProductDao
import com.example.revestproductbrowser.feature.product.data.local.ProductEntity

@Database(entities = [ProductEntity::class, CategoryEntity::class], version = 1, exportSchema = false)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun categoryDao(): CategoryDao
}

expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase>
