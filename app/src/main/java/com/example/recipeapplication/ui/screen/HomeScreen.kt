package com.example.recipeapplication.ui.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipeapplication.Data.User
import com.example.recipeapplication.ViewModels.AccountUiState
import com.example.recipeapplication.ViewModels.AppViewModelProvider
import com.example.recipeapplication.ViewModels.StoreViewModel
import com.example.recipeapplication.ui.composables.homeTools.FieldSearch
import com.example.recipeapplication.ui.composables.homeTools.ListFilterRecipe
import com.example.recipeapplication.ui.composables.homeTools.ListRecipe
import com.example.recipeapplication.ui.composables.homeTools.TopBarApp


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    ProfileonClick: () -> Unit,
    user: User,
    viewModel: StoreViewModel = viewModel(factory = AppViewModelProvider.Factory),
){
//    LaunchedEffect(Unit) {
//        user.userData()
//    }
//    val userr = user.userState
//
//
//    // إذا كانت البيانات لم تصل بعد، نعرض Loading
//    if (userr == null) {
//        Loading() // يمكن استبدالها ProgressBar أو أي تصميم Loading
//        return
//    }

    Scaffold(
        containerColor =Color(0xFF202020) ,
        topBar = { TopBarApp(
            onClick= ProfileonClick,
            user = user
        ) },
        bottomBar = { //BottomBar()
                    },
        modifier = modifier.fillMaxSize()

    ) {
        Column (
            modifier = modifier.padding(top = 55.dp).fillMaxHeight()
                .background(color = Color.Transparent
            ),

        ){
//
//            Text("What Do You Want To\n Cook Today?",
//                color = Color.White,
//                fontWeight = FontWeight.Bold,
//                fontSize = 20.sp,
//                modifier =  modifier.padding(0.dp).align(alignment = Alignment.Start)
//            )
            FieldSearch( modifier = modifier
                .padding(top = 42.dp, bottom = 16.dp))





            ListFilterRecipe(modifier = modifier.padding( bottom = 15.dp))

            Button(onClick = {viewModel.refreshAllRecipes()},
                modifier = Modifier
                    .padding(start = 19.dp)
                    .border(
                        width = 4.dp,
                        color = Color(0xFFF67007),
                        shape = RoundedCornerShape(40.dp)
                    ),

                colors = ButtonDefaults.buttonColors(
                    containerColor =Color(0xFFFD7600)
                ),
                shape = RoundedCornerShape(40.dp)

            ) {
                Text("",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold)
            }


            Text("الوصفات",
                fontSize = 20.sp,
                modifier = modifier

                    .align(alignment = Alignment.End),
                fontWeight = FontWeight.Bold,
                color = Color.White,
                // lineHeight = 40.sp
            )


            ListRecipe(
                modifier = modifier.padding(top = 12.dp),
                onClick = onClick,
                //userName = userr.userName,

               // name = "اسم الوصفة",
            )

        }

    }
}

@Preview(showBackground = false)
@Composable
fun HomeScreenv(){
   // HomeScreen()
}