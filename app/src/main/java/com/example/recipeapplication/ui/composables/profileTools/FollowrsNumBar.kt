package com.example.recipeapplication.ui.composables.profileTools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun  FollowrsNumBar (modifier: Modifier = Modifier) {

Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Text(" نبذه عن صاحب الحساب",
               // fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = Color.Gray,
                modifier = modifier.padding(bottom = 20.dp)
                )
    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth().height(75.dp),
        border = BorderStroke(1.dp, Color.White),
        colors = CardDefaults.cardColors(Color(0xFF1B1B1B)),

        ){

        Row(verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth().padding(start = 25.dp,
                end = 25.dp,bottom = 0.dp)
        ) {
//            Text("67",
//                fontWeight = FontWeight.Bold,
//                fontSize = 20.sp,
//                color = Color.White,
//                modifier = modifier.padding()
//                )
//
//            Text("67",
//                fontWeight = FontWeight.Bold,
//                fontSize = 20.sp,
//                color = Color.White)

            Followrs(
                num = "21",
                Wordf = "وصفة"
            )

            Followrs(
                num = "40",
                Wordf = "المتابعين"
            )

            Followrs(
                num = "40",
                Wordf = "يتابع"
            )



        }
    }
}




}
@Composable
fun Followrs(modifier: Modifier = Modifier,
             num: String,
             Wordf: String
             ) {
    Column (horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(top = 15.dp)
        ){


        Text(num,
           // fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = Color.White)
        Text(Wordf,
            fontSize = 13.sp,
            color = Color.Gray)

    }
}
@Preview(showBackground = false)
@Composable
fun FollowrsNumBarPreview(){
    FollowrsNumBar()
}