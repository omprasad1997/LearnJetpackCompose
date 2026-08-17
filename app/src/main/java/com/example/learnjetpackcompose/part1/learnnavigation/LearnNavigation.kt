package com.example.learnjetpackcompose.part1.learnnavigation

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class LearnNavigation : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            //2 - NavHost
            //Defines nav graph, start & composable destinations
            NavHost(
                navController = navController,
                startDestination = "first"
            ) {
                //Defines the "first" composable destination
                composable("first") {
                    FirstScreen(navController)
                }
                //Defines the "second" composable destination
                composable(
                    route = "second/{userName}?age={age}",
                    arguments = listOf(
                        //passed list of named nav args
                        navArgument("userName") {
                            //type of argument
                            type = NavType.StringType
                        },

                        navArgument("age") {
                            //type of argument
                            type = NavType.StringType
                            defaultValue = "30"
                            nullable = true
                        }
                    )
                ) { backStackEntry ->
                    SecondScreen(
                        navController,
                        backStackEntry.arguments?.get("userName").toString(),
                        backStackEntry.arguments?.get("age").toString()
                    )
                }
            }
        }
    }
}


@Composable
fun FirstScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(50.dp)) {
        Text(text = "This is first screen")

        var enteredText by remember {
            mutableStateOf("")
        }

        var enteredText2 by remember {
            mutableStateOf("")
        }

        TextField(
            value = enteredText,
            onValueChange = { enteredText = it },
            label = { Text(text = "Enter your name") }
        )

        TextField(
            value = enteredText2,
            onValueChange = { enteredText2 = it },
            label = { Text(text = "Enter your Age") }
        )

        Button(onClick = {

            //Passing the entered text as argument
            navController.navigate("second/$enteredText?age=$enteredText2")
        }) {
            Text("Go to 2nd Screen")
        }
    }
}

@Composable
fun SecondScreen(navController: NavHostController, userName: String, age:String) {
    Column(modifier = Modifier.padding(50.dp)) {
        Text(text = "Welcome $userName, Your age is $age")

        Button(onClick = {
            navController.navigateUp()
        }) {
            Text("Go to 1st Screen")
        }
    }
}
