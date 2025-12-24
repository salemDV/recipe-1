package com.example.recipeapplication.ui.composables.addRecipeTools

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.recipeapplication.R
import com.example.recipeapplication.ui.composables.detailsTools.CardS
import com.example.recipeapplication.ui.composables.homeTools.Field

@Composable
fun AddField(
    nameField: String ,
    modifier: Modifier = Modifier,
    text: String,
    onValueChange: (String) -> Unit

    ) {

    //var ontext by remember { mutableStateOf("") }
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

        TextField(
            value = text,
            onValueChange =  onValueChange,
            placeholder = {
                Text(
                    nameField,
                    color =  Color(0xFF666666)
                )
            },

            //   singleLine = false,
            modifier = modifier
                .fillMaxWidth().padding(3.dp)
                .border(
                    width = 2.dp,
                    color = Color(0xFF878787),
                    shape = RoundedCornerShape(30.dp)

                ),


            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                // لون الحقل بعد التركيز علية
                focusedContainerColor = Color(0x416C6C6C),
                //لون الحقل قبل التركيز علية
                unfocusedContainerColor = Color.Transparent

            ),
            shape = RoundedCornerShape(20.dp),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),

            )

    }


}

@Preview()
@Composable
fun AddFieldPreview(){
    AddField(modifier = Modifier,
        nameField = "اسم الوصفه",
        text = "",
        onValueChange = {}
        )


}
@Preview()
@Composable
fun AddFieldPrevie(){
    AddField(modifier = Modifier.height(120.dp),
        nameField = "اخبرنا عن الوصفة ",
                text = "",
        onValueChange = {})

}

//
//@Composable
//fun AddIngrebientAndStpsField(
//    nameField: String="",
//    @DrawableRes imageResId: Int,
//    modifier: Modifier = Modifier
//) {
//    // ✅ بدل ما نحفظ نص واحد، نحفظ قائمة من الحقول
//    val ingredients = remember { mutableStateListOf("") }
//
//    Column(
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = modifier.fillMaxWidth()
//    ) {
//
//        // ✅ نعرض كل الحقول الموجودة في القائمة
//        ingredients.forEachIndexed { index, textValue ->
//
//            Row(
//                modifier = modifier
//                    .fillMaxWidth()
//                    .padding(vertical = 8.dp),
//                verticalAlignment = Alignment.CenterVertically,
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
//
//                // 🟧 كارد الصورة (إضافة صورة للمكون)
//                Card(
//                    onClick = {},
//                    shape = RoundedCornerShape(18.dp),
//                    modifier = modifier
//                        .border(
//                            width = 2.dp,
//                            color = Color(0xFF878787),
//                            shape = RoundedCornerShape(18.dp)
//                        )
//                        .size(60.dp),
//                    colors = CardDefaults.cardColors(Color(0xFF202020))
//                ) {
//                    Column(
//                        verticalArrangement = Arrangement.Center,
//                        horizontalAlignment = Alignment.CenterHorizontally,
//                        modifier = modifier.fillMaxWidth()
//                    ) {
//                        if (imageResId != 0) {
//                            Image(
//                                painter = painterResource(imageResId),
//                                contentDescription = "",
//                                modifier = modifier.fillMaxSize(),
//                                contentScale = ContentScale.Crop
//                            )
//                        } else {
//                            Icon(
//                                imageVector = Icons.Default.AddCircle,
//                                contentDescription = "",
//                                tint = Color(0xFFFD7600),
//                                modifier = modifier
//                                    .offset(y = 15.dp)
//                                    .size(30.dp)
//                            )
//                        }
//                    }
//                }
//
//                // 🟩 حقل إدخال اسم المكون
//                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
//                    TextField(
//                        value = textValue,
//                        onValueChange = { ingredients[index] = it },
//                        placeholder = {
//                            Text(
//                                nameField,
//                                color = Color(0xFF666666)
//                            )
//                        },
//                        modifier = modifier
//                            .weight(1f)
//                            .padding(horizontal = 8.dp)
//                            .border(
//                                width = 2.dp,
//                                color = Color(0xFF878787),
//                                shape = RoundedCornerShape(20.dp)
//                            ),
//                        colors = TextFieldDefaults.colors(
//                            focusedIndicatorColor = Color.Transparent,
//                            unfocusedIndicatorColor = Color.Transparent,
//                  //          focusedContainerColor = Color(0x416C6C6C),
//                            unfocusedContainerColor = Color.Transparent
//                        ),
//                        shape = RoundedCornerShape(20.dp)
//                    )
//                }
//
//                // 🟦 رقم تسلسلي صغير للمكون
//                CardS(
//                    modifier = Modifier.padding(8.dp),
//                    Nam = index + 1
//                )
//            }
//        }
//
//        // 🟡 زر الإضافة — يضيف حقل جديد للقائمة
//        Button(
//            onClick = { ingredients.add("") },
//            modifier = Modifier
//                .padding(19.dp) .border(
//                    width = 2.dp,
//                    color = Color(0xFFFD7600),
//                    shape = RoundedCornerShape(40.dp)
//                ),
//              //  .height(40.dp),
//            colors = ButtonDefaults.buttonColors(
//                containerColor = Color(0xFF2A2A2A)
//            )
//        ) {
//            Column (verticalArrangement = Arrangement.Center,
//                horizontalAlignment = Alignment.CenterHorizontally){
//                Icon(
//                imageVector = Icons.Default.AddCircle,
//                contentDescription = "",
//                tint = Color(0xFFFD7600),
//                modifier = modifier.size(30.dp)
//            )
//                Text(
//                    "إضافة مكون",
//                    color = Color.White,
//                    modifier = Modifier.padding(start = 8.dp)
//                ) }
//
//        }
//    }
//}
//
////@Composable
////fun AddIngrebientField(
////    nameIngrebientField: String,
////    @DrawableRes imageResId: Int,
////    modifier: Modifier = Modifier
////) {
////    val text = remember { mutableStateOf("") }
////    Column(
////        verticalArrangement = Arrangement.Center,
////        horizontalAlignment = Alignment.CenterHorizontally,
////        modifier = modifier
////    ) {
////
////
////
////    Row(
////        modifier = modifier.fillMaxWidth(),
////        verticalAlignment = Alignment.CenterVertically,
////        horizontalArrangement = Arrangement.SpaceBetween
////    ) {
////
////
////        Card(
////            onClick = {},
////            shape = RoundedCornerShape(18.dp),
////            modifier = modifier
////                .border(
////                    width = 2.dp,
////                    color = Color(0xFF878787),
////                    shape = RoundedCornerShape(18.dp),
////
////                    )
////                .size(60.dp),
////            colors = CardDefaults.cardColors(
////                Color(0xFF202020)
////            )
////
////        ) {
////
////            Column(
////                verticalArrangement = Arrangement.Center,
////                horizontalAlignment = Alignment.CenterHorizontally,
////                modifier = modifier.fillMaxWidth()
////            ) {
////                if (imageResId == 0) {
////                    Image(
////                        painter = painterResource(imageResId),
////                        //painterResource(id = R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),
////                        contentDescription = "",
////                        modifier = modifier,
////                        contentScale = ContentScale.Crop
////                    )
////
////                } else {
////                    Icon(
////                        imageVector = Icons.Default.AddCircle,
////                        contentDescription = "",
////                        tint = Color(0xFFFD7600),
////                        // contentScale = ContentScale.Crop,
////                        modifier = modifier
////                            .offset(y = (15).dp)
////                            .size(30.dp)
////                    )
////                }
////            }
////
////
////        }
////
////
////        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
////            TextField(
////                value = text.value,
////                onValueChange = { text.value = it },
////                placeholder = {
////                    Text(
////                        nameIngrebientField,
////                        color = Color(0xFF666666)
////                    )
////                },
////                modifier = modifier
////                    //.fillMaxWidth()
////                    .padding(3.dp)
////                    .border(
////                        width = 2.dp,
////                        color = Color(0xFF878787),
////                        shape = RoundedCornerShape(20.dp)
////
////                    ),
////                colors = TextFieldDefaults.colors(
////                    focusedIndicatorColor = Color.Transparent,
////                    unfocusedIndicatorColor = Color.Transparent,
////                    focusedContainerColor = Color(0x416C6C6C),
////                    unfocusedContainerColor = Color.Transparent
////
////                )
////
////
////            )
////        }
////
////        CardS(
////            modifier = Modifier.padding(8.dp),
////            Nam = 1
////        )
////    }
////
////        Button(onClick = {},
////            modifier = Modifier.padding(19.dp)
////                .height(40.dp)
////            ){
////            Icon(
////                imageVector = Icons.Default.AddCircle,
////                contentDescription = "",
////                tint = Color(0xFFFD7600),
////                // contentScale = ContentScale.Crop,
////                modifier = modifier
////                    //.offset(y = (15).dp)
////                    .size(30.dp)
////            )
////        }
////
////
////}
////
////
////}
//
//
//
//
//@Preview(showBackground = false)
//@Composable
//fun AddIngrebientFieldPrevie(){
//
////    AddField(modifier = Modifier,
////        nameField = "المكونات ")
//
//    AddIngrebientAndStpsField(
//        modifier = Modifier,
//        imageResId =  R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500,
//        nameField = "المكونات ")
//
//}
