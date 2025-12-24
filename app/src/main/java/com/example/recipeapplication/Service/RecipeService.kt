package com.example.recipeapplication.Service

import android.net.Uri
import com.example.recipeapplication.Data.Recipe

interface RecipeService {
    //اخذ قائمة من بيانات الوصفات
      suspend fun getRecipes(): List<Recipe>
    suspend fun getAllRecipes(): List<Recipe>
      // البحث عن الوثفة بستخدام المعرف الخاص بها
    suspend fun getRecipeById(id: String): Recipe?
    // اصافة وصفة جديدة
   suspend fun addRecipe(recipe: Recipe)
    //  suspend fun addRecipe(name: String, image: String,
    //                      peopleEnough: String, PreparaTime: String, time: String, fiiTime: String)

    // تعديل وصفة موجوده
    suspend fun updateRecipe(recipe: Recipe)
    //حذف الوصفة
    suspend fun deleteRecipe(id: String)
    // البحث عن الوصفات
    suspend fun searchRecipes(query: String): List<Recipe>
//اضافة التعليقات للوصفات
    suspend fun addComment(recipeId: String, comment: String)
    //اضافة الصورة او تخزنها في الاستورج
    suspend fun uploadRecipeImage(uid: String, docId: String, imageUri: Uri?): String



}