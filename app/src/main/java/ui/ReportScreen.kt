package com.example.ksheerasagara.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(
    viewModel: DairyViewModel,
    onBack: () -> Unit
) {

    val month = viewModel.currentMonth()
    val year = viewModel.currentYear()

    val income = viewModel.totalIncomeForMonth(month, year)
    val expense = viewModel.totalExpenseForMonth(month, year)
    val profit = viewModel.profitForMonth(month, year)

    val isProfit = profit >= 0

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Monthly Report") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("💰 Monthly Income")
                    Text("₹ %.2f".format(income))
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("💸 Monthly Expense")
                    Text("₹ %.2f".format(expense))
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor =
                        if (isProfit)
                            MaterialTheme.colorScheme.primaryContainer
                        else
                            MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(
                    Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(if (isProfit) "📈 PROFIT" else "📉 LOSS")

                    Text(
                        "₹ %.2f".format(profit),
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            }
        }
    }
}