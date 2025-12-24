package com.example.recipeapplication.ui.composables.addRecipeTools

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.recipeapplication.Data.IngredientItem
import com.example.recipeapplication.Data.StepItem
import com.example.recipeapplication.R
import com.example.recipeapplication.ui.composables.detailsTools.CardS


@Composable
fun AddStepsField(
    nameField: String = "",
//    @DrawableRes imageResId: Int = 0,
//    onAddImage: (IngredientItem) -> Unit = {},
    steps: SnapshotStateList<StepItem>,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    //هذا المتغير يعرف اي حقل تم الضغط علية ويعرض في الصورة يعني هذا الحقل اذكي من السابق
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    //عند استخدام هذاالمتغير لحفظ الصورة يحصل كل المكونات ع نفس الصورة
    // وذالك بسبب انه يحسب ان بنعرض الصورة في مكان واحد يعني ينسخها لكل الحفول
//    var images by remember { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            // Handle the selected image URI
            try {
                steps[selectedIndex!!] =
                    steps[selectedIndex!!].copy(image = uri.toString(),
                        // هذا النسخ يسبب انهيار للبرنامح عند اضافة الوصفة
                        // number = selectedIndex!! + 1
                    )
//                context.contentResolver.takePersistableUriPermission(
//                    uri,
//                    Intent.FLAG_GRANT_READ_URI_PERMISSION)

            }catch (e: SecurityException){
                e.printStackTrace()
            }

//            images = uri
            //  onAddImage(IngredientItem(image = images.toString()))
        }

    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        steps.forEachIndexed { index, item ->


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {


                Card(
                    onClick = {
                        selectedIndex = index
                        launcher.launch(
                            PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageAndVideo

                            )
                        )

                    },
                    shape = RoundedCornerShape(18.dp),
                    modifier = modifier
                        .border(
                            width = 2.dp,
                            color = Color(0xFF878787),
                            shape = RoundedCornerShape(18.dp)
                        )
                        .size(60.dp),
                    colors = CardDefaults.cardColors(Color(0xFF202020))
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = modifier.fillMaxWidth()
                    ) {
                        if (item.image != null ) {
                            //images?.let { uri->
                            //  onAddImage(item.copy(image = uri.toString()))
                            AsyncImage(
                                model = item.image,
                                placeholder = painterResource(R.drawable.rectangle),
                                error = painterResource(R.drawable.grocery_24px),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            //  }



//                            Image(
//                                painter = painterResource(item.image),
//                                contentDescription = "",
//                                modifier = modifier.fillMaxSize(),
//                                contentScale = ContentScale.Crop
//                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.AddCircle,
                                contentDescription = "",
                                tint = Color(0xFFFD7600),
                                modifier = modifier
                                    .offset(y = 15.dp)
                                    .size(30.dp)
                            )
                        }
                    }
                }


//                Card(
//                    modifier = Modifier.size(60.dp),
//                    shape = RoundedCornerShape(18.dp),
//                    colors = CardDefaults.cardColors(Color(0xFF202020))
//                ) {
//                    Icon(
//                        Icons.Default.AddCircle,
//                        contentDescription = null,
//                        tint = Color(0xFFFD7600),
//                        modifier = Modifier.padding(12.dp)
//                    )
//                }

                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    TextField(
                        value = item.name,
                        onValueChange = {
                            steps[index] = item.copy(name = it,
                                number = index+1
                            )
                        },
                        placeholder = { Text(nameField) },
                        modifier = modifier
                            .weight(1f)
                            .padding(horizontal = 8.dp)
                            .border(
                                width = 2.dp,
                                color = Color(0xFF878787),
                                shape = RoundedCornerShape(20.dp)
                            ),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            //          focusedContainerColor = Color(0x416C6C6C),
                            unfocusedContainerColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(20.dp),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),


                        )
                }
                CardS(
                    modifier = Modifier.padding(8.dp),
                    Nam = item.number
                )
//                Text(
//                    text = (index + 1).toString(),
//                    color = Color.White
//                )
            }
        }

//        Button(
//            onClick = { ingredients.add(IngredientItem()) },
//            modifier = Modifier.padding(16.dp)
//        ) {
//            Text("إضافة مكون")
//        }


        // 🟡 زر الإضافة — يضيف حقل جديد للقائمة
        Button(
            onClick = { steps.add(StepItem(
                number = steps.size + 1
            )) },
            modifier = Modifier
                .padding(19.dp).border(
                    width = 2.dp,
                    color = Color(0xFFFD7600),
                    shape = RoundedCornerShape(40.dp)
                ),
            //  .height(40.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2A2A2A)
            )
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.AddCircle,
                    contentDescription = "",
                    tint = Color(0xFFFD7600),
                    modifier = modifier.size(30.dp)
                )
                Text(
                    "إضافة خطوة",
                    color = Color.White,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}



@Composable
fun AddIngredientField(
    nameField: String = "",
//    @DrawableRes imageResId: Int = 0,
//    onAddImage: (IngredientItem) -> Unit = {},
    ingredients: SnapshotStateList<IngredientItem>,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    //هذا المتغير يعرف اي حقل تم الضغط علية ويعرض في الصورة يعني هذا الحقل اذكي من السابق
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    //عند استخدام هذاالمتغير لحفظ الصورة يحصل كل المكونات ع نفس الصورة
    // وذالك بسبب انه يحسب ان بنعرض الصورة في مكان واحد يعني ينسخها لكل الحفول
//    var images by remember { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            // Handle the selected image URI
            try {
                ingredients[selectedIndex!!] =
                    ingredients[selectedIndex!!].copy(image = uri.toString(),
                        // هذا النسخ يسبب انهيار للبرنامح عند اضافة الوصفة
                       // number = selectedIndex!! + 1
                        )
//                context.contentResolver.takePersistableUriPermission(
//                    uri,
//                    Intent.FLAG_GRANT_READ_URI_PERMISSION)

            }catch (e: SecurityException){
                e.printStackTrace()
            }

//            images = uri
          //  onAddImage(IngredientItem(image = images.toString()))
        }

    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ingredients.forEachIndexed { index, item ->


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {


                // 🟧 كارد الصورة (إضافة صورة للمكون)
                Card(
                    onClick = {
                        selectedIndex = index
                        launcher.launch(
                            PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageAndVideo

                            )
                        )

                    },
                    shape = RoundedCornerShape(18.dp),
                    modifier = modifier
                        .border(
                            width = 2.dp,
                            color = Color(0xFF878787),
                            shape = RoundedCornerShape(18.dp)
                        )
                        .size(60.dp),
                    colors = CardDefaults.cardColors(Color(0xFF202020))
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = modifier.fillMaxWidth()
                    ) {
                        if (item.image != null ) {
                            //images?.let { uri->
                              //  onAddImage(item.copy(image = uri.toString()))
                                AsyncImage(
                                    model = item.image,
                                    placeholder = painterResource(R.drawable.rectangle),
                                    error = painterResource(R.drawable.grocery_24px),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                          //  }



//                            Image(
//                                painter = painterResource(item.image),
//                                contentDescription = "",
//                                modifier = modifier.fillMaxSize(),
//                                contentScale = ContentScale.Crop
//                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.AddCircle,
                                contentDescription = "",
                                tint = Color(0xFFFD7600),
                                modifier = modifier
                                    .offset(y = 15.dp)
                                    .size(30.dp)
                            )
                        }
                    }
                }


//                Card(
//                    modifier = Modifier.size(60.dp),
//                    shape = RoundedCornerShape(18.dp),
//                    colors = CardDefaults.cardColors(Color(0xFF202020))
//                ) {
//                    Icon(
//                        Icons.Default.AddCircle,
//                        contentDescription = null,
//                        tint = Color(0xFFFD7600),
//                        modifier = Modifier.padding(12.dp)
//                    )
//                }

                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    TextField(
                        value = item.name,
                        onValueChange = {
                            ingredients[index] = item.copy(name = it,
                                number = index+1
                                )
                        },
                        placeholder = { Text(nameField) },
                        modifier = modifier
                            .weight(1f)
                            .padding(horizontal = 8.dp)
                            .border(
                                width = 2.dp,
                                color = Color(0xFF878787),
                                shape = RoundedCornerShape(20.dp)
                            ),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            //          focusedContainerColor = Color(0x416C6C6C),
                            unfocusedContainerColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(20.dp),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),


                        )
                }
                CardS(
                    modifier = Modifier.padding(8.dp),
                    Nam = item.number
                )
//                Text(
//                    text = (index + 1).toString(),
//                    color = Color.White
//                )
            }
        }

//        Button(
//            onClick = { ingredients.add(IngredientItem()) },
//            modifier = Modifier.padding(16.dp)
//        ) {
//            Text("إضافة مكون")
//        }


        // 🟡 زر الإضافة — يضيف حقل جديد للقائمة
        Button(
            onClick = { ingredients.add(IngredientItem(
                number = ingredients.size + 1
            )) },
            modifier = Modifier
                .padding(19.dp).border(
                    width = 2.dp,
                    color = Color(0xFFFD7600),
                    shape = RoundedCornerShape(40.dp)
                ),
            //  .height(40.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2A2A2A)
            )
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.AddCircle,
                    contentDescription = "",
                    tint = Color(0xFFFD7600),
                    modifier = modifier.size(30.dp)
                )
                Text(
                    "إضافة مكون",
                    color = Color.White,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}


//@Composable
//fun AddIngrebientAndStpsField(
//    nameField: String="",
//    @DrawableRes imageResId: Int =0,
//    ingredientItem:IngredientItem,
//    modifier: Modifier = Modifier
//) {
////    // ✅ بدل ما نحفظ نص واحد، نحفظ قائمة من الحقول
////   // val ingredients = remember { mutableStateListOf("") }
////    val ingredients = remember {
////        mutableStateListOf<IngredientItem>()
////    }
//
//    Column(
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = modifier.fillMaxWidth()
//    ) {
//
//        // ✅ نعرض كل الحقول الموجودة في القائمة
//      //  ingredients.forEachIndexed { index, textValue ->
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
//                        value = ingredientItem.name ,
//                        onValueChange = {ingredientItem.name = it} ,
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
//                            //          focusedContainerColor = Color(0x416C6C6C),
//                            unfocusedContainerColor = Color.Transparent
//                        ),
//                        shape = RoundedCornerShape(20.dp)
//                    )
//                }
//
//                // 🟦 رقم تسلسلي صغير للمكون
//                CardS(
//                    modifier = Modifier.padding(8.dp),
//                    Nam = ingredientItem.number + 1
//                )
//            }
//     //   }
//
//        // 🟡 زر الإضافة — يضيف حقل جديد للقائمة
//        Button(
//            onClick = { ingredientItem.add(IngredientItem()) },
//            modifier = Modifier
//                .padding(19.dp) .border(
//                    width = 2.dp,
//                    color = Color(0xFFFD7600),
//                    shape = RoundedCornerShape(40.dp)
//                ),
//            //  .height(40.dp),
//            colors = ButtonDefaults.buttonColors(
//                containerColor = Color(0xFF2A2A2A)
//            )
//        ) {
//            Column (verticalArrangement = Arrangement.Center,
//                horizontalAlignment = Alignment.CenterHorizontally){
//                Icon(
//                    imageVector = Icons.Default.AddCircle,
//                    contentDescription = "",
//                    tint = Color(0xFFFD7600),
//                    modifier = modifier.size(30.dp)
//                )
//                Text(
//                    "إضافة مكون",
//                    color = Color.White,
//                    modifier = Modifier.padding(start = 8.dp)
//                ) }
//
//        }
//    }
//}

//@Composable
//fun AddIngrebientField(
//    nameIngrebientField: String,
//    @DrawableRes imageResId: Int,
//    modifier: Modifier = Modifier
//) {
//    val text = remember { mutableStateOf("") }
//    Column(
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = modifier
//    ) {
//
//
//
//    Row(
//        modifier = modifier.fillMaxWidth(),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.SpaceBetween
//    ) {
//
//
//        Card(
//            onClick = {},
//            shape = RoundedCornerShape(18.dp),
//            modifier = modifier
//                .border(
//                    width = 2.dp,
//                    color = Color(0xFF878787),
//                    shape = RoundedCornerShape(18.dp),
//
//                    )
//                .size(60.dp),
//            colors = CardDefaults.cardColors(
//                Color(0xFF202020)
//            )
//
//        ) {
//
//            Column(
//                verticalArrangement = Arrangement.Center,
//                horizontalAlignment = Alignment.CenterHorizontally,
//                modifier = modifier.fillMaxWidth()
//            ) {
//                if (imageResId == 0) {
//                    Image(
//                        painter = painterResource(imageResId),
//                        //painterResource(id = R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),
//                        contentDescription = "",
//                        modifier = modifier,
//                        contentScale = ContentScale.Crop
//                    )
//
//                } else {
//                    Icon(
//                        imageVector = Icons.Default.AddCircle,
//                        contentDescription = "",
//                        tint = Color(0xFFFD7600),
//                        // contentScale = ContentScale.Crop,
//                        modifier = modifier
//                            .offset(y = (15).dp)
//                            .size(30.dp)
//                    )
//                }
//            }
//
//
//        }
//
//
//        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
//            TextField(
//                value = text.value,
//                onValueChange = { text.value = it },
//                placeholder = {
//                    Text(
//                        nameIngrebientField,
//                        color = Color(0xFF666666)
//                    )
//                },
//                modifier = modifier
//                    //.fillMaxWidth()
//                    .padding(3.dp)
//                    .border(
//                        width = 2.dp,
//                        color = Color(0xFF878787),
//                        shape = RoundedCornerShape(20.dp)
//
//                    ),
//                colors = TextFieldDefaults.colors(
//                    focusedIndicatorColor = Color.Transparent,
//                    unfocusedIndicatorColor = Color.Transparent,
//                    focusedContainerColor = Color(0x416C6C6C),
//                    unfocusedContainerColor = Color.Transparent
//
//                )
//
//
//            )
//        }
//
//        CardS(
//            modifier = Modifier.padding(8.dp),
//            Nam = 1
//        )
//    }
//
//        Button(onClick = {},
//            modifier = Modifier.padding(19.dp)
//                .height(40.dp)
//            ){
//            Icon(
//                imageVector = Icons.Default.AddCircle,
//                contentDescription = "",
//                tint = Color(0xFFFD7600),
//                // contentScale = ContentScale.Crop,
//                modifier = modifier
//                    //.offset(y = (15).dp)
//                    .size(30.dp)
//            )
//        }
//
//
//}
//
//
//}


@Preview(showBackground = false)
@Composable
fun AddIngrebientFieldPrevie(){

//    AddField(modifier = Modifier,
//        nameField = "المكونات ")

//    AddIngrebientAndStpsField(
//        modifier = Modifier,
//        imageResId =  R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500,
//        nameField = "المكونات ")

}