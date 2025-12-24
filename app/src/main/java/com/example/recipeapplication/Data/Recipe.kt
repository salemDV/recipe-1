package com.example.recipeapplication.Data

//قاعدة بياتات الوصفة
//قابلة لتعديل

data class Recipe(

    //معرف الوصفة او الادي اخاص بالوصفة
    val id: String = "",
    // معرف المستخدم صاحب الوصفة
    val userId : String = "",
    //اسم صاحب الوصفة
    val userName: String = "",
    val imageuser : String = "",
    //إسم الوصفة
    val name: String = "",
    // صورة الوصفة
    val image: String = "",
    val tellUser: String = "",
    // الكمية تكفي لكم شخص
    val peopleEnough: String = "",
    //وقت التحضير
    val PreparaTime: String = "",
    //وقت الطهي
    val time: String = "",
    //الوقت الكامل وهو مجموع وقت التحضير ووقت الطهي
    val fiiTime: String = "",
    //تصنيف الوصفة
    val Category: String = "",
    //مستوى صعوبة الوصفة
    val Level: String = "",
    // قائمة امكونات
    val ingredients: List<IngredientItem> = emptyList(),
    //قائمة الخطوات
    val steps: List<StepItem> = emptyList(),

    // النسخة المتقدمة اللي بعدين استخدمها بعد ما انتهي من اضافة الوصفات و المصادقات
//    val ingredients: List<String> = emptyList(),
//    //قائمة الخطوات
//    val steps: List<String> = emptyList(),

    )

//التعليقات
data class Comment(
    val userId: String = "",
    val comment: String = "",
    val time: Long = System.currentTimeMillis()
)

data class StepItem(
    val id: String = "",
    val name: String = "",
    val number: Int = 0,
    val description: String = "",
    val image: String = ""
)

data class IngredientItem(
    val id: String = "",
    val name: String = "",
    val number: Int = 0,
    //val description: String = "",
    val image: String = ""
)
