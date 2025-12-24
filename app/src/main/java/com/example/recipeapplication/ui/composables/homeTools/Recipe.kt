package com.example.recipeapplication.ui.composables.homeTools

import android.R.attr.onClick
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import com.example.recipeapplication.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.example.recipeapplication.ViewModels.AccountViewModel
import com.example.recipeapplication.ViewModels.AppViewModelProvider
import com.example.recipeapplication.ViewModels.RecipesUiState
import com.example.recipeapplication.ViewModels.StoreViewModel
import com.example.recipeapplication.ui.composables.LoadingEndError.Loading






@Composable
fun ListRecipe(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    //userName: String = "",
    viewModel: StoreViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {



    when (
        //  val state = viewModel.myrecipesState
        val state = viewModel.allRecipesUiState

    ) {

        is RecipesUiState.Loading -> {

            Loading()

        }


        is RecipesUiState.Success -> {
            //viewModel.refreshAllRecipes()

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                modifier = modifier
            ) {
                items(state.recipes) { recipe ->
                    DetailsEndImageRecipe(
                        name = recipe.name,
                        onClick = { onClick() },
                        userName = recipe.userName,
                        imageResId = recipe.image,
                        fiiTime = recipe.fiiTime,
                        imageProfile = recipe.imageuser
                    )
                }
            }
        }
        is RecipesUiState.Error -> {
            Text(text = state.message)
        }
    }
}


//@Composable
//fun ListRecipe(
//    modifier: Modifier = Modifier,
//    onClick: () -> Unit, userName: String,
//    name: String,
//    //recipe: StoreViewModel = viewModel(factory = AppViewModelProvider.Factory)
//
//) {
////    LaunchedEffect(Unit) {
////        recipe.getRecipes()
////    }
////    val erecipe = recipe.recipesState
////    if (erecipe == null){
////        Loading()
////        return
////    }
//    val recipes = listOf(1, "فطيرة توست بدجاج", "فطيرة توست بدجاج", 4, 5, 6, "فطيرة توست بدجاج", 8, 9, 10, 11, 12)
//    LazyVerticalGrid(
//        columns = GridCells.Fixed(2),
//        verticalArrangement = Arrangement.spacedBy(6.dp),
//        horizontalArrangement = Arrangement.spacedBy(3.dp),
//        modifier = modifier
//    ) {
//        items(recipes) {h->
//            DetailsEndImageRecipe(name =name,
//                onClick = onClick,
//                userName = userName
//                )
//        }
//    }
//}


@Composable
fun DetailsEndImageRecipe(modifier: Modifier = Modifier, name: String,
                          onClick: () -> Unit,userName: String,
                          imageResId: String = "",
                          fiiTime: String,
                          imageProfile: String,
) {
    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 0.dp)
    ) {
        // الكرت الأساسي
        Card(
            onClick =onClick ,
            shape = RoundedCornerShape(20.dp),
            colors = cardColors(Color.Black),
            modifier = modifier
                .padding(top = 60.dp) // مساحة علشان الصورة تطفو
                //.size(width = 200.dp, height = 170.dp)
                .fillMaxHeight().fillMaxWidth()

                .border(
                    width = 1.dp,
                    color = Color(0xFFF87107),
                    shape = RoundedCornerShape(20.dp)
                )
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier.fillMaxSize()
            ) {
                Spacer(modifier = modifier.height(40.dp))
                DetailsRecipeCard(userName=userName,name = name,
                    fiiTime = fiiTime,
                    image = imageProfile
                )
            }
        }

        // الصورة العلوية
        ImageRecipe(modifier = modifier.offset(x = (-40).dp), imageResId = imageResId)
    }
}

@Composable
fun DetailsRecipeCard(modifier: Modifier = Modifier,
                      userName: String,name: String,
                      fiiTime: String,
                      image: String = ""
) {
    Card(modifier = modifier.fillMaxSize(),
        shape = RoundedCornerShape(20.dp),
        colors = cardColors(
            Color.Black)
    ) {

        Column (verticalArrangement = Arrangement.Center,
                 horizontalAlignment =Alignment.End,
            modifier = modifier.fillMaxWidth().padding(16.dp)
            ){

            Text(name,
                modifier = modifier.padding(top = 16.dp),
                color = Color.White,
                fontWeight = FontWeight.Bold

            )

            Row(verticalAlignment = Alignment.CenterVertically,){

                Text(text =fiiTime ,
                    modifier = Modifier,
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold

                )
                Icon(painter = painterResource(R.drawable.timer_24px),
                    contentDescription = "",
                    tint = Color.White,
                    modifier = modifier.size(15.dp).padding(start = 3.dp)

                    )


            }



            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ){



                    IconButton(onClick = { },
                        colors = IconButtonDefaults
                            .iconButtonColors(
                                containerColor = Color(0xFFF87107),
                                contentColor = Color.White,
                                disabledContainerColor = Color.White,
                                disabledContentColor = Color.White
                            ),
                        modifier = modifier.size(30.dp),
                            //.offset(x = (-35).dp)

                    )  {
                        Image(painter = painterResource(id = R.drawable.bookmark_24px),
                            contentDescription = "",
                            modifier = modifier.size(20.dp)

                            )

//                        Icon(imageVector = Icons.Default.Star,
//                            contentDescription = ""  )
                    }

                // يفصل بين اليسار واليمين
                Spacer(modifier = Modifier.weight(1f))
                
          Row(verticalAlignment = Alignment.CenterVertically){
                Text(userName,
                    modifier = modifier.padding(end = 6.dp),
                    color = Color.White,
                    fontSize = 10.sp
                )
                Card(modifier = modifier.size(30.dp),
                    shape = RoundedCornerShape(20.dp),
                ) {
//                    Icon(
//                        imageVector = Icons.Default.Person,
//                        contentDescription = "User Icon",
//                        tint = Color(0xFFFD7600),
//                        modifier = Modifier.background(color = Color.Black)
//                            .padding(8.dp)
//                            .size(30.dp)
//                    )

                    AsyncImage(
                        model = image,
                        placeholder = painterResource(R.drawable.rectangle),
                        error = painterResource(R.drawable.ic_launcher_foreground),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize().size(30.dp)
                    )

//                    Image(
//                        painter = rememberAsyncImagePainter(image),
//                        contentDescription = "",
//                        contentScale = ContentScale.Crop, // مهم لقص الصورة بما يناسب الحجم
//                          modifier = modifier
//                    )
                }
            }

          }
        }


    }
}
@Composable
fun ImageRecipe(modifier: Modifier = Modifier,
                imageResId: String
                ) {
    Card(modifier = Modifier.size(130.dp),
        shape = RoundedCornerShape(100.dp),
    ) {

        AsyncImage(
            model = imageResId,
            placeholder = painterResource(R.drawable.rectangle),
            error = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )


//        Image(
//            painter = rememberAsyncImagePainter(imageResId),
//            contentDescription = "",
//            contentScale = ContentScale.Crop, // مهم لقص الصورة بما يناسب الحجم
//              modifier = Modifier.fillMaxSize()
//        )
    }
}
@Preview(showBackground = false,
    )
@Composable
fun CardPreview() {

    _root_ide_package_.com.example.recipeapplication.ui.theme.RecipeApplicationTheme {
        // DetailsEndImageRecipe()
        //ListRecipe()
        //  ImageRecipe()
    }
}
