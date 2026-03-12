package com.example.revestproductbrowser

import android.app.Application
import com.example.revestproductbrowser.app.di.initKoin
import org.koin.android.ext.koin.androidContext

class RevestApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@RevestApplication)
        }
    }
}
