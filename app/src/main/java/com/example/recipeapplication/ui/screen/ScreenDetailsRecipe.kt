package com.example.recipeapplication.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recipeapplication.ui.composables.detailsTools.DetailsEndImageRecipe
import com.example.recipeapplication.ui.composables.detailsTools.ImageRecipeDetails


@Composable
fun ScreenDetailsRecipe(modifier: Modifier = Modifier) {

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // ✅ الصورة في الخلفية
        ImageRecipeDetails(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        )

        // ✅ المحتوى فوق الصورة (يبدأ بعد 300dp تقريبًا)
        DetailsEndImageRecipe(
            modifier = Modifier
                .padding(top = 0.dp) // خليه صفر لأن داخله فيه 280dp
        )
    }
}

@Preview
@Composable
fun ScreenDetailsRecipePreview(){
    ScreenDetailsRecipe()
}