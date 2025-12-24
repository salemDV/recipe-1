package com.example.recipeapplication

// RecipeApplication.kt

import android.app.Application
import com.example.recipeapplication.ServiceImpl.AppContainer
import com.example.recipeapplication.ServiceImpl.DefaultAppContainer

class RecipeApplication : Application() {
    // تهيئة الحاوية عند بدء تشغيل التطبيق
    lateinit var container: AppContainer
        private set // لضمان عدم تغييرها من الخارج

    override fun onCreate() {
        super.onCreate()
        // تهيئة الحاوية
        container = DefaultAppContainer()
    }
}