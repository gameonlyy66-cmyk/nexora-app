
package com.nexora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090912)
private val CardColor = Color(0xFF171526)
private val Violet = Color(0xFF9B7BFF)
private val White = Color(0xFFF5F2FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NexoraApp()
        }
    }
}

@Composable
fun NexoraApp() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(22.dp)
        ) {
            Text(
                text = "NEXORA",
                color = Violet,
                fontSize = 27.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Financial Intelligence",
                color = White,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(32.dp))

            Text(
                text = "Total Balance",
                color = Color.LightGray
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Rp 12.500.000",
                color = White,
                fontSize = 32.sp
            )

            Spacer(Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardColor
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        "Financial Overview",
                        color = White,
                        fontSize = 18.sp
                    )

                    Spacer(Modifier.height(20.dp))

                    Text("Income", color = Color.LightGray)

                    Text(
                        "+ Rp 5.000.000",
                        color = Color(0xFF70E5B0),
                        fontSize = 20.sp
                    )

                    Spacer(Modifier.height(15.dp))

                    Text("Expenses", color = Color.LightGray)

                    Text(
                        "- Rp 2.500.000",
                        color = Color(0xFFFF7B91),
                        fontSize = 20.sp
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Welcome to your financial future.",
                color = Violet
            )
        }
    }
}

