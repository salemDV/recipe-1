package com.example.recipeapplication.ui.screen

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.recipeapplication.Data.User
import com.example.recipeapplication.ViewModels.AccountViewModel
import com.example.recipeapplication.ViewModels.AppViewModelProvider

@Composable
fun  SignUp(
    onClickOK: () -> Unit,
    onLogInClick: () -> Unit,
    onClickimage: (User) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory)

    var userName by remember { mutableStateOf("")}
    var email by remember { mutableStateOf("")}
    var password by remember { mutableStateOf("")}
    var heyuaer by  remember { mutableStateOf("")}


    val context = LocalContext.current
    var selectedImageUriUser by remember { mutableStateOf<Uri?>(null)  }
    val user = User()

    val launcher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.PickVisualMedia()

        ) {uri ->
            if (uri != null) {
                try {
                    context.contentResolver.takePersistableUriPermission(
                        uri,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                }catch (e: SecurityException){
                    e.printStackTrace()
                }
                selectedImageUriUser = uri
             //   onClickimage(user.copy(image = uri.toString()))

            }

        }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
      //  modifier = Modifier .fillMaxHeight().verticalScroll(rememberScrollState())

    ) {
        Text("Sign Up", Modifier.padding(15.dp),
        color = Color.White)

      Card(
          modifier = Modifier.size(100.dp),
          shape = RoundedCornerShape(50.dp),
          colors = CardDefaults.cardColors(
              containerColor = Color.Black
          ),
          onClick = {

          }
      ) {
          Box{

              Icon(imageVector = Icons.Default.Person ,contentDescription = "",
                  tint = Color.White,
                  modifier = modifier.padding().size(100.dp).clickable {
                      launcher.launch(
                          PickVisualMediaRequest(
                              ActivityResultContracts.PickVisualMedia.ImageAndVideo
                          )

                      )
                  }
              )
              Icon(imageVector = Icons.Default.Create ,contentDescription = "",
              tint  = Color(0xFFF67007),
              modifier = modifier.padding().size(50.dp)
              )

              selectedImageUriUser?.let {uri ->
                 // onClickImage(recipe.copy(image = uri.toString()))
                  Image(
                      painter =rememberAsyncImagePainter(uri),
                      //painterResource(id = R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),
                      contentDescription = "",
                      modifier = modifier.fillMaxSize(),
                      contentScale = ContentScale.Crop
                  )}
          }

      }
        Text("صورة الملف الشخصي",
            modifier = Modifier.padding(10.dp),
            color = Color.White
        )






        Fieldl (
            nameField ="الاسم" ,
            valueText = userName,
            onTextChange = { userName = it},

            )
        Fieldl (
            nameField = "اسم المستخدم",
            valueText =heyuaer,
            onTextChange = { heyuaer = it},

            )
        Fieldl (
            nameField = "البريد الاكتروني",
            valueText = email,
            onTextChange = { email = it},

            )

        Fieldlpassword (
            nameField = "كلمة المرور",
            valueText =  password,
            onTextChange = { password = it},

            )
        Text("تسجيل الدخول",
            modifier = modifier.clickable{onLogInClick()}.padding(bottom = 20.dp, top = 10.dp),
            color = Color.White
        )

        Row(){

// اعتقد اني ماحتاج هذه الزر
//            Button(onClick = {},
//                modifier = Modifier
//                    .padding(end = 19.dp)
//                    .border(
//                        width = 2.dp,
//                        color = Color(0xFFF67007),
//                        shape = RoundedCornerShape(40.dp)
//                    ),
//                //  .height(40.dp),
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Color(0xFF2A2A2A)
//                )
//
//            ) {
//                Text("الغاء",
//                    fontSize = 17.sp,
//                    fontWeight = FontWeight.Bold)
//            }

            Button(onClick = {
                val image = selectedImageUriUser?.toString()
                val user= User(userName = userName, email = email,
                   password = password, heyuaer = heyuaer,
                    image = image
                    )


//                if (viewModel.email.isEmpty() && viewModel.password.isEmpty() && viewModel.userName.isEmpty()){
//                    viewModel.message="إملء جميع الحقول"
//                }else{
                    viewModel.signUp(onSuccess = {onClickOK()}, {},user)

//                }

             },
                modifier = Modifier.fillMaxWidth()
//                    .padding(start = 19.dp)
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
                Text("إنشاء الحساب",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold)
            }



        }

        Text(viewModel.message,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(top = 10.dp)

        )

    }

}
@Preview(showBackground = false)
@Composable
fun  SignInPreview(){
    SignUp({},{})
}





 @Composable
 fun adds(
     onClickimage: (User) -> Unit,
 ){
     val context = LocalContext.current
     var selectedImageUriUser by remember { mutableStateOf<Uri?>(null)  }
     val user = User()

     val launcher =
         rememberLauncherForActivityResult(
         contract = ActivityResultContracts.PickVisualMedia()

     ) {uri ->
         if (uri != null) {
             try {
                 context.contentResolver.takePersistableUriPermission(
                     uri,
                     Intent.FLAG_GRANT_READ_URI_PERMISSION
                 )
             }catch (e: SecurityException){
                 e.printStackTrace()
             }
             selectedImageUriUser = uri
          //   onClickimage(user.copy(image = uri.toString()))

         }

     }

 }