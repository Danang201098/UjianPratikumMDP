package com.example.mdpbooks

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mdpbooks.ui.screen.*
import com.example.mdpbooks.vm.AuthViewModel

sealed class Route(val route: String) {
    data object Login: Route("login")
    data object Register: Route("register")
    data object Home: Route("home")
    data object BookForm: Route("book_form?bookId={bookId}")
}

@Composable
fun NavGraph(authVm: AuthViewModel) {
    val nav = rememberNavController()

    val start = if (authVm.isLoggedInState.value) Route.Home.route else Route.Login.route

    NavHost(navController = nav, startDestination = start) {
        composable(Route.Login.route) {
            LoginScreen(authVm,
                onLoggedIn = { nav.navigate(Route.Home.route) { popUpTo(Route.Login.route) { inclusive = true } } },
                onGoRegister = { nav.navigate(Route.Register.route) }
            )
        }
        composable(Route.Register.route) {
            RegisterScreen(authVm,
                onRegistered = { nav.popBackStack() }
            )
        }
        composable(Route.Home.route) {
            HomeScreen(
                onAdd = { nav.navigate("book_form?bookId=-1") },
                onEdit = { id -> nav.navigate("book_form?bookId=$id") },
                onLogout = {
                    authVm.logout()
                    nav.navigate(Route.Login.route) { popUpTo(Route.Home.route) { inclusive = true } }
                }
            )
        }
        composable("book_form?bookId={bookId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("bookId")?.toLongOrNull() ?: -1L
            BookFormScreen(bookId = id, onDone = { nav.popBackStack() })
        }
    }
}
