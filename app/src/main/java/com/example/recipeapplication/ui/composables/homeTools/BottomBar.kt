package com.example.recipeapplication.ui.composables.homeTools

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recipeapplication.R
enum class BottomTab(@DrawableRes val iconRes: Int) {
    Bookmark(R.drawable.bookmark_24px),
    Home(R.drawable.home_24px),
    Grocery(R.drawable.grocery_24px)

}
@Composable
fun BottomBar(
    selectedTab: BottomTab,
    onTabSelected: (BottomTab) -> Unit,
) {
    var selectedIndex by remember { mutableStateOf(0) }
    val items = listOf(
        R.drawable.bookmark_24px,
        R.drawable.home_24px,
        R.drawable.grocery_24px,

//        Icons.Default.ThumbUp,
//        Icons.Default.Home,
//        Icons.Default.Favorite
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding( 16.dp)
        ,
        contentAlignment = Alignment.Center
    ) {
        // خلفية بيضاوية
        Box(
            modifier = Modifier
                .shadow(0.9.dp,
                    RoundedCornerShape(30.dp), clip = false,
                    spotColor = Color.White,
                    //ambientColor = Color.White
                ) // ← الظل هنا

                .clip(RoundedCornerShape(39))
                .background(Color(0xFF202020))
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(40.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                BottomTab.values().forEach { tab ->
                    val isSelected = tab == selectedTab
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(
                                if (isSelected) Color(0xFFFD7600) else Color.Transparent
                            )
                            .clickable { onTabSelected(tab) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(tab.iconRes),
                            contentDescription = "null",
                            tint = if (isSelected) Color.White else Color(0x66FFFFFF),
                            modifier = Modifier.size(24.dp),
                        )

                    }
                }
            }
        }
    }
}


@Preview(showBackground = false)
@Composable
fun BottomBarPreview(){
    BottomBar(
        selectedTab = BottomTab.Home,
        onTabSelected = ({})
    )
}

