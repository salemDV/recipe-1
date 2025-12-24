package com.example.recipeapplication.ui.composables.profileTools

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipeapplication.R

@Composable
fun TopBar (){

Row( horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
modifier = Modifier.fillMaxWidth().padding(18.dp)
    ){
    Row (
        modifier = Modifier.padding(),
    ){

        Icon(imageVector = Icons.Default.Settings ,contentDescription = "",
            tint = Color.White,
            modifier = Modifier.padding(end = 15.dp))

        Icon(imageVector = Icons.Default.Edit ,contentDescription = "",
            tint = Color.White,
            modifier = Modifier.padding(end = 15.dp))

        Icon(imageVector = Icons.Default.Share ,contentDescription = "",
            tint = Color.White,
            modifier = Modifier.padding(end = 15.dp))
    }

    Text(text = "الملف الشخصي",
        fontWeight = FontWeight.Bold,
        color = Color.White,
        fontSize = 20.sp
    )

}


}
@Preview(showBackground = false)
@Composable
fun BarPreview (){
    TopBar()


}