package com.mirzosmm.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MirzoSMM() }
    }
}

@Composable
fun MirzoSMM() {
    var page by remember { mutableStateOf("Bosh sahifa") }

    val green = Color(0xFF39FF75)
    val dark = Color(0xFF090D0B)

    MaterialTheme(colorScheme = darkColorScheme(primary = green)) {
        Column(
            Modifier.fillMaxSize()
                .background(dark)
                .padding(16.dp)
        ) {
            Text("MIRZO SMM", color = green,
                fontSize = 28.sp, fontWeight = FontWeight.Bold)

            Text("SMM xizmatlari platformasi", color = Color.White)

            Spacer(Modifier.height(25.dp))

            Text(page, color = green, fontSize = 24.sp)

            Spacer(Modifier.height(15.dp))

            when (page) {
                "Bosh sahifa" -> Text(
                    "Xush kelibsiz!\n\nBalansingiz: 0 UZS\nMinimal to‘ldirish: 5 000 UZS",
                    color = Color.White
                )
                "Xizmatlar" -> Text(
                    "Instagram\nTelegram\nTikTok\nYouTube\nFacebook\nThreads\nTelegram Premium",
                    color = Color.White
                )
                "Buyurtmalar" -> Text("Buyurtmalaringiz", color = Color.White)
                "Balans" -> Text("Balans: 0 UZS\nClick va Payme", color = Color.White)
                "Profil" -> Text("Mening profilim", color = Color.White)
                "Yordam" -> Text("Yordam xizmati", color = Color.White)
            }

            Spacer(Modifier.weight(1f))

            listOf(
                "Bosh sahifa", "Xizmatlar", "Buyurtmalar",
                "Balans", "Profil", "Yordam"
            ).forEach { item ->
                TextButton(onClick = { page = item }) {
                    Text(item, color = green)
                }
            }
        }
    }
}
