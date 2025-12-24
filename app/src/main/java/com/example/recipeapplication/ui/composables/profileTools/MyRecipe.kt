package com.example.recipeapplication.ui.composables.profileTools

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipeapplication.Data.User
import com.example.recipeapplication.ViewModels.AccountViewModel
import com.example.recipeapplication.ViewModels.AppViewModelProvider
import com.example.recipeapplication.ViewModels.RecipesUiState
import com.example.recipeapplication.ViewModels.StoreViewModel
import com.example.recipeapplication.ui.composables.LoadingEndError.Loading
import com.example.recipeapplication.ui.composables.homeTools.DetailsEndImageRecipe

@Composable
fun MyRecipe(onClick:() -> Unit,
modifier: Modifier = Modifier,
             user: User ,
             userx : AccountViewModel = viewModel(factory = AppViewModelProvider.Factory),
             recipe: StoreViewModel = viewModel(factory = AppViewModelProvider.Factory)
             ) {



//    LaunchedEffect(Unit) {
//        recipe.getRecipes()
//    }
//    val erecipe = recipe.recipesState
//    if (erecipe == null){
//        Loading()
//        return
//    }

//    LaunchedEffect(Unit) {
//        user.userData()
//    }
//    val userr = user.userState
//
//
//    // إذا كانت البيانات لم تصل بعد، نعرض Loading
//    if (userr == null) {
//        Loading() // يمكن استبدالها ProgressBar أو أي تصميم Loading
//        return
//    }
    Column(horizontalAlignment = Alignment.CenterHorizontally ,modifier = Modifier.padding(5.dp)){
        Text("الوصفات",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,

            modifier = modifier.padding(12.dp)

            )
        Divider(color= Color.Gray)
//        ListRecipe(
//            onClick = onClick,
//            userName = userr.userName,
//            name = "اسم الوصفة",
//            modifier = modifier.padding(top = 25.dp),
//        )
        MyRecipeList(
            onClick = { onClick() },
            userName = user.userName,
            user = user,
            modifier = modifier.padding(top = 25.dp),
           // name =
        )
    }

}
//كود تجريبي
@Composable
fun MyRecipeList(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    userName: String,
    user: User,
    viewModel: StoreViewModel = viewModel(factory = AppViewModelProvider.Factory),
    //userV: AccountViewModel = viewModel(factory = AppViewModelProvider.Factory)

) {
//    val user = userV.userState
//    LaunchedEffect(Unit) {
//        userV.userData()
//    }
//    if (user == null) {
//        Loading()
//        return
//    }
    when (
       val state = viewModel.myrecipesState
        // val state = viewModel.allRecipesUiState

    ) {

        is RecipesUiState.Loading -> {
            Loading()
        }



        is RecipesUiState.Success -> {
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
                        userName = userName,
                        imageResId = recipe.image,
                        fiiTime = recipe.fiiTime,
                        imageProfile = user.image.toString()
                    )
                }
            }
        }
        is RecipesUiState.Error -> {
        Text(text = state.message)
    }
   }
}

@Preview(showBackground = false)
@Composable
fun MyRecipePreview() {
    //MyRecipe(onClick = {})
}