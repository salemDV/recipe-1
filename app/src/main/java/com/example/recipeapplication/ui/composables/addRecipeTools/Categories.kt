package com.example.recipeapplication.ui.composables.addRecipeTools

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Categories(
    onSelectCategorie: (String) -> Unit,
    selectedCategorie: String?,
    onSelectLevel: (String) -> Unit,
    selectedLevel: String?
) {

   // var selectedCategory by remember { mutableStateOf<String?>(null) }
  //  var selectedLevel by remember { mutableStateOf<String?>(null) }
     Column(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.End
        ) {
        Text(
            text = "التصنيف",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
        // ccc()
        ListWordCategories(
            selectedValue = selectedCategorie,
            onSelect = onSelectCategorie

        )


        Text(
            text = "المستوى",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )
        ListWordLivle(
            selectedValue = selectedLevel,
            onSelect = onSelectLevel  )
    }



}



@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ListWordLivle(
    onSelect: (String) -> Unit,
    selectedValue: String?
) {
    val word = listOf("صعب",  "متوسط", "سهل",)

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        // verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items( word){words->
            WordCard(
                text = words,
                isSelected = words == selectedValue,
                onCLick = { onSelect(words) }

            )
        }

//        words.forEach { word ->
//            WordCategoriesCard(word)
//        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ListWordCategories(
    selectedValue: String?,
    onSelect: (String) -> Unit
) {
    val word = listOf(
        "سلطة", "مشروبات", "وحبات سريعة",
        "معجنات", "اطباق رئسية", "حلويات",
        )

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        // verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {


        items( word){words->
            WordCard(
                text = words,
                isSelected = words == selectedValue,
                onCLick = { onSelect(words) }

            )
        }

//        words.forEach { word ->
//            WordCategoriesCard(word)
//        }
    }
}


@Composable
fun WordCard(text: String,
             isSelected: Boolean ,
             onCLick: () -> Unit = {},) {
    Card(
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (isSelected) Color(0xFFFF9800) else Color.Gray
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected)
                Color(0x33FF9800)
            else
                Color.Transparent
        ),
        modifier = Modifier
            .clickable { onCLick() }
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}


@Preview(showBackground = false)
@Composable
fun ListWordCategoriesPreview(){
   // ListWordCategories()
   // Categories()
}
@Preview(showBackground = false)
@Composable
fun ListWordLivlePreview(){
    // ListWordCategories()
//    ListWordLivle()
}