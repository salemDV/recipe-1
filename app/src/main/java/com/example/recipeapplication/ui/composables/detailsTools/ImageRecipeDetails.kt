package com.example.recipeapplication.ui.composables.detailsTools

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
fun ImageRecipeDetails(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(320.dp)
    ) {
        // الخلفية (صورة الوصفة)
        Image(
            painter = painterResource(R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        // صف الأزرار (رجوع + حفظ + إعجاب + المزيد)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                CircleButton(iconRes = R.drawable.bookmark_24px, onClick = {})
                CircleButton(icon = Icons.Default.FavoriteBorder, onClick = {})
            }

            CircleButton(icon = Icons.Default.KeyboardArrowRight, onClick = {})
        }
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

        // نص عنوان الوصفة
        Text(
            text = "فطيرة توست بالدجاج  ",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            letterSpacing = 0.5.sp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(horizontal = 16.dp, vertical = 20.dp)
                .padding(bottom = 40.dp)
        )
        }
    }
}

@Composable
fun CircleButton(
    icon: ImageVector? = null,
    iconRes: Int? = null,
    onClick: () -> Unit
) {
    Card(
        shape = CircleShape,
        colors = CardDefaults.cardColors(Color(0x80FFFFFF)),
        modifier = Modifier
            .size(45.dp)

    ) {
        IconButton(onClick = onClick) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    tint = Color.White,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            } else if (iconRes != null) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}


//@Composable
//fun ImageRecipeDetails(modifier: Modifier = Modifier) {
//
//    Column(
//        verticalArrangement = Arrangement.Top,
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = modifier.fillMaxWidth()//.fillMaxSize()
//    ){
//        Box(){
//
//            Image(painter = painterResource(
//                R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),
//                contentDescription = "",
//                modifier = modifier.fillMaxWidth().height(320.dp),
//                contentScale = ContentScale.Crop
//                )
//            Row(modifier = modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween
//                ) {
//
//                Row {
//                    Card(
//                        modifier = modifier.width(45.dp)
//                            .height(45.dp)
//                            .offset(x = (10).dp, y = (10).dp),
//                        shape = RoundedCornerShape(30.dp),
//                        colors = CardDefaults.cardColors(Color(0x80FFFFFF))
//                    ) {
//                        IconButton(onClick = {}) {
////                            Icon(
////                                imageVector = Icons.Default.ArrowBack ,
////                                tint = Color.Black,
////                                contentDescription = "Back",
////                                modifier = Modifier.size(24.dp),
////                            )
//                            Image(painter = painterResource(id = R.drawable.bookmark_24px),
//                                contentDescription = "",
//                                modifier = modifier.size(24.dp))
//                        }
//
//                    }
//
//                    Card(
//                        modifier = modifier.width(45.dp)
//                            .height(45.dp).offset(x = (15).dp, y = (10).dp),
//                        shape = RoundedCornerShape(30.dp),
//                        colors = CardDefaults.cardColors(Color(0x80FFFFFF))
//                    ) {
//                        IconButton(onClick = {}) {
//                            Icon(
//                                imageVector = Icons.Default.FavoriteBorder ,
//                                tint = Color.White,
//                                contentDescription = "Back",
//                                modifier = Modifier.size(24.dp),
//                            )
//                        }
//
//                    }
//
//                }
//
//                Card(
//                    modifier = modifier.width(45.dp)
//                        .height(45.dp).offset(x = (-10).dp, y = (10).dp),
//                    shape = RoundedCornerShape(30.dp),
//                    colors = CardDefaults.cardColors(Color(0x80FFFFFF))
//                ) {
//                    IconButton(onClick = {}) {
//                        Icon(
//                            imageVector = Icons.Default.KeyboardArrowRight ,
//                            tint = Color.White,
//                            contentDescription = "Back",
//                            modifier = Modifier.size(24.dp),
//                        )
//                    }
//
//                }
//
//
//            }
//
//                    Text(
//                        "فطيرة توست بالدجاج",
//                        color = Color.White,
//                        fontWeight = FontWeight.Bold,
//                        fontSize = 24.sp,
//                        lineHeight = 30.sp,
//                        letterSpacing = 0.5.sp,
//                        modifier = modifier.fillMaxWidth().padding(end = 60.dp)
//                            .offset(x = (140).dp, y = (220).dp)
////                    .shadow(3.dp,
////                        RoundedCornerShape(0.dp), clip = true,
////                        spotColor = Color.White,
////                        //ambientColor = Color.White
////                    )
//
//                    )
//
//
//
//
//
//        }
//    }
//}
@Preview()
@Composable
fun ImageRecipeDetailsPreview(){
    ImageRecipeDetails()
}