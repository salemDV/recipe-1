package com.example.recipeapplication.ui.composables.detailsTools

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ListSteps(modifier: Modifier = Modifier) {
    val nam = listOf(1,2,3,4)
    val Steps = listOf(
        "نكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررها في كل الخطواط",
        "نكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررها في كل الخطواط",
        "نكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررها في كل الخطواط",
        "نكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررها في كل الخطواط",
        )


    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        items(count = Steps.size){ i->
            CardSteps(TextSteps = Steps[i], Nam = nam[i])
        }
        item {
            Card(
                modifier = modifier.fillMaxWidth().padding(top = 10.dp)
                    .height(60.dp),
                shape = RoundedCornerShape(4),

                colors = cardColors(Color(0xFF2A2A2A)),
            ){
                Row (modifier = modifier,
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically) {

                    //هذه الدالة استخدمناها في عشان تقلب النص من السيار الى اليمين
                    // ونقدر تسوي العكس  و نقدر برضو نقلب نصوص لشاشات كامة
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

                        Text("بالعافية",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = modifier.fillMaxWidth()
                                .offset(y = (0).dp)
                                .padding( 16.dp)
                                .padding(start = 20.dp)
                        )

                    }

                }
            }
        }


    }


}


@Composable
fun CardSteps(TextSteps:String, Nam: Int = 0,modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth()//.width(369.dp)
            .padding(),
        shape = RoundedCornerShape(0),

        colors = cardColors(Color(0xFF2A2A2A)),
    ){
        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {


            //هذه الدالة استخدمناها في عشان تقلب النص من السيار الى اليمين
            // ونقدر تسوي العكس  و نقدر برضو نقلب نصوص لشاشات كامة
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

                Text(TextSteps,
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                     //.offset(x = (23).dp)
                     .padding( top = 34.dp,bottom = 19.dp,start = 20.dp)

                )

            }
            CardS(
                Nam = Nam, modifier = Modifier.align(Alignment.Top)
                .padding(end = 10.dp, top = 16.dp)
            )

        }
    }
    Divider(
        color = Color(0xFF202020),
        thickness = 10.dp,
    )
}

@Composable
fun CardS(modifier: Modifier = Modifier, Nam: Int){
    Card(modifier = modifier
        .size(27.dp),
        shape = RoundedCornerShape(60),
        colors = cardColors(Color.White),
        ) {
        Box(contentAlignment = Alignment.Center) {
            Column(verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxSize()
                    //.padding(top = 8.dp)
                    //.fillMaxHeight()
                ) {
                Text(
                Nam.toString(),
                color = Color(0xFFFD7600),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                //   .offset(y = (-1).dp,x=(6).dp)//.padding(top= 16.dp,end= 5.dp)
            )  }


        }
    }
}






@Preview(showBackground = false)
@Composable
fun CardStepsPreview(){
//    CardSteps()
    ListSteps()
}