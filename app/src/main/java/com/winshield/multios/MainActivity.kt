package com.winshield.multios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                WinShieldHome()
            }
        }
    }
}

@Composable
fun WinShieldHome() {
    var status by remember {
        mutableStateOf("Siap melakukan pemeriksaan")
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🛡 WinShield MultiOS",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = status)

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    status = "Fitur pemindaian belum diaktifkan"
                }
            ) {
                Text("Mulai Pemindaian")
            }
        }
    }
}
