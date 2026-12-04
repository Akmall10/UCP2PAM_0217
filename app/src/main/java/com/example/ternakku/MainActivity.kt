package com.example.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.ui.*
import com.example.ternakku.ui.theme.TernakKUTheme
import com.example.ternakku.viewmodel.AuthViewModel
import com.example.ternakku.viewmodel.HewanViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TernakKUTheme {
                val navController = rememberNavController()
                val authViewModel: AuthViewModel = viewModel()
                val hewanViewModel: HewanViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = Screen.Login.route
                ) {
                    composable(Screen.Login.route) {
                        LoginScreen(
                            authViewModel = authViewModel,
                            onLoginSuccess = {
                                navController.navigate(Screen.Dashboard.route) {
                                    popUpTo(Screen.Login.route) { inclusive = true }
                                }
                            },
                            onNavigateToRegister = {
                                navController.navigate(Screen.Register.route)
                            }
                        )
                    }

                    composable(Screen.Register.route) {
                        RegisterScreen(
                            authViewModel = authViewModel,
                            onRegisterSuccess = {
                                navController.popBackStack()
                            },
                            onNavigateBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    composable(Screen.Dashboard.route) {
                        DashboardScreen(
                            authViewModel = authViewModel,
                            hewanViewModel = hewanViewModel,
                            onNavigateToAdd = {
                                navController.navigate(Screen.AddEditHewan.createRoute(null))
                            },
                            onNavigateToDetail = { hewanId ->
                                navController.navigate(Screen.DetailHewan.createRoute(hewanId))
                            },
                            onLogout = {
                                navController.navigate(Screen.Login.route) {
                                    popUpTo(Screen.Dashboard.route) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(
                        route = "add_edit_hewan?hewanId={hewanId}",
                        arguments = listOf(navArgument("hewanId") { type = NavType.IntType; defaultValue = -1 })
                    ) { backStackEntry ->
                        val hewanId = backStackEntry.arguments?.getInt("hewanId")
                        AddEditHewanScreen(
                            hewanId = if (hewanId == -1) null else hewanId,
                            hewanViewModel = hewanViewModel,
                            onNavigateBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    composable(
                        route = "detail_hewan/{hewanId}",
                        arguments = listOf(navArgument("hewanId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val hewanId = backStackEntry.arguments?.getInt("hewanId") ?: 0
                        DetailHewanScreen(
                            hewanId = hewanId,
                            hewanViewModel = hewanViewModel,
                            onNavigateBack = {
                                navController.popBackStack()
                            },
                            onNavigateToEdit = { id ->
                                navController.navigate(Screen.AddEditHewan.createRoute(id))
                            }
                        )
                    }
                }
            }
        }
    }
}
