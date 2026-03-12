package com.example.revestproductbrowser

import androidx.compose.ui.window.ComposeUIViewController
import com.example.revestproductbrowser.app.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }