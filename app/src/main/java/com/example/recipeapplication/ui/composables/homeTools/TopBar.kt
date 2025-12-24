package com.example.recipeapplication.ui.composables.homeTools

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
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
import com.example.recipeapplication.ui.composables.LoadingEndError.Loading

@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun TopBarApp(
//    onClick: () -> Unit,
//
//    viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory)
//
//){
//
//    val user = viewModel.userState
//    LaunchedEffect(Unit) {
//        viewModel.userData()
//    }
//
//    if (user == null) {
//        Loading()
////        Text("Loading...",
////            modifier = Modifier.padding(top = 50.dp),
////            color = Color.White
////            )
//        return
//    }
//
//    CenterAlignedTopAppBar(
//        colors = TopAppBarDefaults.largeTopAppBarColors(
//            containerColor = Color.Transparent,
//            titleContentColor = Color.White
//        ),
//        title = {
//            Row(
//                horizontalArrangement = Arrangement.SpaceBetween,
//                verticalAlignment = Alignment.CenterVertically,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(
////                        top = 30.dp,
////                        bottom = 13.dp
//                    )
//                    .padding(horizontal = 8.dp)
//                    .background(Color.Transparent)
//            ) {
//
//
//
//                // ✅ أيقونة الإشعار داخل كرت
//        Card(
//            modifier = Modifier
//                .padding(8.dp)
//                .align(Alignment.Top),
//            shape = RoundedCornerShape(7.dp),
//            colors = CardDefaults.cardColors(Color(0xD7181818))
//        ) {
//            IconButton(onClick = {}, modifier = Modifier.size(30.dp)) {
//                Icon(
//                    imageVector = Icons.Default.Notifications,
//                    contentDescription = "",
//                    tint = Color(0xFFFD7600),
//                    modifier = Modifier.size(17.dp)
//                )
//            }
//        }
//
//                // ✅ Row للصورة + النص
//                Row(verticalAlignment = Alignment.CenterVertically) {
//
//
//                    // النصوص بجانب الصورة
//                    Column(
//                        modifier = Modifier,
//                        verticalArrangement = Arrangement.Top
//                    ) {
////                        Text(
////                            text = "أهلا وسهلا",
////                            fontSize = 10.sp,
////                            color = Color.Gray,
////                          //  modifier = Modifier.offset(x= (23.dp))
////                        )
//                        Text(
//                            text =  user.userName,
//                            fontSize = 15.sp,
//                            fontWeight = FontWeight.Bold,
//                            style = MaterialTheme.typography.labelMedium,
//                            color = Color.White,
//                            modifier = Modifier.padding( 16.dp)
//                        )
//                    }
//                    // الصورة داخل كرت دائري
//                    Card(
//                        modifier = Modifier
//                            .size(45.dp)
//                            .padding()
//                            .background(Color.Transparent)
//                            ,
//                        shape = RoundedCornerShape(50),
//                        colors = CardDefaults.cardColors(Color.Black),
//
//                                onClick = onClick
//
//                        ) {
//                        Icon(imageVector = Icons.Default.Person ,contentDescription = "",
//                            tint = Color(0xFFFD7600),
//
//                            modifier = Modifier
//                                .padding()
//                                .size(50.dp)
//                        )
////                        Image(
////                            painter = painterResource(id = R.drawable.rectangle),
////                            contentDescription = "",
////                            contentScale = ContentScale.Crop,
////
////                            )
//                    }
//
//                }
//
//
//            }
//        }
//    )
//}

@Composable
fun TopBarApp(
    user: User,
    onClick: () -> Unit,
    viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    // نستخدم delegation لمراقبة State القابل للملاحظة

    // نطلق تحميل البيانات مرة واحدة عند بدء Composable
//    LaunchedEffect(Unit) {
//        viewModel.userData()
//    }
//    val user = viewModel.userState
//
//    // إذا كانت البيانات لم تصل بعد، نعرض Loading
//    if (user == null) {
//        Loading() // يمكن استبدالها ProgressBar أو أي تصميم Loading
//        return
//    }

    // بعد وصول البيانات، نصنع TopBar
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.largeTopAppBarColors(
            containerColor = Color.Transparent,
            titleContentColor = Color.White
        ),
        title = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                // أيقونة الإشعارات
                Card(
                    modifier = Modifier.padding(8.dp),
                    shape = RoundedCornerShape(7.dp),
                    colors = CardDefaults.cardColors(Color(0xD7181818))
                ) {
                    IconButton(onClick = {}, modifier = Modifier.size(30.dp)) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = Color(0xFFFD7600),
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }

                // النصوص والصورة بجانب بعضها
                Row(verticalAlignment = Alignment.CenterVertically) {

                    Column(verticalArrangement = Arrangement.Top) {
                        Text(
                            text = user.userName,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(16.dp)
                        )
                    }

                    // أيقونة أو صورة المستخدم
                    Card(
                        modifier = Modifier
                            .size(45.dp)
                            .background(Color.Transparent),
                        shape = RoundedCornerShape(50),
                        colors = CardDefaults.cardColors(Color.Black),
                        onClick = onClick
                    ) {
                        AsyncImage(
                            model = user.image,
                            placeholder = painterResource(R.drawable.rectangle),
                            error = painterResource(R.drawable.ic_launcher_foreground),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )


//                        Image(
//                            painter =rememberAsyncImagePainter(user.image),
//                            contentDescription = "Profile Image",
//                            modifier = Modifier.fillMaxSize(),
//                            // .size(50.dp)
//                            contentScale = ContentScale.Crop
//
//                        )
//                        Icon(
//                            imageVector = Icons.Default.Person,
//                            contentDescription = "User Icon",
//                            tint = Color(0xFFFD7600),
//                            modifier = Modifier
//                                .padding(8.dp)
//                                .size(30.dp)
//                        )
                    }
                }
            }
        }
    )
}


 @Preview(showBackground = false)
@Composable
 fun PreviewP(){
     //TopBarApp({})
   // Profile(onClikNotifications = {}, onClikProfile = {})
 }
