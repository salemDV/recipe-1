package com.example.recipeapplication.ui.composables.homeTools

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun Field () {
    var text by remember { mutableStateOf("") }
    TextField(
        value = text,
        onValueChange = {text = it} ,
        placeholder = { Text("بحث...  ",
            color = Color.White
        )  },

        singleLine = false,
        modifier = Modifier
            .fillMaxWidth().padding(3.dp)
            .border(
                width = 2.dp,
                color = Color(0xFF878787),
                shape = RoundedCornerShape(30.dp)

            ),


        colors = TextFieldDefaults.colors(
            cursorColor = Color.White,
            focusedIndicatorColor = Color.White,
            unfocusedIndicatorColor = Color.White,
            // لون الحقل بعد التركيز علية
            focusedContainerColor = Color(0x416C6C6C),
            //لون الحقل قبل التركيز علية
            unfocusedContainerColor = Color.Transparent

        ),
        shape = RoundedCornerShape(20.dp)
    )


}


@Composable
fun FieldSearch (modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    TextField(
        value = text,
        onValueChange = {text = it} ,
        placeholder = { Text("بحث...  ",
            color = Color.White
            )  },
        leadingIcon = {
            Icon(imageVector = Icons.Default.Search,
                contentDescription = "Search Icon",
                tint = Color.White
                )
        },
        singleLine = false,
        modifier = modifier
            .fillMaxWidth().padding(3.dp)
            .border(
                width = 2.dp,
                color = Color(0xFF878787),
                shape = RoundedCornerShape(30.dp)

            ),


        colors = TextFieldDefaults.colors(
            cursorColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            // لون الحقل بعد التركيز علية
            focusedContainerColor = Color(0x416C6C6C),
            //لون الحقل قبل التركيز علية
            unfocusedContainerColor = Color.Transparent

        ),
        shape = RoundedCornerShape(20.dp)
    )


}

@Preview(showBackground = false)
@Composable
fun FieldPreview() {
    FieldSearch()
//    Field()
}