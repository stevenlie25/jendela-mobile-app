package com.kelompok2.jendela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import com.kelompok2.jendela.feature.pelatihan.LoginScreen
import com.kelompok2.jendela.feature.pelatihan.RegisterScreen
import com.kelompok2.jendela.ui.theme.JendelaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            JendelaTheme {
                var showRegister by remember { mutableStateOf(false) }
                var message by remember { mutableStateOf("") }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        if (showRegister) {
                            RegisterScreen(
                                onRegister = { _, _ ->
                                    message = "Penyimpanan akun akan kita sambungkan berikutnya."
                                },
                                onLoginClick = {
                                    message = ""
                                    showRegister = false
                                }
                            )
                        } else {
                            LoginScreen(
                                onLogin = { _, _ ->
                                    message = "Pemeriksaan akun akan kita sambungkan berikutnya."
                                },
                                onRegisterClick = {
                                    message = ""
                                    showRegister = true
                                }
                            )
                        }
                    }

                    if (message.isNotEmpty()) {
                        Text(
                            text = message,
                            color = Color(0xFF386B4E),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}