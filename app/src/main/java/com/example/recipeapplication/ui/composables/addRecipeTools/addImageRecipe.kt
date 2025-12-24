package com.example.recipeapplication.ui.composables.addRecipeTools

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Card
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.recipeapplication.Data.Recipe
import com.example.recipeapplication.R

@Composable
 fun AddImageRecipe(
    modifier: Modifier = Modifier,
    //@DrawableRes imageResId: Int,
    onClick: (Recipe) -> Unit ={} ,
    ) {
     val recipe = Recipe()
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

            onClick(recipe.copy(image = uri.toString()))

        }
    }






    Column (verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
        //الكود الحالي يقوم بفتح الاستيديو للصور و الفديوهات  بس بعدين اشغل الاندرويد فيو للفيدويهات
        Card(onClick = {launcher.launch(PickVisualMediaRequest(
            ActivityResultContracts.PickVisualMedia.ImageAndVideo
        ))},
            shape = RoundedCornerShape(150.dp),
            modifier = modifier
                .size(130.dp)
        ){
            selectedImageUri?.let {uri ->
                onClick(recipe.copy(image = uri.toString()))
                Image(
                    painter =rememberAsyncImagePainter(uri),
                    //painterResource(id = R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),
                    contentDescription = "",
                    modifier = modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )}

//                   }else{
//                    Icon(
//                        imageVector = Icons.Default.AddCircle,
//                        contentDescription = "",
//                        tint = Color(0xFFFD7600),
//                        // contentScale = ContentScale.Crop,
//                        modifier = Modifier
//                            .offset(x = (35).dp,
//                                y = (35).dp)
//                        .size(60.dp)
//                    )
//                }


        }

        Text("اضافة صورة",
            color = Color.White,
            modifier = modifier,
            fontWeight = FontWeight.Bold
            )

    }




 }


@Preview(showBackground = false)
@Composable
fun AddImageRecipePreview(){
    AddImageRecipe(onClick = {})
}