package com.example.recipeapplication.ui.composables.profileTools

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.example.recipeapplication.Data.User
import com.example.recipeapplication.R
import com.example.recipeapplication.ViewModels.AccountViewModel
import com.example.recipeapplication.ViewModels.AppViewModelProvider

@Composable
fun ProfileImage(
    user: User,
    viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
//    val user = viewModel.userState
//    LaunchedEffect(Unit){
//        viewModel.userData()
//
//    }
//    if (user == null) {
//        Text("Loading...")
//        return
//
//    }


    Row (verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(20.dp)

        ){
        Column(
            horizontalAlignment = Alignment.End,
            ) {
            Text(
                text = user.userName,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.White

            )
                    Text(
                    "@${user.heyuaer}",
                color = Color.Gray

            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        ImageProfile(
            imagProfile = user.image ?: ""

        )

    }

}

@Composable
fun ImageProfile(
    imagProfile:String = ""
){
    Card(
        shape = RoundedCornerShape(300.dp,),
        modifier = Modifier.size(100.dp)
    ) {
//        Icon(
//            imageVector = Icons.Default.Person,
//            contentDescription = "User Icon",
//            tint = Color(0xFFFD7600),
//
//            modifier = Modifier   .background(color = Color.Black).fillMaxSize()
//                // .padding(8.dp)
//                .size(50.dp)
//        )


        AsyncImage(
            model = imagProfile,
            placeholder = painterResource(R.drawable.rectangle),
            error = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )


//        Image(
//            painter =rememberAsyncImagePainter(imagProfile),
//            contentDescription = "Profile Image",
//            modifier = Modifier.fillMaxSize(),
//           // .size(50.dp)
//            contentScale = ContentScale.Crop
//
//        )

    }

}

@Preview(showBackground = false)
@Composable
fun ProfileImagePreview(){
    //ProfileImage()
}