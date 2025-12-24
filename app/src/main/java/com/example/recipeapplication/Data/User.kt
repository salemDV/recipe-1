package com.example.recipeapplication.Data
//1
//هذا الملف فيه بيانات المستخدمين عند تسجيل الدخول او انشاء الحساب
//قابلة لتعديل
data class User(
   val uid: String = "",
   val image: String? = null,
   val userName:String= "",
    val email: String= "",
    val heyuaer: String= "",
    val password: String= "",

)
