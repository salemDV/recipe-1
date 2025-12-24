package com.example.recipeapplication.ui.composables.detailsTools

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipeapplication.R


@Composable
fun ListIngrebient(modifier: Modifier =Modifier){
    val ingrebient = listOf("زيت الويتون","دبس الرمان","بصل","دجاج","ليمون", "طماطم ")
    LazyRow() {
        items(ingrebient){i->
            IngrebientCard(
                i,
                modifier = modifier)
        }

    }

}


@Composable
fun IngrebientCard(ingrebient:String,
                   modifier: Modifier =Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(8.dp, ),

    ){
        Card (
            shape = RoundedCornerShape(12.dp),
            modifier = modifier.size(57.dp)
        ){

            Box(modifier = modifier.fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf( Color(0xFF131313),
                            Color(0xFF606060)
                        )
                    )
                ),
            ){
                Image(painter = painterResource(R.drawable.timer_24px),
                    contentDescription = "",
                    modifier =modifier.size(30.dp)
                        .offset(x = (14).dp,y = (14).dp)
                    )

            }
        }

        Text(ingrebient,
            fontSize = 14.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
            )

    }

}
//
//@Composable
//fun ListFilterRecipe(modifier: Modifier =Modifier){
//    val ingrebient = listOf("فطور","غداء","عشاء","حلويات","مشروبات بادرة","مشروبات ساخنة", "وجبات سريعة")
//    LazyRow() {
//        items(ingrebient){i->
//            FilterRecipeCard(i)
//        }
//
//    }
//
//}
//@Composable
//fun FilterRecipeCard(filterName:String ) {
//    Column(
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier.padding(8.dp),
//
//        ){
//        Card (
//            shape = RoundedCornerShape(40.dp),
//            modifier = Modifier.size(60.dp)
//        ){
//
//            Box(modifier = Modifier.fillMaxSize()
//                .background(
//                    Brush.verticalGradient(
//                        colors = listOf( Color(0xFF131313),
//                            Color(0xFF606060)
//                        )
//                    )
//                ),
//            ){
//                Image(painter = painterResource(R.drawable.grocery_24px),
//                    contentDescription = "",
//                    modifier =Modifier.size(30.dp)
//                        .offset(x = (14).dp,y = (14).dp)
//                )
//
//            }
//        }
//
//        Text(filterName,
//            fontSize = 14.sp,
//            color = Color.White,
//            fontWeight = FontWeight.Bold
//        )
//
//    }
//
//}

@Preview(showBackground = false)
@Composable
fun IngrebientCardPreview(){
    ListIngrebient()
   // IngrebientCard()
}
//@Preview(showBackground = false)
//@Composable
//fun mCardPreview(){
//
//ListFilterRecipe()
//}