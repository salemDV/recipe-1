package com.example.recipeapplication

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.recipeapplication.ViewModels.AccountViewModel
import com.example.recipeapplication.ViewModels.AppViewModelProvider
import com.example.recipeapplication.ViewModels.StoreViewModel
import com.example.recipeapplication.ui.composables.LoadingEndError.Loading
import com.example.recipeapplication.ui.composables.homeTools.BottomBar
import com.example.recipeapplication.ui.composables.homeTools.BottomTab
import com.example.recipeapplication.ui.screen.AddRecipeScreen
import com.example.recipeapplication.ui.screen.HomeScreen
import com.example.recipeapplication.ui.screen.LogIn
import com.example.recipeapplication.ui.screen.ProfileScreen
import com.example.recipeapplication.ui.screen.SaveRecipe
import com.example.recipeapplication.ui.screen.ScreenDetailsRecipe
import com.example.recipeapplication.ui.screen.SignUp
import com.example.recipeapplication.ui.screen.searchIs



//@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
//@Composable
//fun RecipeApp(
//    navController: NavHostController = rememberNavController(),
//    viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory),
//    modifier: Modifier = Modifier
//) {
//    val userState = viewModel.userState
//    val userId = viewModel.currentUserId
//
//    LaunchedEffect(userId) {
//        viewModel.refreshUser()
//    }
//    // الحالة الحقيقية للمستخدم
//  //  val userState = viewModel.userState
//
//    // تحديث المستخدم عند تسجيل الدخول / الخروج
//    LaunchedEffect(viewModel.accountService.currentUserId) {
//        viewModel.refreshUser()
//    }
//
//    NavHost(
//        navController = navController,
//        startDestination = if (userState == null) "LogIn" else BottomTab.Home.name,
//        modifier = modifier.fillMaxSize()
//    ) {
//
//        /* ================= LOGIN ================= */
//
//        composable("LogIn") {
//            LogIn(
//                onClickIn = {
//                    navController.navigate(BottomTab.Home.name) {
//                        popUpTo(0) { inclusive = true }
//                        launchSingleTop = true
//                    }
//                },
//                onSignUpClick = {
//                    navController.navigate("SignUp")
//                }
//            )
//        }
//
//        composable("SignUp") {
//            SignUp(
//                onClickOK = {
//                    navController.navigate(BottomTab.Home.name) {
//                        popUpTo(0) { inclusive = true }
//                        launchSingleTop = true
//                    }
//                },
//                onLogInClick = {
//                    navController.navigate("LogIn") {
//                        popUpTo(0) { inclusive = true }
//                    }
//                }
//            )
//        }
//
//        /* ================= HOME ================= */
//
//        composable(BottomTab.Home.name) {
//            Scaffold(
//                bottomBar = {
//                    BottomBar(
//                        selectedTab = BottomTab.Home,
//                        onTabSelected = { tab ->
//                            navController.navigate(tab.name) {
//                                launchSingleTop = true
//                                restoreState = true
//                            }
//                        }
//                    )
//                }
//            ) {
//                userState?.let { user ->
//                    HomeScreen(
//                        user = user,
//                        onClick = {
//                            navController.navigate("DetailsRecipe")
//                        },
//                        ProfileonClick = {
//                            navController.navigate("Profile")
//                        }
//                    )
//                } ?: Loading()
//            }
//        }
//
//        /* ================= BOOKMARK ================= */
//
//        composable(BottomTab.Bookmark.name) {
//            Scaffold(
//                bottomBar = {
//                    BottomBar(
//                        selectedTab = BottomTab.Bookmark,
//                        onTabSelected = { tab ->
//                            navController.navigate(tab.name) {
//                                launchSingleTop = true
//                                restoreState = true
//                            }
//                        }
//                    )
//                }
//            ) {
//                SaveRecipe(
//                    onClick = {
//                        navController.navigate("DetailsRecipe")
//                    }
//                )
//            }
//        }
//
//        /* ================= GROCERY ================= */
//
//        composable(BottomTab.Grocery.name) {
//            Scaffold(
//                bottomBar = {
//                    BottomBar(
//                        selectedTab = BottomTab.Grocery,
//                        onTabSelected = { tab ->
//                            navController.navigate(tab.name) {
//                                launchSingleTop = true
//                                restoreState = true
//                            }
//                        }
//                    )
//                }
//            ) {
//                searchIs()
//            }
//        }
//
//        /* ================= DETAILS ================= */
//
//        composable("DetailsRecipe") {
//            ScreenDetailsRecipe()
//        }
//
//        /* ================= PROFILE ================= */
//
//        composable("Profile") {
//            userState?.let { user ->
//                ProfileScreen(
//                    user = user,
//                    AddonClick = {
//                        navController.navigate("AddRecipeScreen")
//                    },
//                    onClick = {
//                        // تسجيل الخروج
//                        viewModel.accountService.signOut()
//
//                        navController.navigate("LogIn") {
//                            popUpTo(0) { inclusive = true }
//                            launchSingleTop = true
//                        }
//                    },
//                    onDleteAccountClick = {
//                        viewModel.accountService.deleteAccount()
//
//                        navController.navigate("LogIn") {
//                            popUpTo(0) { inclusive = true }
//                            launchSingleTop = true
//                        }
//                    }
//                )
//            } ?: Loading()
//        }
//
//        /* ================= ADD RECIPE ================= */
//
//        composable("AddRecipeScreen") {
//            AddRecipeScreen(
//                onClickOK = {
//                    navController.navigate(BottomTab.Home.name) {
//                        popUpTo(BottomTab.Home.name) { inclusive = true }
//                        launchSingleTop = true
//                    }
//                }
//            )
//        }
//    }
//}



//@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
//@Composable
//fun RecipeApp(
//    navController: NavHostController = rememberNavController(),
//    startDestination: String = "home",
//    viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory),
//    modifier: Modifier= Modifier
//
//    ) {
//
//
//var selectedTab by rememberSaveable{mutableStateOf(BottomTab.Home)}
//    var BselectedTab by rememberSaveable{mutableStateOf(BottomTab.Bookmark)}
//
//    val navBackStackEntry by navController.currentBackStackEntryAsState()
//    val currentRoute = navBackStackEntry?.destination?.route
//
////    LaunchedEffect(viewModel) {
////        viewModel.refreshUser()
////    }
//    LaunchedEffect(Unit) {
//        viewModel.hasUser()
//    }
//
//    NavHost(
//        navController = navController,
//        startDestination = if (viewModel.isLogIn ) BottomTab.Home.name else "LogIn",
//        modifier=modifier.fillMaxSize()
//
//    ){
//        composable("LogIn"){
//            LogIn(onClickIn = {
//               navController.navigate(BottomTab.Home.name)
//               {
//                   popUpTo("LogIn") { inclusive = true }
//                   launchSingleTop = true
//
//
//               }
//             //   navController.popBackStack()
//            },
//                onSignUpClick = {
//                    navController.navigate("SignUp")
//                    {
//                        popUpTo(navController.graph.startDestinationId)
//                        launchSingleTop = true
//                        restoreState = true
//
//
//                    }
//                }
//            )
//
//        }
//        composable("SignUp"){
//            SignUp(onClickOK = {
//                navController.navigate(BottomTab.Home.name) {
//                    popUpTo(navController.graph.startDestinationId)
//                    launchSingleTop = true
//                    restoreState = true
//                }
//               // navController.popBackStack()
//                               },
//
//                onLogInClick = {
//                navController.navigate("LogIn")
//                {
//                    popUpTo(navController.graph.startDestinationId)
//                    launchSingleTop = true
//                    restoreState = true
//
//
//                }
//            })
//
//        }
//        composable(BottomTab.Home.name) {
//            Scaffold (
//                bottomBar = {
//                      BottomBar(
//                          selectedTab = selectedTab,
//                              //BottomTab.valueOf(currentRoute?: BottomTab.Home.name),
//                          onTabSelected = { tab ->
//                              navController.navigate(tab.name) {
//                                  popUpTo(navController.graph.startDestinationId)
//                                  launchSingleTop = true
//                                  restoreState = true
//                              }
//                          }
//
//
//                      )
//                }
//            ){
//                val userState =viewModel.uiState
//                if(userState != null){
//                    HomeScreen(
//                        onClick = {
//                            navController.navigate("DetailsRecipe")
//                        },
//                        ProfileonClick = {
//                            navController.navigate("Profile") {
//                                popUpTo(navController.graph.startDestinationId)
//                                launchSingleTop = true
//                                restoreState = true
//                            }
//                        },
//                       // user = userState!!,
//                         user = viewModel.userState!!
//                    )
//                }else{
//
//                    Loading()
//                }
//
//            }
//
//        }
//
//
//        composable(BottomTab.Bookmark.name){
//            Scaffold(
//                bottomBar ={
//                    BottomBar(
//                        selectedTab = BselectedTab,
//                            //BottomTab.valueOf(currentRoute?: BottomTab.Bookmark.name),
//                        onTabSelected = { tab ->
//                            navController.navigate(tab.name) {
//                                popUpTo(navController.graph.startDestinationId)
//                                launchSingleTop = true
//                                restoreState = true
//
//                            }
//                        }
//
//                    )
//                }
//            ){
//
//                SaveRecipe(
//                    onClick = {
//                        navController.navigate("DetailsRecipe")
//                    }
//                )
//
//            }
//
//        }
//
//        composable(BottomTab.Grocery.name){
//            Scaffold (
//                bottomBar ={
//                    BottomBar(
//                        selectedTab = BottomTab.valueOf(currentRoute?: BottomTab.Home.name),
//                        onTabSelected = { tab ->
//                            navController.navigate(tab.name) {
//                                popUpTo(navController.graph.startDestinationId)
//                                launchSingleTop = true
//                                restoreState = true
//                            }
//                        }
//
//                    )
//                }
//            ){
//                searchIs()
//
//            }
//        }
//
//        composable("DetailsRecipe"){
//            ScreenDetailsRecipe()
//
//        }
//
//
//        composable("Profile") {
//            val userState =viewModel.uiState
//            if(userState != null){
//            ProfileScreen(
//                AddonClick = {
//                    navController.navigate("AddRecipeScreen"){
//                        popUpTo(navController.graph.startDestinationId)
//                        launchSingleTop = true
//                        restoreState = true
//                    }
//                },
//                onClick = {
//                    navController.navigate("LogIn"){
////                        popUpTo(navController.graph.startDestinationId)
////                        launchSingleTop = true
////                        restoreState = true
//
//                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
//                        launchSingleTop = true
//                        restoreState = false
//
//                    }
//
//                },
//                onDleteAccountClick = {
//                    navController.navigate("LogIn")
//                    {
//                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
//                        launchSingleTop = true
//                        restoreState = false
//
//
//                    }
//
//                },
//                user = userState.
//            )}else{
//                Loading()
//            }
//        }
//
//        composable("AddRecipeScreen") {
//            AddRecipeScreen(
//                onClickOK = {
//                    navController.navigate(BottomTab.Home.name){
//                        popUpTo(navController.graph.startDestinationId)
//                        launchSingleTop = true
//                        restoreState = true
//                    }
//                }
//            )
//        }
//
//
//
//    }
//}
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun RecipeApp(
    navController: NavHostController = rememberNavController(),
    startDestination: String = "home",
    viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory),
    Store: StoreViewModel = viewModel(factory = AppViewModelProvider.Factory),
    modifier: Modifier= Modifier

) {


    var selectedTab by rememberSaveable{mutableStateOf(BottomTab.Home)}
    var BselectedTab by rememberSaveable{mutableStateOf(BottomTab.Bookmark)}

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

//    LaunchedEffect(viewModel) {
//        viewModel.refreshUser()
//    }
    LaunchedEffect(Unit) {
        viewModel.checkUser()
    }

    NavHost(

        navController = navController,
        startDestination = if (viewModel.checkUser()!= null ) BottomTab.Home.name else "LogIn",
        modifier=modifier.fillMaxSize()

    ){
        composable("LogIn"){
            LogIn(onClickIn = {
                navController.navigate(BottomTab.Home.name)
                {
                    popUpTo("LogIn") { inclusive = true }
                    launchSingleTop = true


                }
                //   navController.popBackStack()
            },
                onSignUpClick = {
                    navController.navigate("SignUp")
                    {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                        restoreState = true


                    }
                }
            )

        }
        composable("SignUp"){
            SignUp(onClickOK = {
                navController.navigate(BottomTab.Home.name) {
                    popUpTo(navController.graph.startDestinationId)
                    launchSingleTop = true
                    restoreState = true
                }
                // navController.popBackStack()
            },

                onLogInClick = {
                    navController.navigate("LogIn")
                    {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                        restoreState = true


                    }
                })

        }
        composable(BottomTab.Home.name) {
            Scaffold (
                bottomBar = {
                    BottomBar(
                        selectedTab = selectedTab,
                        //BottomTab.valueOf(currentRoute?: BottomTab.Home.name),
                        onTabSelected = { tab ->
                            navController.navigate(tab.name) {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                                restoreState = true
                            }
                        }


                    )
                }
            ){
                val userState =viewModel.userState
                if(userState != null){
                    HomeScreen(
                        onClick = {
                            navController.navigate("DetailsRecipe")
                        },
                        ProfileonClick = {
                            navController.navigate("Profile") {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        user = userState,
                        // user = viewModel.userState!!
                    )
                }else{

                    Loading()
                }

            }

        }


        composable(BottomTab.Bookmark.name){
            Scaffold(
                bottomBar ={
                    BottomBar(
                        selectedTab = BselectedTab,
                        //BottomTab.valueOf(currentRoute?: BottomTab.Bookmark.name),
                        onTabSelected = { tab ->
                            navController.navigate(tab.name) {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                                restoreState = true

                            }
                        }

                    )
                }
            ){

                SaveRecipe(
                    onClick = {
                        navController.navigate("DetailsRecipe")
                    }
                )

            }

        }

        composable(BottomTab.Grocery.name){
            Scaffold (
                bottomBar ={
                    BottomBar(
                        selectedTab = BottomTab.valueOf(currentRoute?: BottomTab.Home.name),
                        onTabSelected = { tab ->
                            navController.navigate(tab.name) {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                                restoreState = true
                            }
                        }

                    )
                }
            ){
                searchIs()

            }
        }

        composable("DetailsRecipe"){
            ScreenDetailsRecipe()

        }


        composable("Profile") {
            val userState =viewModel.userState
            if(userState != null){
                ProfileScreen(
                    AddonClick = {

                        navController.navigate("AddRecipeScreen"){
                            popUpTo(navController.graph.startDestinationId)
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onClick = {
                        navController.navigate("LogIn"){
//                        popUpTo(navController.graph.startDestinationId)
//                        launchSingleTop = true
//                        restoreState = true

                            popUpTo(navController.graph.startDestinationId) { inclusive = true }
                            launchSingleTop = true
                            restoreState = false

                        }

                    },
                    onDleteAccountClick = {
                        navController.navigate("LogIn")
                        {
                            popUpTo(navController.graph.startDestinationId) { inclusive = true }
                            launchSingleTop = true
                            restoreState = false


                        }

                    },
                    user = viewModel.userState!!
                )}else{
                Loading()
            }
        }

        composable("AddRecipeScreen") {
            AddRecipeScreen(
                onClickOK = {
                    //Store.refreshAllRecipes()

                    navController.navigate(BottomTab.Home.name){
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }



    }
}