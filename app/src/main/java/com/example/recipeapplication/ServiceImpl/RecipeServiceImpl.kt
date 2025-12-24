package com.example.recipeapplication.ServiceImpl

import android.net.Uri
import com.example.recipeapplication.Data.Recipe
import com.example.recipeapplication.Data.User
import com.example.recipeapplication.Service.AccountService
import com.example.recipeapplication.Service.RecipeService
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await
import kotlin.coroutines.cancellation.CancellationException

//  التنفيذ الفعلي لواجهة الوصفات
class RecipeServiceImpl (
    val store: FirebaseFirestore,
    val auth: FirebaseAuth,
   // private val recipeService: RecipeService,
    private val accountService: AccountService
): RecipeService {
     val currentUserId: String get() = Firebase.auth.currentUser?.uid.orEmpty()
    override suspend fun addRecipe(recipe: Recipe) {
        try {
            //val uid = auth.currentUser?.uid ?: throw Exception("No user")
//       val docId  = store.collection("recipes").document().id

//       val recipeMap = mapOf(
//           "id" to docId ,
//           "userId" to uid,
//           "name" to recipe.name,
//           "image" to recipe.image,
//           "peopleEnough" to recipe.peopleEnough,
//           "preparaTime" to recipe.PreparaTime,
//           "time" to recipe.time,
//           "fiiTime" to recipe.fiiTime,
//           "ingredients" to recipe.ingredients,
//           "steps" to recipe.steps,
//           "comments" to emptyList<Map<String, Any>>() // جاهز للتعليقات لاحقًا
//
//
//       )
            // val userName = accountService.getCurrentUserName()
            val uid = auth.currentUser?.uid
                ?: throw Exception("No user logged in")

            val user = accountService.getUserData()
                ?: throw Exception("User data not found")


            val docRef = store
                .collection("recipes")
                .document()

            val docId = docRef.id
            val finalRecipe = recipe.copy(
                userName = user.userName,
                imageuser = user.image.toString(),
                userId = uid,
                id = docId,
                time = System.currentTimeMillis().toString(),
            )

            docRef.set(finalRecipe).await()
//موقت
//       store.collection("recipes")
//           .document(docId)
//           .set(recipe)
//           .await()

        }catch (e: CancellationException) {
            // هذا مهم: أعد طرح هذا الخطأ ليعرف النظام أن العملية ألغيت
            throw e
        }catch (e: Exception) {
            throw Exception("فشل في إضافة الوصفة: ${e.message}")
        }

    }
    //عندنا مشكلة هنا وهي ان الاستورج يحتاج الاشتراك  عشان كذا ما حستخدم هذه الدالة اكتب دالة مؤقتة
    // كود تجريبي الاضافة صوره الوصفة الي فاير بيز استورج
    override suspend fun uploadRecipeImage(uid: String, docId: String,
                                           imageUri: Uri?): String {
//        if (imageUri == null) return ""
//
//        return try {
//            val storageRef = FirebaseStorage.getInstance().reference
//                .child("recipes/$uid/$docId.jpg")
//
//
//            storageRef.putFile(imageUri).await()
//
//            storageRef.downloadUrl.await().toString()
//
//        } catch (e: Exception) {
//            throw Exception("خطأ في رفع الصورة: ${e.message}")
//        }
        TODO("Not yet implemented")

    }

    // كتابة بيانات الوصفة في فايربيز
//    override suspend fun addRecipe(
//        name: String,
//        image: String,
//        peopleEnough: Sتtring,
//        PreparaTime: String,
//        time: String,
//        fiiTime: String,
//        ingredients: List<String>,
//        steps: List<String>
//    ) {
//        try {
//            val uid = auth.currentUser?.uid ?: throw Exception("No user")
//            val docId  = store.collection("recipes").document().id
//
//            val recipeMap = mapOf(
//                "id" to docId ,
//                "userId" to uid,
//                "name" to name,
//                "image" to image,
//                "peopleEnough" to peopleEnough,
//                "preparaTime" to PreparaTime,
//                "time" to time,
//                "fiiTime" to fiiTime,
//                "ingredients" to ingredients,
//                "steps" to steps,
//                "comments" to emptyList<Map<String, Any>>() // جاهز للتعليقات لاحقًا
//
//
//            )
//
//            store.collection("recipes")
//                .document(docId)
//                .set(recipeMap)
//                .await()
//
//        }catch (e: Exception)
//        {throw Exception("فشل في إضافة الوصفة: ${e.message}")}
//
//    }



// اخذ قائمة الوصفات من فايربيز
    override suspend fun getRecipes(): List<Recipe> {
    val userId = currentUserId

    val snapshot = FirebaseFirestore.getInstance()
        .collection("recipes")
        .whereEqualTo("userId", userId)
        //.orderBy("time", Query.Direction.DESCENDING)
        .limit(20)
        .get()
        .await()

    return snapshot.toObjects(Recipe::class.java)


}
    override suspend fun getAllRecipes(): List<Recipe> {
        val snapshot = FirebaseFirestore.getInstance()
            .collection("recipes")
            .orderBy("time", Query.Direction.DESCENDING)
            .limit(20)
            .get()
            .await()

        return snapshot.toObjects(Recipe::class.java)
    }
    //
    override suspend fun getRecipeById(id: String): Recipe {
        TODO("Not yet implemented")
    }




    // تحديث بيانات الوصفة في فايربيز
    override suspend fun updateRecipe(recipe: Recipe) {
        TODO("Not yet implemented")
    }

// حذف الوصفة من فايربيز
    override suspend fun deleteRecipe(id: String) {
        TODO("Not yet implemented")
    }

    //البحث عن الوصفات او فلترها
    override suspend fun searchRecipes(query: String): List<Recipe> {
        TODO("Not yet implemented")
    }

    //اضافة التعليقات
    override suspend fun addComment(recipeId: String, comment: String) {
        TODO("Not yet implemented")
    }

}