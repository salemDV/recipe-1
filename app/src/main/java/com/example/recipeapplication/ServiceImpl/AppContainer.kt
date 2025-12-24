package com.example.recipeapplication.ServiceImpl

import com.example.recipeapplication.Service.AccountService
import com.example.recipeapplication.Service.RecipeService
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

// AppContainer.kt

interface AppContainer {
    // تحديد الخدمة المطلوبة هنا
    val accountService: AccountService
    val recipeService: RecipeService
}

class DefaultAppContainer : AppContainer {
    // تهيئة Firebase Auth (يجب أن يتم تهيئته مسبقًا في Application)
    private val auth = Firebase.auth
    private val store = Firebase.firestore


    // إنشاء مثيل AccountService مرة واحدة عند الطلب (lazy)
    override val accountService: AccountService by lazy {
        // افترض أنك تستخدم DefaultAccountService الذي قمنا بتعريفه أعلاه
        AccountServiceImpl(auth)
    }

    override val recipeService: RecipeService by lazy {
        RecipeServiceImpl(store, auth, accountService)
    }
}


