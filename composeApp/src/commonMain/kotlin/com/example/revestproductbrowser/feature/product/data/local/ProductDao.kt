package com.example.revestproductbrowser.feature.product.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM products LIMIT :limit OFFSET :offset")
    fun getAllProductsFlow(limit: Int, offset: Int): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE id = :id")
    suspend fun getProductById(id: Int): ProductEntity?

    @Query("SELECT * FROM products WHERE category = :category LIMIT :limit OFFSET :offset")
    fun getProductsByCategoryFlow(category: String, limit: Int, offset: Int): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE title LIKE '%' || :query || '%' LIMIT :limit OFFSET :offset")
    fun searchProductsFlow(query: String, limit: Int, offset: Int): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducts(products: List<ProductEntity>)

    @Query("DELETE FROM products")
    suspend fun clearProducts()

    @Query("SELECT COUNT(*) FROM products")
    suspend fun getProductsCount(): Int

    @Query("SELECT COUNT(*) FROM products WHERE category = :category")
    suspend fun getProductsCountByCategory(category: String): Int

    @Query("SELECT COUNT(*) FROM products WHERE title LIKE '%' || :query || '%'")
    suspend fun getSearchProductsCount(query: String): Int
}
