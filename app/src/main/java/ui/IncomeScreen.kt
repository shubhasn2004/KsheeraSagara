package com.example.ksheerasagara.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncomeScreen(
    onBack: () -> Unit,
    viewModel: DairyViewModel
) {

    var litres by remember { mutableStateOf("") }
    var pricePerLitre by remember { mutableStateOf("") }

    val litresValue = litres.toDoubleOrNull() ?: 0.0
    val priceValue = pricePerLitre.toDoubleOrNull() ?: 0.0

    val totalAmount = litresValue * priceValue

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Milk Income") },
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // 🥛 Litres Input
            OutlinedTextField(
                value = litres,
                onValueChange = { litres = it },
                label = { Text("Milk in Litres") },
                modifier = Modifier.fillMaxWidth()
            )

            // 💰 Price Input
            OutlinedTextField(
                value = pricePerLitre,
                onValueChange = { pricePerLitre = it },
                label = { Text("Price per Litre (₹)") },
                modifier = Modifier.fillMaxWidth()
            )

            // 📊 Auto Calculation Display
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("📊 Total Income")
                    Text(
                        "₹ %.2f".format(totalAmount),
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            }

            // 💾 Save Button
            Button(
                onClick = {
                    viewModel.addIncome(litresValue, priceValue)
                    litres = ""
                    pricePerLitre = ""
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Income")
            }
        }
    }
}