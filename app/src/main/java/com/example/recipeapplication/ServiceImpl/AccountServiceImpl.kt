package com.example.recipeapplication.ServiceImpl

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.recipeapplication.Data.User
import com.example.recipeapplication.Service.AccountService
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

//هنا يتم تنفيذ الواجهة
class AccountServiceImpl(
      val auth: FirebaseAuth,

): AccountService {

     private val firestore = FirebaseFirestore.getInstance()
//هذه الكود لقراءة البيانات من فايربيز
    override suspend fun getUserData(): User? {

//    return try {
//        val uid = currentUserId
//        if (uid.isEmpty()) return null
//
//        val doc = FirebaseFirestore.getInstance()
//            .collection("users")
//            .document(uid)
//            .get()
//            .await()
//
//        if (!doc.exists()) return null
//
//        doc.toObject(User::class.java)
//    } catch (e: Exception) {
//        Log.e("AccountService", "Error fetching user data", e)
//        null
//    }

        val uid = currentUserId
        if (uid.isEmpty()) return null

        val doc = FirebaseFirestore.getInstance()
            .collection("users")
            .document(uid)
            .get()
            .await()

        return doc.toObject(User::class.java)
    }

    //   بعدين استخدم هذه الكود
// هذه الكود لتخديث البيانات المخزن في فايربيز
    override suspend fun updateUser(user: User) {
        val uid = currentUserId
        if (uid.isEmpty()) throw Exception("No user")

        firestore
            .collection("users")
            .document(uid)
            .update(
                mapOf(
                    "name" to user.userName,
                    "email" to user.email,
                )
            )
            .await()
    }

    // الحصول ع معرف المستخدم الحالي
    override val currentUserId: String get() = Firebase.auth.currentUser?.uid.orEmpty()

    // التحقق من إذا كان هناك مستخدم مسحل الدخول حاليا في التطبيق
    override fun hasUser(): Boolean = Firebase.auth.currentUser != null

// تسجيل دخول للحساب
    override suspend fun signIn(email: String, password: String) {
        auth.signInWithEmailAndPassword(email,password).await()
    }



    //في تعديل في الكود وهو الغير القائمة اليدوية و امررر ملف الداتا كلاس اخاص بامستخدم
//انشاء الحساب  و كتابة البيانات في بايربيز
//
//    override suspend fun signUp(userData: User) {
//
//        // تحقق
//        require(userData.email.isNotBlank()) { "Email is empty" }
//        require(userData.password.isNotBlank()) { "Password is empty" }
//        require(userData.userName.isNotBlank()) { "Username is empty" }
//
//        auth.createUserWithEmailAndPassword(
//            userData.email,
//            userData.password
//        ).await()
//
//        val firebaseUser = auth.currentUser
//            ?: throw Exception("Authentication failed")
//
//        val userId = firebaseUser.uid
//
//        firebaseUser.sendEmailVerification().await()
//
//        val finalUser = userData.copy(
//            uid = userId
//        )
//
//        firestore.collection("users")
//            .document(userId)
//            .set(finalUser)
//            .await()
//    }


    override suspend fun signUp(
       user: User) {
        // 1. إنشاء حساب المصادقة
        auth.createUserWithEmailAndPassword(user.email,user. password).await()

        // 2. الحصول على UID
        val userx = auth.currentUser ?: throw Exception("Authentication failed after signup")
        val userId = userx.uid

        // 🔑 الخطوة المضافة: إرسال بريد التحقق
        userx.sendEmailVerification().await() // استخدم await() إذا كان متوفراً للـ Task

        // 3. كتابة البيانات إلى Firestore (التي تم تنفيذها سابقاً)
//        val userData = mapOf(
//            "userName" to user.userName,
//            "email" to email,
//            "password" to password,
//            "uid" to userId,
//            "heyuaer" to heyuaer
//            //"created_at" to FieldValue.serverTimestamp()
//        )
        val userData = mapOf(
            "uid" to user.uid,
            "userName" to user.userName,
            "email" to user.email,
            "password" to user.password,
            "heyuaer" to user.heyuaer,
            "image" to (user.image ?: "")
        )

        firestore.collection("users")
            //نفس الكود اللي تحتو بس هذا في صفحة فاير بيز في صفحة الدوكمنت يعرض الايدي الخاص بكل مستخدم
            .document(userId)
            // اما هنا يعرض اسم المستخدم بدلان من الايدي
            // .document(email)

            .set(userData)
            .await()

    }
//    override suspend fun signUp(
//        userName: String,
//        email: String,
//        password: String,
//        heyuaer: String
//    ) {
//        // 1. إنشاء حساب المصادقة
//        auth.createUserWithEmailAndPassword(email, password).await()
//
//        // 2. الحصول على UID
//        val user = auth.currentUser ?: throw Exception("Authentication failed after signup")
//        val userId = user.uid
//
//        // 🔑 الخطوة المضافة: إرسال بريد التحقق
//        user.sendEmailVerification().await() // استخدم await() إذا كان متوفراً للـ Task
//
//        // 3. كتابة البيانات إلى Firestore (التي تم تنفيذها سابقاً)
//        val userData = mapOf(
//            "userName" to userName,
//            "email" to email,
//            "password" to password,
//            "uid" to userId,
//            "heyuaer" to heyuaer,
////            "created_at" to FieldValue.serverTimestamp()
//        )
//
//        firestore.collection("users")
//            //نفس الكود اللي تحتو بس هذا في صفحة فاير بيز في صفحة الدوكمنت يعرض الايدي الخاص بكل مستخدم
//            .document(userId)
//            // اما هنا يعرض اسم المستخدم بدلان من الايدي
//           // .document(userName)
//
//            .set(userData)
//            .await()
//
//    }



//تسجيل خروج من الحساب
    override suspend fun signOut() {
        auth.signOut()
    }

//حذف الحساب
    override suspend fun deleteAccount() {
        auth.currentUser?.delete()?.await()

    }

}