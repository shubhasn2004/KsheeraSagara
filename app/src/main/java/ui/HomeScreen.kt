package com.example.ksheerasagara.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onAddIncome: () -> Unit,
    onAddExpense: () -> Unit,
    onOpenReport: () -> Unit
) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("🌾 Ksheera-Sagara Dashboard")
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF2E7D32), // green header
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 💰 HEADER CARD
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE8F5E9)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("💰 Dairy Finance System",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFF1B5E20)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Track Income • Expenses • Profit/Loss",
                        color = Color.DarkGray
                    )
                }
            }

            // ➕ INCOME BUTTON
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFBBDEFB) // light blue
                ),
                onClick = onAddIncome
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("➕ Add Daily Income",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text("Milk / Fat / Quantity")
                }
            }

            // ➖ EXPENSE BUTTON
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFCDD2) // light red
                ),
                onClick = onAddExpense
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("➖ Add Expense",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text("Feed / Medicine / Labor")
                }
            }

            // 📊 REPORT BUTTON
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFF9C4) // light yellow
                ),
                onClick = onOpenReport
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("📊 Monthly Report",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text("Profit / Loss Analysis")
                }
            }
        }
    }
}