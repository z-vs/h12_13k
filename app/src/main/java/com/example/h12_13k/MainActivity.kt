package com.example.h12_13k

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.h12_13k.ui.theme.h12_13kTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            h12_13kTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "menu") {
        composable("menu") { MenuScreen(
            onTask12Click = { navController.navigate("task12") },
            onTask13Click = { navController.navigate("task13") }
        ) }
        composable("task12") { AnimalScreen() }
        composable("task13") { CurrencyScreen() }
    }
}

@Composable
fun MenuScreen(onTask12Click: () -> Unit, onTask13Click: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = onTask12Click, modifier = Modifier.padding(16.dp)) {
            Text("Задание 12: Животные (Cold Flow)")
        }
        Button(onClick = onTask13Click, modifier = Modifier.padding(16.dp)) {
            Text("Задание 13: Валюта (StateFlow)")
        }
    }
}