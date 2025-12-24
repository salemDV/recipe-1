package com.example.recipeapplication.ui.composables.addRecipeTools

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp


@Composable
fun AddCookingTime(
    nameCookingField: String,
    onValueChange: (String) -> Unit,
    text: String,
    modifier: Modifier = Modifier,
) {
   // var text by remember { mutableStateOf("") }

    Row(modifier = modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
horizontalArrangement = Arrangement.End
        ) {



        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

            TextField(
                value = text,
                onValueChange = onValueChange,
                placeholder = {
                    Text(
                        "",
                        color =  Color(0xFF666666)
                    )
                },

                   singleLine = true,
                modifier = modifier
                    .width(80.dp).padding(3.dp)
                    .border(
                        width = 2.dp,
                        color = Color(0xFF878787),
                        shape = RoundedCornerShape(20.dp)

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
                shape = RoundedCornerShape(20.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),

                )

        }

        Text(
             nameCookingField,
            color =  Color.White,
            fontWeight = FontWeight.Bold,
            modifier = modifier.padding(start = 10.dp)
        )
    }

}

@Preview(showBackground = false)
@Composable
fun AddCookingTimePreview(){
    AddCookingTime("تكفي",
        onValueChange = {},
        text = ""
        )
}
@Preview(showBackground = false)
@Composable
fun AddCookingTimePrevie(){
    AddCookingTime("المدة التحضير",
        onValueChange = {},
        text = "")
}
