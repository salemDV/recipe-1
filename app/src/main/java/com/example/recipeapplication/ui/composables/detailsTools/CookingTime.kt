package com.example.recipeapplication.ui.composables.detailsTools

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CookingTime(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier//.offset(y = (12).dp)
            .fillMaxWidth()
           // .width(340.dp)
            .height(60.dp).padding(start = 8.dp, end = 8.dp),
        colors = cardColors(Color(0xFF1B1B1B)),
               // shape = RoundedCornerShape(13.dp),
    ) {
        Row(modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Absolute.SpaceBetween
            ) {

//            Spacer(
//                modifier = Modifier
//                    .width(1.dp)
//                    .fillMaxHeight()
//                    .background(Color.Blue)
//            )
            Tw(modifier.padding(start = 15.dp))

            Spacer(
                modifier = Modifier
                   // .offset(x = (10).dp)
                    .width(1.dp)
                    .fillMaxHeight()
                    .background(Color(0xFF4D2F15))
            )
            Tw()
            Spacer(
                modifier = Modifier//.offset(x= (-10).dp)
                    .width(1.dp)
                    .fillMaxHeight()
                    .background(Color(0xFF4D2F15))
            )
            Tw(modifier.padding(end = 15.dp))
        }




    }
}

@Composable
fun Tw(modifier: Modifier = Modifier){
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
modifier = modifier
        ) {
        Text(
            "الوقت الكامل",
            modifier = modifier,
               // .offset(x = (30).dp, y = (-0).dp),
            color = Color(0xFF949494)
        )
        Text(
            "د40",
            modifier = modifier,
               // .offset(x = (49).dp, y = (-0).dp),
            color =Color.White,
            fontSize = 10.sp
        )
    }
}



@Preview(showBackground = false)
@Composable
fun CookingTimePreview(){
    //Tw()
    CookingTime()
}

//