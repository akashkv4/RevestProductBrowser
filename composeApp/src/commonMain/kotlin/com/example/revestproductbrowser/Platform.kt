package com.example.revestproductbrowser

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform