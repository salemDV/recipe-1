package com.example.recipeapplication.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapplication.Data.User
import com.example.recipeapplication.Service.AccountService
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch






// في ملف منفصل (عادةً ما يكون في نفس مستوى AccountViewModel)
sealed interface AccountUiState{

    object isLoading: AccountUiState
    object isLoggedIn: AccountUiState
    object error: AccountUiState
}


class AccountViewModel( private val accountService: AccountService): ViewModel() {

    var userName by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var heyuaer by mutableStateOf("")
    var message: String by mutableStateOf("")

    var uiState:AccountUiState by mutableStateOf(AccountUiState.isLoading)

    var isLogIn by mutableStateOf(true)
        private set
    var userState by mutableStateOf<User?>(null)
        private set


    init {
        userData()
        // refreshUser()
    }
    fun userData(){
        viewModelScope.launch {
            userState = accountService.getUserData()
        }
    }

    init {
        // تحميل الحالة الأولية
        checkAuthState()
    }

    // 🔥 دالة للتحقق من حالة المصادقة وتحديثها
    private fun checkAuthState() {
        viewModelScope.launch {
            uiState = AccountUiState.isLoading
            try {
                val hasUser = accountService.hasUser()
                if (hasUser) {
                    userState = accountService.getUserData()
//                    if (user != null) {
//                        uiState = AccountUiState.isLoading(user)
//                    } else {
//                        uiState = AccountUiState.isLoggedIn
//                    }
                } else {
                    uiState = AccountUiState.isLoggedIn
                }
            } catch (e: Exception) {
              //  uiState = AccountUiState.error("خطأ في تحميل حالة المصادقة")
            }
        }
    }


    fun checkUser(){
        checkAuthState()
    }


//    fun refreshUser() {
//        viewModelScope.launch {
//            currentUserId = if (accountService.hasUser())
//                accountService.currentUserId
//            else
//                null
//
//            userState = if (currentUserId != null)
//                accountService.getUserData()
//            else
//                null
//        }
//    }

//    fun refreshUser() {
//        viewModelScope.launch {
//            userState = if (accountService.hasUser())
//                accountService.getUserData()
//            else
//                null
//        }
//    }





    fun signIn(onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            // 1. بدء العملية: تعيين حالة التحميل إلى true
            uiState = AccountUiState.isLoading

            try {
                accountService.signIn(email, password)
                checkAuthState()
                message = "تم تسجيل الدخول بنجاح"

                // 2. النجاح: تعيين حالة التحميل إلى false وحالة تسجيل الدخول إلى true
                uiState = AccountUiState.isLoggedIn
                onSuccess()
            } catch (e: Exception) {
                // 3. الفشل: تعيين حالة التحميل إلى false ووضع رسالة الخطأ
                val errorMessage = e.message ?: "حدث خطأ غير معروف"
                message = "فشل تسجيل الدخول"

                uiState = AccountUiState.error
                onError(errorMessage)
            }
        }
    }

    fun hasUser(){

        isLogIn = accountService.hasUser()
    }






    fun signUp(onSuccess: () -> Unit, onError: (String) -> Unit,user: User) {
        viewModelScope.launch {
            try {
                // 1. إنشاء الحساب وكتابة البيانات (عملية طويلة الأمد)
                //accountService.signUp(userName, email, password, heyuaer)
                accountService.signUp(user = user)
                // 2. تحديث الرسالة بعد نجاح إنشاء الحساب
                // نفترض أن دالة accountService.signUp قامت بإرسال بريد التحقق بالفعل
                //  message = "تم إرسال رابط التحقق إلى إميلك. \n بعد التاكيد قم بتسجيل الدخول مرة اخرى."
                if (!Firebase.auth.currentUser!!.isEmailVerified) {
                    Firebase.auth.signOut()
                    throw Exception("يجب تأكيد البريد قبل تسجيل الدخول")
                }


                onSuccess()
            } catch (e: Exception) {
                // 3. معالجة الخطأ
                message = " ${e.message ?: "خطأ غير معروف."}"
                onError(e.message ?: "حدث خطأ غير معروف أثناء إنشاء الحساب.")
            }
        }
        // 🛑 تم حذف الكود المشكل من هنا، لأن عملية التحقق يجب أن تكون داخل الـ launch
    }


    fun signOut(onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                accountService.signOut()
                onSuccess()
                uiState = AccountUiState.isLoggedIn
            }catch (e: Exception){
                onError(e.message?:"هناك خطاء في تسجيل الخروج")
            }
        }
    }


    fun deleteAccount(onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                accountService.deleteAccount()
                onSuccess()

            }catch (e:Exception){
                val errorMessage = if (e.message?.contains("requires recent login") == true) {
                    "لأسباب أمنية، يجب عليك تسجيل الدخول مرة أخرى قبل حذف الحساب."
                } else {
                    e.message ?: "هناك مشكلة في حذف الحساب"
                }
                onError(errorMessage)
            }
        }
    }



}





// في ملف منفصل (عادةً ما يكون في نفس مستوى AccountViewModel)
//sealed interface AccountUiState{
//
//    object isLoading: AccountUiState
//    object isLoggedIn: AccountUiState
//    object error: AccountUiState
//}
//
//
//class AccountViewModel( private val accountService: AccountService): ViewModel() {
//
//   var userName by mutableStateOf("")
//    var email by mutableStateOf("")
//    var password by mutableStateOf("")
//    var heyuaer by mutableStateOf("")
//     var message: String by mutableStateOf("")
//
//    var uiState:AccountUiState by mutableStateOf(AccountUiState.isLoading)
//
//    var isLogIn by mutableStateOf(true)
//        private set
//    var userState by mutableStateOf<User?>(null)
//        private set
//
//
//init {
//    userData()
//    // refreshUser()
//}
//    fun userData(){
//        viewModelScope.launch {
//            userState = accountService.getUserData()
//        }
//    }
//
////    fun refreshUser() {
////        viewModelScope.launch {
////            currentUserId = if (accountService.hasUser())
////                accountService.currentUserId
////            else
////                null
////
////            userState = if (currentUserId != null)
////                accountService.getUserData()
////            else
////                null
////        }
////    }
//
////    fun refreshUser() {
////        viewModelScope.launch {
////            userState = if (accountService.hasUser())
////                accountService.getUserData()
////            else
////                null
////        }
////    }
//
//
//
//
//
//    fun signIn(onSuccess: () -> Unit, onError: (String) -> Unit) {
//        viewModelScope.launch {
//            // 1. بدء العملية: تعيين حالة التحميل إلى true
//            uiState = AccountUiState.isLoading
//
//            try {
//                accountService.signIn(email, password)
//                message = "تم تسجيل الدخول بنجاح"
//
//                // 2. النجاح: تعيين حالة التحميل إلى false وحالة تسجيل الدخول إلى true
//                uiState = AccountUiState.isLoggedIn
//                onSuccess()
//            } catch (e: Exception) {
//                // 3. الفشل: تعيين حالة التحميل إلى false ووضع رسالة الخطأ
//                val errorMessage = e.message ?: "حدث خطأ غير معروف"
//                message = "فشل تسجيل الدخول"
//
//                uiState = AccountUiState.error
//                onError(errorMessage)
//            }
//        }
//    }
//
//    fun hasUser(){
//
//           isLogIn = accountService.hasUser()
//    }
//
//
//
//
//
//
//    fun signUp(onSuccess: () -> Unit, onError: (String) -> Unit,user: User) {
//        viewModelScope.launch {
//            try {
//                // 1. إنشاء الحساب وكتابة البيانات (عملية طويلة الأمد)
//                //accountService.signUp(userName, email, password, heyuaer)
//                accountService.signUp(user = user)
//                // 2. تحديث الرسالة بعد نجاح إنشاء الحساب
//                // نفترض أن دالة accountService.signUp قامت بإرسال بريد التحقق بالفعل
//              //  message = "تم إرسال رابط التحقق إلى إميلك. \n بعد التاكيد قم بتسجيل الدخول مرة اخرى."
//                if (!Firebase.auth.currentUser!!.isEmailVerified) {
//                    Firebase.auth.signOut()
//                    throw Exception("يجب تأكيد البريد قبل تسجيل الدخول")
//                }
//
//
//                onSuccess()
//            } catch (e: Exception) {
//                // 3. معالجة الخطأ
//                message = " ${e.message ?: "خطأ غير معروف."}"
//                onError(e.message ?: "حدث خطأ غير معروف أثناء إنشاء الحساب.")
//            }
//        }
//        // 🛑 تم حذف الكود المشكل من هنا، لأن عملية التحقق يجب أن تكون داخل الـ launch
//    }
//
//
//     fun signOut(onSuccess: () -> Unit, onError: (String) -> Unit) {
//         viewModelScope.launch {
//             try {
//                 accountService.signOut()
//                 refreshUser()
//                 onSuccess()
//                 uiState = AccountUiState.isLoggedIn
//                 //userState = null
//             }catch (e: Exception){
//                 onError(e.message?:"هناك خطاء في تسجيل الخروج")
//             }
//         }
//     }
//
//
//    fun deleteAccount(onSuccess: () -> Unit, onError: (String) -> Unit) {
//        viewModelScope.launch {
//            try {
//                accountService.deleteAccount()
//                onSuccess()
//
//            }catch (e:Exception){
//                val errorMessage = if (e.message?.contains("requires recent login") == true) {
//                    "لأسباب أمنية، يجب عليك تسجيل الدخول مرة أخرى قبل حذف الحساب."
//                } else {
//                    e.message ?: "هناك مشكلة في حذف الحساب"
//                }
//                onError(errorMessage)
//            }
//        }
//    }
//
//
//
//}