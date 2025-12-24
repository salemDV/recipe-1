package com.example.recipeapplication.ui.composables.detailsTools

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipeapplication.R


@Composable
fun DetailsEndImageRecipe(modifier: Modifier = Modifier,) {

LazyColumn(modifier = modifier) {

    item {
        Card(
            modifier = modifier
                .fillMaxWidth().fillMaxHeight()//.height(800.dp)
                .padding(top = 280.dp),
            shape = RoundedCornerShape(topEnd = 46.dp, topStart = 46.dp),
            colors = cardColors(Color(0xFF202020))
        ) {
            Column(
                modifier = modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                ProfileBar()
                Divider(color = Color(0xFF5A3718), thickness = 1.dp)
                Text(
                    "المكونات",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier.align(Alignment.End).padding(top = 13.dp, end = 5.dp)
                )
                Row(
                    modifier = modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        "شخص " + "4",
                        color = Color.White,
                        fontSize = 12.sp,
                        modifier = modifier.padding()
                    )

                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "",
                        tint = Color.White,
                        modifier = modifier.padding(4.dp).size(14.dp),

                        )

                }



                ListIngrebient()
                CookingTime()

                Text(
                    "التحضير",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier.align(Alignment.End).offset(y = (8).dp)
                        .padding(top = 16.dp, end = 5.dp, bottom = 16.dp)
                )
                Startb(modifier = Modifier.padding(bottom = 20.dp))

                //ListSteps()

            }


        }
    }
    val nam = listOf(1,2,3,4,)
    val Steps = listOf(
        "نكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررهنكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررها في كل الخطواط\",\n" +
                "    )ا في كل الخطواط",
        "نكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررها في كل الخطواط",
        "نكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررها في كل الخطواط",
        "نكتب اي شي عشان يبان اني كتب واحده من خطواط الوصفة و عادي اكررها في كل الخطواط",
        )
    items(Steps.size){s->
        CardSteps(TextSteps = Steps[s], Nam = nam[s])
    }
    item {
        Card(
            modifier = modifier.fillMaxWidth().padding()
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
    item {
        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.End,
            modifier = Modifier.fillMaxWidth().background(color = Color(0xFF202020))

        ) {

            Text("2"+"التعليقات ",
                modifier = Modifier.padding(top = 30.dp, bottom = 20.dp),
                color = Color.White,
                fontWeight = FontWeight.Bold

                )

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {


                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 3.dp)
                ) {


                    Card(
                        modifier = modifier
                            .size(40.dp)
                            // .offset(x= (-13.dp) ,y=(-13.dp))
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
 Text("تعليق احد المستخدمين",
                            modifier = Modifier.padding( 13.dp),
                            color = Color.White,

                            )
                }
            }
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {


                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 3.dp)
                ) {


                    Card(
                        modifier = modifier
                            .size(50.dp)
                            // .offset(x= (-13.dp) ,y=(-13.dp))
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
                    TextField(
                        value = "",
                        onValueChange = {},
                        placeholder = {
                            Text(
                                "بحث...  ",
                                color = Color.White
                            )
                        },

                        modifier = Modifier
                            .fillMaxWidth().padding(end = 20.dp)
                            .border(
                                width = 2.dp,
                                color = Color(0xFF878787),
                                shape = RoundedCornerShape(30.dp)

                            ),


                        colors = TextFieldDefaults.colors(
                            cursorColor = Color.White,
                            focusedIndicatorColor = Color.White,
                            unfocusedIndicatorColor = Color.Transparent,
                            // لون الحقل بعد التركيز علية
                            focusedContainerColor = Color(0x416C6C6C),
                            //لون الحقل قبل التركيز علية
                            unfocusedContainerColor = Color.Transparent

                        ),
                        shape = RoundedCornerShape(20.dp)
                    )


                }
            }

            Text("وصفات مقترحة",
                modifier = Modifier.padding(top = 40.dp, bottom = 30.dp),
                color = Color.White,
                )

        }


    }
//    item {
//        DetailsEndImageRecipe(name = "")
//    }





}

}

@Composable
fun Startb(modifier: Modifier = Modifier){

    Column(verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.End,
        modifier = Modifier.fillMaxWidth().padding(end =10.dp)

    ) {
    Card(
   modifier = modifier.size(66.dp, height =26.dp ),
       //.offset(x= 130.dp,y= (15).dp),
        colors = cardColors(Color(0xFFFD7600)),
        shape = RoundedCornerShape(4.dp),



    ){


            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Image(painter = painterResource(R.drawable.bookmark_24px),
                    contentDescription = "")

                Text("إبداء",
                    modifier = Modifier.padding(end = 6.dp),
                    color = Color.White,
                )
            }
        }


    }
}

//@Composable
//fun DetailsEndImageRecipe(modifier: Modifier = Modifier,) {
//
//    Card(
//        modifier = modifier
//            .fillMaxWidth().fillMaxHeight()//.height(800.dp)
//            .padding(top = 280.dp),
//        shape = RoundedCornerShape(topEnd = 46.dp, topStart = 46.dp ),        colors = cardColors(Color(0xFF202020))
//    ) {
//        Column(modifier = modifier.fillMaxWidth(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//
//            ProfileBar()
//            Divider(color = Color(0xFF5A3718), thickness = 1.dp)
//            Text("المكونات",
//                color = Color.White,
//                fontSize = 16.sp,
//                fontWeight = FontWeight.Bold,
//                modifier = modifier.align(Alignment.End).padding(top= 13.dp,end= 5.dp)
//            )
//            Row(
//                modifier = modifier.fillMaxWidth(),
//                verticalAlignment = Alignment.CenterVertically,
//                horizontalArrangement = Arrangement.End
//            ){
//                Text("شخص "+"4",
//                    color = Color.White,
//                    fontSize = 12.sp,
//                    modifier = modifier.padding()
//                )
//
//                Icon(imageVector = Icons.Default.Person,
//                    contentDescription = "",
//                    tint = Color.White,
//                    modifier = modifier.padding(4.dp).size(14.dp),
//
//                    )
//
//            }
//
//
//
//            ListIngrebient()
//            CookingTime()
//
//            Text("التحضير",
//                color = Color.White,
//                fontSize = 16.sp,
//                fontWeight = FontWeight.Bold,
//                modifier = modifier.align(Alignment.End).offset(y = (8).dp)
//                    .padding(top= 16.dp,end= 5.dp,bottom = 16.dp)
//            )
//            ListSteps()
//
//        }
//
//
//    }
//
//}
@Preview(showBackground = true)
@Composable
fun DetailsEndImageRecipePreview(){
    //Startb()
    DetailsEndImageRecipe()
}

//