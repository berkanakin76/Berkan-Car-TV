package com.berkancar.tv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.compose.ui.viewinterop.AndroidView
import android.net.Uri

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BerkanCarTV()
        }
    }
}

private val Black = Color(0xFF101014)
private val Red = Color(0xFFE53935)
private val White = Color(0xFFFFFFFF)

@Composable
fun BerkanCarTV() {
    var server by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var playlist by remember { mutableStateOf("") }
    var streamUrl by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Berkan Car TV'ye hoş geldiniz") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Black)
                .padding(16.dp)
        ) {
            Text(
                "BERKAN CAR TV",
                color = Red,
                fontSize = 27.sp
            )
            Text(
                "IPTV • TV • YouTube",
                color = White,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(20.dp))

            Text("Xtream Codes", color = Red, fontSize = 20.sp)

            OutlinedTextField(
                value = server,
                onValueChange = { server = it },
                label = { Text("Sunucu adresi", color = White) },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Kullanıcı adı", color = White) },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Şifre", color = White) },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val base = server.trim().trimEnd('/')
                    val url = "$base/player_api.php?username=$username&password=$password"
                    message = if (base.isNotEmpty() && username.isNotEmpty() && password.isNotEmpty()) {
                        "Bağlantı adresi hazır: $url"
                    } else {
                        "Lütfen sunucu ve giriş bilgilerini doldurun."
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Red),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("IPTV'YE BAĞLAN", color = White)
            }

            Spacer(Modifier.height(20.dp))

            Text("M3U oynatma", color = Red, fontSize = 20.sp)
            OutlinedTextField(
                value = playlist,
                onValueChange = { playlist = it },
                label = { Text("M3U bağlantısı", color = White) },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    streamUrl = playlist.trim()
                    message = if (streamUrl.startsWith("http")) {
                        "M3U bağlantısı alındı. Oynatmak için adresi kontrol edin."
                    } else {
                        "Geçerli bir M3U bağlantısı girin."
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Red),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("M3U AÇ", color = White)
            }

            Spacer(Modifier.height(16.dp))
            Text(message, color = White, fontSize = 13.sp)

            Button(
                onClick = {
                    val intent = android.content.Intent(
                        android.content.Intent.ACTION_VIEW,
                        Uri.parse("https://www.youtube.com")
                    )
                    // YouTube resmi sayfasını açar.
                    // Telefon ekranında veya araç dışında kullanın.
                },
                colors = ButtonDefaults.buttonColors(containerColor = Red),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("YOUTUBE", color = White)
            }
        }
    }
}
