package com.example.revestproductbrowser.feature.product.data.mapper

import com.example.revestproductbrowser.feature.product.data.local.ProductEntity
import com.example.revestproductbrowser.feature.product.data.local.CategoryEntity
import com.example.revestproductbrowser.feature.product.data.remote.dto.ProductDto
import com.example.revestproductbrowser.feature.product.data.remote.dto.CategoryDto
import com.example.revestproductbrowser.feature.product.domain.model.Product
import com.example.revestproductbrowser.feature.product.domain.model.Category
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

fun ProductDto.toEntity(): ProductEntity {
    return ProductEntity(
        id = id,
        title = title,
        description = description,
        category = category,
        price = price,
        discountPercentage = discountPercentage,
        rating = rating,
        stock = stock,
        brand = brand,
        thumbnail = thumbnail,
        images = Json.encodeToString(images),
        reviewCount = reviews.size
    )
}

fun ProductEntity.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        category = category,
        price = price,
        discountPercentage = discountPercentage,
        rating = rating,
        stock = stock,
        brand = brand,
        thumbnail = thumbnail,
        images = try { Json.decodeFromString(images) } catch (e: Exception) { emptyList() },
        reviewCount = reviewCount
    )
}

fun CategoryDto.toCategoryEntity(): CategoryEntity {
    return CategoryEntity(
        slug = slug,
        name = name,
        url = url
    )
}

fun CategoryEntity.toDomainModel(): Category {
    return Category(
        slug = slug,
        name = name,
        url = url
    )
}
