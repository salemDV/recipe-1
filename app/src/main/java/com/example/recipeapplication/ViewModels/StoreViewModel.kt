package com.example.recipeapplication.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapplication.Data.Recipe
import com.example.recipeapplication.Service.RecipeService
import kotlinx.coroutines.launch









 sealed interface RecipesUiState {
    object Loading : RecipesUiState
    data class Success(val recipes: List<Recipe>) : RecipesUiState
    data class Error(val message: String) : RecipesUiState
}

class StoreViewModel(private val recipeService: RecipeService): ViewModel() {

    var aname by mutableStateOf("")
    var aimage by mutableStateOf("")
    var PreparaTime by mutableStateOf("")
    var time by mutableStateOf("")
    var peopleEnough by mutableStateOf("")
    var ingredients by mutableStateOf(listOf<String>())
    var steps by mutableStateOf(listOf<String>())



//    fun addRecipe(onSuccess: () -> Unit, onError: (String) -> Unit) {
//        viewModelScope.launch {
//            recipeService.addRecipe(aname,
//                aimage,peopleEnough,
//                PreparaTime,time,"",
//
//                steps,ingredients
//                )
//
//        }
//    }

    suspend fun addRecipe(recipe: Recipe) {
        viewModelScope.launch {
            try {
                recipeService.addRecipe(recipe)
            }catch (e: Exception){
                allRecipesUiState = RecipesUiState.Error(e.message ?: "Error")

            }

        }
    }
    //كود تجريبي
    var allRecipesUiState: RecipesUiState by mutableStateOf(RecipesUiState.Loading)
        private set

    init {
        getAllRecipes()
        loadAllRecipes()
    }
    // 🔥 دالة لتحميل جميع الوصفات (لشاشة الهوم)
    private fun loadAllRecipes() {
        viewModelScope.launch {
            allRecipesUiState = RecipesUiState.Loading
            try {
                val data = recipeService.getAllRecipes()
                allRecipesUiState = RecipesUiState.Success(data)
            } catch (e: Exception) {
                allRecipesUiState = RecipesUiState.Error(e.message ?: "Error loading recipes")
            }
        }
    }
    fun refreshAllRecipes() {
        loadAllRecipes()
    }
    private fun getAllRecipes() {
        viewModelScope.launch {
            try {
                val data = recipeService.getAllRecipes()
                loadAllRecipes()

                allRecipesUiState = RecipesUiState.Success(data)
            } catch (e: Exception) {
                allRecipesUiState = RecipesUiState.Error(e.message ?: "Error")
            }
        }
    }

    var myrecipesState:RecipesUiState by mutableStateOf(RecipesUiState.Loading)
        private set
    init {
        getRecipes()
    }
    fun getRecipes() {
        viewModelScope.launch {
            try {
                val data = recipeService.getRecipes()
                myrecipesState = RecipesUiState.Success(data)
                // myrecipesState = recipeService.getRecipes()
                //   onSuccess()
            } catch (e: Exception) {
                myrecipesState = RecipesUiState.Error(e.message ?: "Error")
            }
        }
    }

//    fun updateRecipe(recipe: Recipe) {}
//    fun deleteRecipe(recipeId: String) {}
//    fun getRecipeById(recipeId: String) {}
}


//sealed interface RecipesUiState {
//    object Loading : RecipesUiState
//    data class Success(val recipes: List<Recipe>) : RecipesUiState
//    data class Error(val message: String) : RecipesUiState
//}
//
//class StoreViewModel(private val recipeService: RecipeService): ViewModel() {
//
////    var aname by mutableStateOf("")
////    var aimage by mutableStateOf("")
////    var PreparaTime by mutableStateOf("")
////    var time by mutableStateOf("")
////    var peopleEnough by mutableStateOf("")
////    var ingredients by mutableStateOf(listOf<String>())
////    var steps by mutableStateOf(listOf<String>())
//
//
//
////    fun addRecipe(onSuccess: () -> Unit, onError: (String) -> Unit) {
////        viewModelScope.launch {
////            recipeService.addRecipe(aname,
////                aimage,peopleEnough,
////                PreparaTime,time,"",
////
////                steps,ingredients
////                )
////
////        }
////    }
//var allRecipesUiState: RecipesUiState by mutableStateOf(RecipesUiState.Loading)
//    private set
//
//    var myRecipesUiState:RecipesUiState by mutableStateOf(RecipesUiState.Loading)
//        private set
//
//    init {
//            getAllRecipes()
//        }
//
//
//
////    suspend fun addRecipe(recipe: Recipe) {
////        viewModelScope.launch {
////            try {
////                recipeService.addRecipe(recipe)
////            }catch (e: Exception){
////                allRecipesUiState = RecipesUiState.Error(e.message ?: "Error")
////
////            }
////
////        }
////    }
//    //كود تجريبي
//
//
//    private fun getAllRecipes() {
//        viewModelScope.launch {
//            allRecipesUiState = RecipesUiState.Loading
//            try {
//                val data = recipeService.getAllRecipes()
//               // val mydata = recipeService.getRecipes()
//                //   myRecipesUiState = RecipesUiState.Success(mydata)
//               allRecipesUiState = RecipesUiState.Success(data)
//            } catch (e: Exception) {
//                allRecipesUiState = RecipesUiState.Error(e.message ?: "Error")
//            }
//        }
//    }
//    // 🔥 دالة لتحميل الوصفات الشخصية (عند الحاجة)
//    fun loadMyRecipes() {
//        viewModelScope.launch {
//            myRecipesUiState = RecipesUiState.Loading
//            try {
//                val data = recipeService.getRecipes()
//                myRecipesUiState = RecipesUiState.Success(data)
//            } catch (e: Exception) {
//                myRecipesUiState = RecipesUiState.Error(e.message ?: "Error loading my recipes")
//            }
//        }
//    }
//
//
//    // 🔥 إضافة وصفة مع تحديث فوري لشاشة الهوم
//    fun addRecipe(recipe: Recipe, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) {
//        viewModelScope.launch {
//            try {
//                recipeService.addRecipe(recipe)
//
//                // تحديث فوري: إعادة تحميل جميع الوصفات
//                getAllRecipes()
//
//                // تحديث الوصفات الشخصية إذا كانت الصفحة مفتوحة
//                if (myRecipesUiState is RecipesUiState.Success) {
//                    loadMyRecipes()
//                }
//
//                onSuccess()
//            } catch (e: Exception) {
//                onError(e.message ?: "Error adding recipe")
//            }
//        }
//    }
//    // 🔥 دالة للتحديث اليدوي إذا احتجت
//    fun refreshAllRecipes() {
//        getAllRecipes()
//    }
//
//    // دالة لإعادة تحميل الوصفات الشخصية فقط
//    fun refreshMyRecipes() {
//        loadMyRecipes()
//    }
//
//    // 🔥 دالة للحذف مع تحديث فوري
//    fun deleteRecipe(recipeId: String, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) {
//        viewModelScope.launch {
//            try {
//                recipeService.deleteRecipe(recipeId)
//
//                // تحديث فوري للقوائم
//                getAllRecipes()
//                loadMyRecipes()
//
//                onSuccess()
//            } catch (e: Exception) {
//                onError(e.message ?: "Error deleting recipe")
//            }
//        }
//    }
//
//    // 🔥 دالة للتحديث مع تحديث فوري
//    fun updateRecipe(recipe: Recipe, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) {
//        viewModelScope.launch {
//            try {
//                recipeService.updateRecipe(recipe)
//
//                // تحديث فوري للقوائم
//                getAllRecipes()
//                loadMyRecipes()
//
//                onSuccess()
//            } catch (e: Exception) {
//                onError(e.message ?: "Error updating recipe")
//            }
//        }
//    }
//}

//    init {
//        getRecipes()
//    }
//    fun getRecipes() {
//        viewModelScope.launch {
//            try {
//                val data = recipeService.getRecipes()
//                myrecipesState = RecipesUiState.Success(data)
//              // myrecipesState = recipeService.getRecipes()
//             //   onSuccess()
//            } catch (e: Exception) {
//                myrecipesState = RecipesUiState.Error(e.message ?: "Error")
//            }
//        }
//    }


//    fun updateRecipe(recipe: Recipe) {}
//    fun deleteRecipe(recipeId: String) {}
//    fun getRecipeById(recipeId: String) {}

//}