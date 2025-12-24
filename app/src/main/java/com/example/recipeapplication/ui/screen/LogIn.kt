package com.example.recipeapplication.ui.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipeapplication.ViewModels.AccountViewModel
import com.example.recipeapplication.ViewModels.AppViewModelProvider


@Composable
fun  LogIn(
    onClickIn: () -> Unit,
    onSignUpClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
//    var name by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var message by remember { mutableStateOf("") }

 Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .verticalScroll(rememberScrollState())

 ) {

     Icon(imageVector = Icons.Default.Person ,contentDescription = "",
         tint = Color(
             0xFFF87107,

             ),

         modifier = modifier
             .padding()
             .size(100.dp)
     )
     Text("Log In", Modifier.padding(5.dp),
         color = Color.White)

// اعتقد اني ما اجتاج اسم مستخدم في حالة تسجيل الدخول
//     Fieldl (
//         nameField = "اسم المستخدم",
//         valueText = viewModel.userName,
//         onTextChange = {  viewModel.userName = it},
//
//         )

     Fieldl (
         nameField = "البريد الاكتروني",
         valueText = viewModel.email,
         onTextChange = { viewModel.email = it},

         )

     Fieldlpassword  (
         nameField = "كلمة المرور",
         valueText = viewModel.password,
         onTextChange = { viewModel.password = it},

         )
     Text("انشاء حساب جديد",
         modifier = modifier
             .clickable { onSignUpClick() }
             .padding(bottom = 20.dp, top = 10.dp),
         color = Color.White
         )

     Row(){
//اعتقد انني مااحتاج هذا الزر في شاشة تسحيل الدخول

//         Button(onClick = {},
//             modifier = Modifier
//                 .padding(end = 19.dp)
//                 .border(
//                     width = 2.dp,
//                     color = Color(0xFFF67007),
//                     shape = RoundedCornerShape(40.dp)
//                 ),
//             //  .height(40.dp),
//             colors = ButtonDefaults.buttonColors(
//                 containerColor = Color(0xFF2A2A2A)
//             )
//
//             ) {
//             Text("الغاء")
//         }

         Button(onClick = {
             if (viewModel.email.isEmpty() && viewModel.password.isEmpty() ) {
                 viewModel.message="إملء جميع الحقول"
             }
             else {
                 viewModel.signIn( onClickIn,{})
             }





                          },
             modifier = Modifier
                 .fillMaxWidth()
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
             Text("تسجيل الدخول",
                 fontSize = 17.sp,
                 fontWeight = FontWeight.Bold

             )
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

@Composable
fun  Fieldlpassword (modifier: Modifier= Modifier,
             nameField:String,
             valueText:String,
             onTextChange: (String) -> Unit


) {

    Column (horizontalAlignment = Alignment.End,
        modifier = modifier.padding(bottom = 8.dp)


    ){

//        Text(nameField,
//            color = Color.Gray,
//            modifier = modifier.padding(end = 20.dp)
//        )
        TextField(
            value = valueText,
            onValueChange = { change ->
                onTextChange(change)
            },


            placeholder = {
                Text(
                    " ...${nameField}",
                    color = Color.Gray,
                ) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .border(
                    width = 2.dp,
                    color = Color(0xFFF67007),
                    shape = RoundedCornerShape(20.dp)

                ),
            // 🔑 1. إخفاء النص واستبداله بنجوم
            visualTransformation = PasswordVisualTransformation(),

//                    .padding(horizontal = 16.dp)
            colors = TextFieldDefaults.colors(
                cursorColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                // لون الحقل بعد التركيز علية
                focusedContainerColor = Color(0x7CFCFCFC),
                //لون الحقل قبل التركيز علية
                unfocusedContainerColor = Color.White

            ),
            shape = RoundedCornerShape(20.dp)
        )

    }



}



@Composable
fun  Fieldl (modifier: Modifier= Modifier,
             nameField:String,
             valueText:String,
             onTextChange: (String) -> Unit


             ) {
    val focusManager = LocalFocusManager.current

    Column (horizontalAlignment = Alignment.End,
        modifier = modifier.padding(bottom = 8.dp)

        ){

//Text(nameField,
//  color = Color.Gray,
//    modifier = modifier.padding(end = 20.dp)
//    )
        TextField(
            value = valueText,
            onValueChange =  {Change-> onTextChange(Change)} ,

            placeholder = {
                Text(
                    " ...${nameField}",
                    color = Color.Gray,
                ) },


            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .border(
                    width = 2.dp,
                    color = Color(0xFFF67007),
                    shape = RoundedCornerShape(20.dp)

                ),


//                    .padding(horizontal = 16.dp)
            colors = TextFieldDefaults.colors(
                cursorColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                // لون الحقل بعد التركيز علية
                focusedContainerColor = Color(0x7CFCFCFC),
                //لون الحقل قبل التركيز علية
                unfocusedContainerColor =Color.White

            ),
            shape = RoundedCornerShape(20.dp),
           // keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),

//            keyboardActions = KeyboardActions(
//                onNext = {
//                    // انقل التركيز إلى الحقل التالي
//                    focusManager.moveFocus(FocusDirection.Next)
//                }
//            )
        )

    }



}

@Preview(showBackground = false)
@Composable
fun  LogInPreview(){
    LogIn({},{})
}


//@Composable
//fun  SignUp(
//onClickOK: () -> Unit ,
//onLogInClick: () -> Unit ,
//modifier: Modifier = Modifier
//) {
//    var name by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//
//    Column(horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        Icon(imageVector = Icons.Default.Person ,contentDescription = "",
//            tint = Color(0xFFF87107),
//
//            modifier = modifier.padding().size(100.dp)
//        )
//
//
//        Fieldl (
//            nameField = "اسم المستخدم",
//            valueText = name,
//            onTextChange = { name = it},
//
//            )
//
//        Fieldl (
//            nameField = "البريد الاكتروني",
//            valueText = email,
//            onTextChange = { email = it},
//
//            )
//
//        Fieldl (
//            nameField = "كلمة المرور",
//            valueText = password,
//            onTextChange = { password = it},
//
//            )
//        Text("تسجيل الدخول",
//            modifier = modifier.clickable{onLogInClick}.padding(bottom = 20.dp, top = 10.dp),
//            color = Color.White
//        )
//
//        Row(){
//
//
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
//
//            Button(onClick = {onClickOK},
//                modifier = Modifier
//                    .padding(start = 19.dp)
//                    .border(
//                        width = 4.dp,
//                        color = Color(0xFFF67007),
//                        shape = RoundedCornerShape(40.dp)
//                    ),
//
//                colors = ButtonDefaults.buttonColors(
//                    containerColor =Color(0xFFFD7600)
//                ),
//                shape = RoundedCornerShape(40.dp)
//
//            ) {
//                Text("تم",
//                    fontSize = 17.sp,
//                    fontWeight = FontWeight.Bold)
//            }
//
//
//
//        }
//
//
//    }
//
//}
//@Preview(showBackground = false)
//@Composable
//fun  SignInPreview(){
//    SignUp({},{})
//}