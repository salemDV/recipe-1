package com.example.recipeapplication.ui.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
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
import com.example.recipeapplication.ViewModels.AccountViewModel
import com.example.recipeapplication.ViewModels.AppViewModelProvider
import com.example.recipeapplication.ui.composables.profileTools.AddRecipeFAB
import com.example.recipeapplication.ui.composables.profileTools.FollowrsNumBar
import com.example.recipeapplication.ui.composables.profileTools.MyRecipe
import com.example.recipeapplication.ui.composables.profileTools.ProfileImage
import com.example.recipeapplication.ui.composables.profileTools.TopBar

@Composable
fun  ProfileScreen (
    AddonClick: () -> Unit,
    onClick: () -> Unit,
    onDleteAccountClick: () -> Unit,
    user: User,
    viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory),
                    ){
    //خلها اشوف اذا حستخدمها بعدين
//    val user = viewModel.userState
//    LaunchedEffect(Unit){
//        viewModel.userData()
//    }

    Scaffold(
        topBar = { TopBar() },
        floatingActionButton={
            AddRecipeFAB( onClick = AddonClick)
        },
        containerColor =Color(0xFF202020)
    ) {innerPadding ->

        Column(horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(innerPadding)
            ){


            ProfileImage(
                user = user
            )
            Button(onClick = {viewModel.deleteAccount(onSuccess = onDleteAccountClick, {})},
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
                Text("deleteAccount",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold)
            }

            Button(onClick = {viewModel.signOut(onSuccess = onClick, {})},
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
                Text("signOut",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold)
            }

            FollowrsNumBar()
            MyRecipe({},
                user = user
                )
        }
    }
    
}

@Preview(showBackground = false)
@Composable
fun ProfileScreenPreview(){
  //  ProfileScreen({})
}