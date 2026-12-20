
package com.elitroyal.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF101010)
private val Gold = Color(0xFFD4AF37)
private val White = Color(0xFFFFFFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MessengerApp()
        }
    }
}

@Composable
fun MessengerApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Black)
                .padding(20.dp)
        ) {
            Text(
                "ELIT ROYAL",
                color = Gold,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "MESSENGER",
                color = White,
                fontSize = 14.sp,
                letterSpacing = 4.sp
            )

            Spacer(Modifier.height(30.dp))

            Text(
                when (selectedTab) {
                    0 -> "Sohbetler"
                    1 -> "Personel"
                    else -> "Ayarlar"
                },
                color = Gold,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            when (selectedTab) {
                0 -> WelcomeCard()
                1 -> WelcomeCard("Personel yönetimi")
                else -> WelcomeCard("Uygulama ayarları")
            }

            Spacer(Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("Sohbetler", "Personel", "Ayarlar")
                    .forEachIndexed { index, title ->
                        TextButton(onClick = { selectedTab = index }) {
                            Text(
                                title,
                                color = if (selectedTab == index) Gold else White
                            )
                        }
                    }
            }
        }
    }
}

@Composable
fun WelcomeCard(title: String = "Hoş geldiniz") {
    Surface(
        color = Color(0xFF202020),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(20.dp)) {
            Text(title, color = Gold, fontSize = 20.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                "ELIT ROYAL HOTEL çalışanları için güvenli iletişim.",
                color = White,
                fontSize = 14.sp
            )
        }
    }
}

