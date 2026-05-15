package com.example.ksheerasagara.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplashScreen(
    onLanguageSelected: (String) -> Unit
) {

    Scaffold { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "🌾 Ksheera-Sagara",
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Select Language",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = { onLanguageSelected("en") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("English")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { onLanguageSelected("kn") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("ಕನ್ನಡ (Kannada)")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { onLanguageSelected("hi") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("हिंदी (Hindi)")
            }
        }
    }
}

