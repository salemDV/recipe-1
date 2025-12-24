package com.example.recipeapplication.ui.composables.LoadingEndError

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun Error(
    modifier: Modifier = Modifier,
    retryAction: () -> Unit){
    Box(
        modifier = Modifier.fillMaxWidth()
           // .fillMaxSize()
            .background(Color.Transparent),
        contentAlignment = Alignment.TopCenter
    ){
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

//            Text(text ="Error")
//            Text(text = "فشل في تحميل البيانات " , modifier = modifier.padding(10.dp))
            Button(onClick = retryAction,
                modifier = Modifier
//                    .padding(start = 19.dp)
                    .border(
                        width = 4.dp,
                        color = Color(0xFFF67007),
                        shape = RoundedCornerShape(40.dp)
                    ),

                colors = ButtonDefaults.buttonColors(
                    containerColor =Color(0xFFFD7600)
                ),){
                Text(text = "حاول مرة اخرى")
            }

        }
    }
}