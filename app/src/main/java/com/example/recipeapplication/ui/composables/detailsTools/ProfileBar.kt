package com.example.recipeapplication.ui.composables.detailsTools

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipeapplication.R

@Composable
fun ProfileBar( modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.padding(16.dp).fillMaxWidth()//.fillMaxHeight()
          //  .size(width = 350.dp, height = 70.dp)
            .border(
                width = 1.dp,
                color = Color(0xFF656565),
                shape = RoundedCornerShape(40.dp)
            ),
        colors = cardColors(Color.Transparent),

        shape = RoundedCornerShape(40.dp)
    ){


            Text("سالم محمود ",
                modifier = modifier.padding(end = 6.dp).align (alignment = Alignment.End)
                    .offset(x= (-75.dp),y=(19.dp)),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )

        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = modifier.fillMaxWidth()){

            Card (modifier = modifier.size(height = 25.dp, width =  60.dp)
                .offset(x= (14.dp) ,y=(-13.dp)),
                shape = RoundedCornerShape(20.dp),
                //.size(80.dp)
                        colors = cardColors(Color(0xFFF87107)),

            ){
                Text("متابعة",
                    color = Color.White,
                    modifier = modifier.offset(y=(3.dp),x= (14.dp)),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(" المتابعون "+"320 ",
                modifier = modifier.padding(end = 6.dp)//.align (alignment = Alignment.End)
                    .offset(x= (15.dp),y=(9.dp)),
                color =Color(0xFF737373),
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp
            )
            Text("35"+"وصفة",
                modifier = modifier.padding(end = 6.dp)//.align (alignment = Alignment.End)
                    .offset(x= (10.dp),y=(9.dp)),
                color = Color(0xFF787878),
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp
            )
//            Button({},
//                colors = ButtonColors(
//                    containerColor = Color(0xFFF87107),
//                    contentColor = Color(0xFFF87107),
//                    disabledContainerColor = Color(0xFFF87107),
//                    disabledContentColor =Color(0xFFF87107)
//                ),
//                modifier = modifier.size(height = 35.dp, width =  60.dp)
//                    .offset(x= (14.dp) ,y=(-11.dp))//.size(80.dp)
//
//
//                ){
//
//            }


            Card(modifier = modifier
                .size(50.dp)
                .offset(x= (-13.dp) ,y=(-13.dp))
                .width(60.dp)
            //.align(Alignment.End)
                ,
                shape = RoundedCornerShape(60.dp),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.rectangle),
                    contentDescription = "",
                    contentScale = ContentScale.Crop, // مهم لقص الصورة بما يناسب الحجم
                  //  modifier = modifier.size(50.dp).padding()
                )


            }



        }




    }

}
@Preview(showBackground = false)
@Composable
fun ProfileBarPreview() {
    ProfileBar()
}