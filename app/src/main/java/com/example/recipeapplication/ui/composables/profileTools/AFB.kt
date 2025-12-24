package com.example.recipeapplication.ui.composables.profileTools

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color



@Composable
fun AddRecipeFAB(
    onClick:  ()->Unit,
    modifier : Modifier = Modifier
){
    FloatingActionButton(onClick = { onClick() },modifier,
        containerColor = Color(0xFFFF9100)

    ) {
        Icon(
            imageVector = Icons.Default.AddCircle,
            contentDescription = "",
            tint = Color.White

        )

    }

}

