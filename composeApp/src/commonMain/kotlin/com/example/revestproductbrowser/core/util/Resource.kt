package com.example.revestproductbrowser.core.util

sealed class Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>()
    data class Error(val errorType: ErrorType) : Resource<Nothing>()
    data object Loading : Resource<Nothing>()
}
