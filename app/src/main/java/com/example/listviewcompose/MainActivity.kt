package com.example.listviewcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeGestures
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

data class User(
    val id: Int,
    val name: String,
    val email: String
)

class MainActivity : ComponentActivity() {
    private val userViewModel by viewModels<UserViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppScreen(userViewModel)

        }
    }
}

@Composable
fun AppScreen(viewModel: UserViewModel) {
    var currentScreen by remember { mutableStateOf("form") }

    when (currentScreen) {
        "form" -> UserFormScreen(
            viewModel = viewModel,
            onSubmit = { currentScreen = "list" }
        )
        "list" -> UserListScreen(
            viewModel = viewModel,
            onFabClick = { currentScreen = "form" }
        )
    }
}

/*
@Composable
fun AppNavigator(
    viewModel: UserViewModel) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "form") {
        composable("form") {
            UserFormScreen(navController, viewModel)
        }
        composable("list") {
            UserListScreen(navController, viewModel)
        }
    }
}
*/




