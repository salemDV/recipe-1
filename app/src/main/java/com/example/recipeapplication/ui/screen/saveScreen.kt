package com.example.recipeapplication.ui.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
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
import com.example.recipeapplication.ui.composables.homeTools.ListRecipe

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun SaveRecipe(
    onClick: () -> Unit
){
    Scaffold (
        modifier = Modifier.background(color = Color(0xFF202020)),
        contentColor =Color(0xFF202020) ,
        containerColor =Color(0xFF202020) ,
        topBar = {
            Card(
                modifier = Modifier.fillMaxWidth()
                    .height(65.dp),
                shape = RoundedCornerShape(1.dp),
                colors = cardColors(Color(0xFFF87107))
            ){
                Column(verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier =  Modifier.fillMaxWidth()
                    ) {
                    Text("المحفوظات",
                            fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier =  Modifier.padding(top = 12.dp)
                        )

                }
            }
        },
        bottomBar = {
          //  BottomBar()

        }
        ){
        ListRecipe(
            modifier = Modifier.padding(top = 75.dp),
            onClick = onClick,
            //userName = "سالم محمود",
          //  name = "اسم الوصفة",
        )
       // ListRecipe(modifier = Modifier.padding(f))
    }
}
@Preview(showBackground = false)
@Composable
fun savev(){
  //  SaveRecipe()
}