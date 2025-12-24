package com.example.recipeapplication

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recipeapplication.ui.composables.LoadingEndError.Error
import com.example.recipeapplication.ui.composables.LoadingEndError.Loading
import com.example.recipeapplication.ui.screen.ScreenDetailsRecipe
import com.example.recipeapplication.ui.theme.RecipeApplicationTheme
import com.google.firebase.FirebaseApp

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
                FirebaseApp.initializeApp(this)
        setContent {
            RecipeApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize().padding(top= 29.dp),
                    containerColor = Color(0xFF202020)
                    ) {
                    //  Error (retryAction = {})
                    //    Loading()
                   // DetailsScreen()
                    RecipeApp()
                    //  ProfileBar()
//                    AddIngrebientAndStpsField(
//                        nameField = "الخطوة",
//                        imageResId = R.drawable.grocery_24px
//                    )
                    //ScreenDetailsRecipe()
                    // DetailsEndImageRecipe()
                    //HomeScreen()
                }
            }
        }
    }
}

//@Composable
//fun AddIngredientSection() {
//    val ingredients = remember { mutableStateListOf("") }
//
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier.padding(16.dp)
//    ) {
//
//        ingredients.forEachIndexed { index, ingredient ->
//            TextField(
//                value = ingredient,
//                onValueChange = { ingredients[index] = it },
//                placeholder = { Text("المكون ${index + 1}") },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(vertical = 4.dp)
//            )
//        }
//
//        Button(
//            onClick = { ingredients.add("") },
//            modifier = Modifier.padding(top = 12.dp)
//        ) {
//            Icon(Icons.Default.AddCircle, contentDescription = "")
//            Text("إضافة مكون")
//        }
//    }
//}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RecipeApplicationTheme {

        Greeting("Android")
    }
}