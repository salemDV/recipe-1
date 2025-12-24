package com.example.recipeapplication.Service

import com.example.recipeapplication.Data.User

//2
//هذه هي الواجهة وهي اللي يكون فيها كل الطلبات اللي ابغاها تتنفذ
interface AccountService {
    // اخذ معرف المستخدم
    val currentUserId: String
    //التحقق من المستخدم الحالي اذا كان مسجلا ام لا
    fun hasUser(): Boolean


    //تسجيل الدخول
    suspend fun signIn(email: String, password:String)
    //انشاء الحساب
    suspend fun signUp(user: User )
//    suspend fun signUp(userName: String, email: String, password:String,heyuaer: String )

    //تسجيل الخروج
    suspend fun signOut()
    //حذف الحساب
    suspend fun deleteAccount()


    //بستخدام هذا السطر نقدر نقراء البيانات
    suspend fun getUserData(): User?
    // تعديل البيانات
    suspend fun updateUser(user: User)

}


