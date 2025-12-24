package com.example.recipeapplication.ui.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipeapplication.ui.composables.homeTools.FieldSearch

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun searchIs(){
    Scaffold (
        modifier = Modifier.background(color = Color(0xFF202020)),
        contentColor =Color(0xFF202020) ,
        containerColor =Color(0xFF202020) ,){

        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
               // .background(color = Color(0xFF202020))
        ) {
            Text(
                "وش حاب تطبخ اليوم",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                modifier = Modifier.padding(16.dp)
                    .align (alignment = Alignment.End)
            )
            FieldSearch( modifier = Modifier.padding(top = 20.dp, bottom = 10.dp))

            ListWordsSh()

        }
    }



}






@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ListWordsSh() {
    val words = listOf("ملح", "طماطم", "فلفل أسود", "بهارات مشكلة", "بصل", "زيت زيتون", "كركم", "ليمون", "زنجبيل")

    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        words.forEach { word ->
            WordScCard(word)
        }
    }
}

@Composable
fun WordScCard(text: String) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(Color(0x80434343)),
        modifier = Modifier
            .wrapContentWidth()
            .height(IntrinsicSize.Min)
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
fun searchIsPreview(){
   // ListwordsSh()
    searchIs()
}