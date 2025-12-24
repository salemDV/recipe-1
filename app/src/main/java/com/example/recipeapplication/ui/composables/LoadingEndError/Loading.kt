package com.example.recipeapplication.ui.composables.LoadingEndError

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable

fun  Loading() {
    var loading by remember { mutableStateOf(true) }
    if (loading) {
        Box(
            modifier = Modifier.fillMaxSize().padding(top = 30.dp)
                .background(color = Color(0xFF2C2C2C)),
            contentAlignment = Alignment.Center,


        ){


                CircularProgressIndicator(
              //  modifier = Modifier.align(Alignment.Center),
                color = Color(0xFFF67007),
                modifier = Modifier.size(25.dp),
                trackColor = Color.Transparent
            )
        }

    }
}