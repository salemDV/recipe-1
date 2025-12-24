package com.example.recipeapplication.ui.screen

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import com.example.recipeapplication.Data.IngredientItem
import com.example.recipeapplication.Data.Recipe
import com.example.recipeapplication.Data.StepItem
import com.example.recipeapplication.ViewModels.AppViewModelProvider
import com.example.recipeapplication.ViewModels.StoreViewModel
import com.example.recipeapplication.ui.composables.addRecipeTools.AddCookingTime
import com.example.recipeapplication.ui.composables.addRecipeTools.AddField
import com.example.recipeapplication.ui.composables.addRecipeTools.AddIngredientField
import com.example.recipeapplication.ui.composables.addRecipeTools.AddStepsField
import com.example.recipeapplication.ui.composables.addRecipeTools.Categories
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch
import java.util.UUID

@Composable
fun AddRecipeScreen(modifier: Modifier = Modifier,
                    onClickOK: () -> Unit,
                    onClickImage: (Recipe) -> Unit = {}
                    ){
    val viewModel: StoreViewModel = viewModel(factory = AppViewModelProvider.Factory)
    val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""

    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var selectedLevel by remember { mutableStateOf<String?>(null) }

    var name by remember { mutableStateOf("") }
    var tellUs by remember { mutableStateOf("") }
    var peopleEnough by remember { mutableStateOf("") }
    var PreparaTime by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    //val ingredients = remember { mutableStateListOf<IngredientItem>() }
    val ingredients = remember {
        mutableStateListOf<IngredientItem>()
    }
    val step = remember { mutableStateListOf<StepItem>() }
    var message by remember { mutableStateOf("") }

//    var steps by remember { mutableStateOf("") }

    val recipe = Recipe()
    val ingredientItem = IngredientItem()

            val context = LocalContext.current
            var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
            // لانشر لاختيار صورة
            val launcher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.PickVisualMedia()
            ) { uri ->
                if (uri != null) {
                    // أخذ إذن دائم للصورة
                    try {
                        context.contentResolver.takePersistableUriPermission(
                            uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                        )
                    } catch (e: SecurityException) {
                        e.printStackTrace()
                    }

                    // تخزين الرابط
                    selectedImageUri = uri

                    onClickImage(recipe.copy(image = uri.toString()))

                }
            }



    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.End,
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .fillMaxSize()){

        Card( modifier = modifier
            .padding(20.dp)
            .size(130.dp)
            .offset(x = (-85).dp),
            shape = RoundedCornerShape(100.dp),
            onClick =  {launcher.launch(
                PickVisualMediaRequest(
                ActivityResultContracts.PickVisualMedia.ImageAndVideo
            ))}
            ) {

            Box (modifier = modifier.fillMaxWidth(),
                contentAlignment=(Alignment.Center)){

                Icon(
                    imageVector = Icons.Default.Edit, contentDescription = "",
                    tint = Color.White,
                    modifier = modifier
                        .padding(top = 28.dp)
                        .size(70.dp))


                selectedImageUri?.let { uri ->
                    onClickImage(recipe.copy(image = uri.toString()))
                    Image(
                        painter = rememberAsyncImagePainter(uri),
                        //painterResource(id = R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),
                        contentDescription = "",
                        modifier = modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
        Text("اضافة صورة",
            color = Color.White,
            modifier = modifier.offset(x = -129.dp),
            fontWeight = FontWeight.Bold
        )

       // AddImageRecipe()
        Divider(color = Color(0xFF5A3718), thickness = 1.dp,
            modifier =  modifier.padding(top= 16.dp, bottom = 40.dp))

        AddField(modifier = Modifier,
            nameField = "اسم الوصفة ",
            text = name,
            onValueChange = {name = it}
            )

        AddField(modifier = Modifier.height(120.dp),
            nameField = "اخبرنا عن الوصفة ",
            text = tellUs,
            onValueChange = {tellUs = it}
            )

        Divider(color = Color(0xFF5A3718), thickness = 1.dp,
           modifier =  modifier.padding(top= 16.dp, bottom = 8.dp))
Column(verticalArrangement = Arrangement.SpaceAround,
    horizontalAlignment = Alignment.Start) {
    AddCookingTime("   تكفي",
        onValueChange = {peopleEnough = it},
        text = peopleEnough
    )
    AddCookingTime("مدة الطبخ",
        onValueChange = {time = it},
        text = time
    )

    AddCookingTime("مدة التحضير",
        onValueChange = {PreparaTime=it},
        text = PreparaTime,
        modifier = Modifier.align(Alignment.CenterHorizontally))

}




        Divider(color = Color(0xFF5A3718), thickness = 1.dp,
            modifier =  modifier.padding(top= 16.dp, bottom = 8.dp))
//هذا الكود اللذي يجمع بين قائمة المستوى وقائمة التصنيف
//        لازم تتم مراجعة هذا الجزاء وفهمة بشكل اكبر
        Categories(
            onSelectCategorie = {selectedCategory = it},
            selectedCategorie = selectedCategory,
            onSelectLevel = {selectedLevel = it},
            selectedLevel = selectedLevel

        )


        Divider(color = Color(0xFF5A3718), thickness = 1.dp,
            modifier =  modifier.padding(top= 16.dp, bottom = 8.dp))


// هذا الكود هو المسؤول عن حقول المكونات
//        لازم تتم مراجعة هذا الجزاء وفهمة بشكل اكبر
        AddIngredientField(
            modifier = Modifier,
//            onAddImage = {
//                launcher.launch(
//                    PickVisualMediaRequest(
//                        ActivityResultContracts.PickVisualMedia.ImageAndVideo
//                    )
//                )
//            },
         //   imageResId = ,//R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500,
            nameField = "المكون",
            ingredients = ingredients


            )

        Divider(color = Color(0xFF5A3718), thickness = 1.dp,
            modifier =  modifier.padding(top= 16.dp, bottom = 8.dp))


//     هذا الكود هو المسؤول عن حقول الخطوات
//        لازم تتم مراجعة هذا الجزاء وفهمة بشكل اكبر
        AddStepsField(
            modifier = Modifier,
//            onAddImage = {
//                launcher.launch(
//                    PickVisualMediaRequest(
//                        ActivityResultContracts.PickVisualMedia.ImageAndVideo
//                    )
//                )
//            },
            //   imageResId = ,//R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500,
            nameField = "الخطوة",
             steps = step

        )
//                   val messageError = "كل الحقول مطلوبة"
//        Text(text = messageError,
//            color = Color.Red)


//        AddIngredientAndStepsField(
//            modifier = Modifier,
//            imageResId =  R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500,
//            nameField = "المكونات")

// هذه الزر مره كويس و مافية اخطاء
//        Button(onClick = {
//
//            val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""
//
//            if (name.isEmpty() || time.isEmpty()) {
//                // اعرض رسالة خطأ
//                return@Button
//            }
//
//            val id = UUID.randomUUID().toString()
//
//            val recipe = Recipe(
//                id = id,
//                userId = userId,
//                name = name,
//                image = image,
//                peopleEnough = peopleEnough,
//                PreparaTime = PreparaTime,
//                time = time,
//                fiiTime = (PreparaTime.toInt() + time.toInt()).toString(),
//                ingredients = ingredients.split(",").map { it.trim() },
//                steps = steps.split(",").map { it.trim() }
//            )
//
//            viewModel.addRecipe(recipe)
//
//            onClickOK()
//
//        }) {
//            Text("إضافة الوصفة")
//        }


// ... في AddRecipeScreen.kt

// تذكر نطاق الكوروتين
        val scope = rememberCoroutineScope()
        Button(
            onClick = {
                // قم بتشغيل العملية داخل scope

                scope.launch {
                    val id = UUID.randomUUID().toString()
                    val recipe = Recipe(
                        id = id,
                        name = name,
                        userId = userId,
                        image = selectedImageUri.toString(),
                        peopleEnough = peopleEnough,
                        tellUser = tellUs,
                        PreparaTime = PreparaTime,
                        time = time,
                        Category = selectedCategory.toString(),
                        Level = selectedLevel.toString(),
                        // تأكد من التعامل مع التحويل الرقمي بأمان
                        fiiTime = ((PreparaTime.toIntOrNull() ?: 0) + (time.toIntOrNull()
                            ?: 0)).toString(),
                        ingredients = ingredients,
                        steps = step
                    )

                    if (name.isEmpty() || time.isEmpty() || step.isEmpty() || ingredients.isEmpty()|| tellUs.isEmpty() || PreparaTime.isEmpty() ) {

                        // يمكنك عرض رسالة خطأ هنا
                        return@launch
                    }

                    // استدعِ دالة الحفظ وانتظرها حتى تكتمل
                    viewModel.addRecipe(recipe = recipe)

                    // فقط بعد اكتمال الحفظ بنجاح، أغلق الشاشة
                    onClickOK()
                }
            },
            // ... باقي خصائص الزر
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
            Text("إضافة وصفة",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold)
        }



//        Button(onClick = {
//           val id = UUID.randomUUID().toString()
//            val recipe = Recipe(
//                id = id,
//                userId =userId ,
//                name = name,
//                image = selectedImageUri.toString(),
//                peopleEnough = peopleEnough,
//                tellUser = tellUs,
//                PreparaTime = PreparaTime,
//                time = time,
//                fiiTime = (PreparaTime.toInt() + time.toInt()).toString(),
//                ingredients = ingredients,
//                steps = steps
////                ingredients = ingredients.split(",").map { it.trim() },
////                steps = steps.split(",").map { it.trim() }
//            )
//
//            if (name.isEmpty() &&  time.isEmpty()){
////                viewModel.message="إملء جميع الحقول"
//                return@Button
//            }
//                viewModel.addRecipe(recipe =recipe )
//            onClickOK()
//
//        },
//            modifier = Modifier.fillMaxWidth()
////                    .padding(start = 19.dp)
//                .border(
//                    width = 4.dp,
//                    color = Color(0xFFF67007),
//                    shape = RoundedCornerShape(40.dp)
//                ),
//
//            colors = ButtonDefaults.buttonColors(
//                containerColor =Color(0xFFFD7600)
//            ),
//            shape = RoundedCornerShape(40.dp)
//
//        ) {
//            Text("إضافة وصفة",
//                fontSize = 17.sp,
//                fontWeight = FontWeight.Bold)
//        }

    }


}

@Preview(showBackground = false)
@Composable
fun DetailsScreenPreview(){
    AddRecipeScreen(
        onClickOK = {}
    )
}