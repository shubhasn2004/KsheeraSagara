package com.example.ksheerasagara

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ksheerasagara.ui.*
import com.google.firebase.database.FirebaseDatabase

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Firebase Test Connection
        val database = FirebaseDatabase.getInstance()
        val myRef = database.getReference("message")

        myRef.setValue("Firebase Connected Successfully")

        setContent {
            KsheeraApp()
        }
    }
}

@Composable
fun KsheeraApp() {

    val navController = rememberNavController()

    // ✅ Shared ViewModel
    val viewModel = remember { DairyViewModel() }

    MaterialTheme {

        NavHost(
            navController = navController,
            startDestination = "splash"
        ) {

            // 🌍 Splash Screen
            composable("splash") {
                SplashScreen(
                    onLanguageSelected = {
                        navController.navigate("home") {
                            popUpTo("splash") {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            // 🏠 Home Screen
            composable("home") {
                HomeScreen(
                    onAddIncome = {
                        navController.navigate("income")
                    },
                    onAddExpense = {
                        navController.navigate("expense")
                    },
                    onOpenReport = {
                        navController.navigate("report")
                    }
                )
            }

            // 🥛 Income Screen
            composable("income") {
                IncomeScreen(
                    onBack = {
                        navController.popBackStack()
                    },
                    viewModel = viewModel
                )
            }

            // 💸 Expense Screen
            composable("expense") {
                ExpenseScreen(
                    onBack = {
                        navController.popBackStack()
                    },
                    viewModel = viewModel
                )
            }

            // 📊 Report Screen
            composable("report") {
                ReportScreen(
                    viewModel = viewModel,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}