package com.example.revestproductbrowser.core.util

sealed class ErrorType {
    object Network : ErrorType()
    object Server : ErrorType()
    object Database : ErrorType()
    data class Unknown(val message: String) : ErrorType()
}
