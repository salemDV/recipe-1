package com.example.recipeapplication.ViewModels

// AppViewModelProvider.kt

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.recipeapplication.RecipeApplication

/**
 * دالة مساعدة للحصول على كائن Application من CreationExtras
 */

/**
 * المصنع العام (Factory) الذي يوفر مثيلات ViewModel
 */
object AppViewModelProvider {
    val Factory: ViewModelProvider.Factory = viewModelFactory {

        initializer {
            AccountViewModel(
                recipeApplication().container.accountService
            )
        }
        initializer {
            StoreViewModel(
                recipeApplication().container.recipeService
            )
        }


    }
}

fun CreationExtras.recipeApplication(): RecipeApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Application) as RecipeApplication
