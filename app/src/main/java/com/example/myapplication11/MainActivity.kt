package com.example.myapplication11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    var screen by remember { mutableStateOf("menu") }

    when (screen) {
        "menu" -> MenuScreen(
            onPathway1 = { screen = "p1" },
            onPathway2 = { screen = "p2" },
            onDictionary = { screen = "dict" }
        )
        "p1" -> Pathway1Screen { screen = "menu" }
        "p2" -> Pathway2Screen { screen = "menu" }
        "dict" -> DictionaryScreen { screen = "menu" }
    }
}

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
    Greeting("Android")
}