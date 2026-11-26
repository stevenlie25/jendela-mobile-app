package com.kelompok2.jendela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kelompok2.jendela.data.account.AccountRepository
import com.kelompok2.jendela.data.local.JendelaDatabase
import com.kelompok2.jendela.feature.auth.LoginScreen
import com.kelompok2.jendela.feature.auth.RegisterScreen
import com.kelompok2.jendela.data.account.UserAccount
import com.kelompok2.jendela.ui.theme.JendelaTheme
import kotlinx.coroutines.launch
import androidx.compose.material3.CircularProgressIndicator

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            JendelaTheme {
                val repository = remember {
                    AccountRepository(
                        JendelaDatabase
                            .getInstance(applicationContext)
                            .userAccountDao()
                    )
                }
                val scope = rememberCoroutineScope()

                var showRegister by remember { mutableStateOf(false) }
                var currentAccount by remember { mutableStateOf<UserAccount?>(null) }
                var message by remember { mutableStateOf("") }
                var busy by remember { mutableStateOf(false) }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                ) {
                    when {
                        currentAccount != null -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                                    .padding(32.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text("Berhasil masuk sebagai:")
                                Text(currentAccount!!.email)
                                Button(
                                    onClick = {
                                        currentAccount = null
                                        message = ""
                                        showRegister = false
                                    }
                                ) {
                                    Text("Keluar")
                                }
                            }
                        }

                        showRegister -> {
                            androidx.compose.foundation.layout.Box(
                                modifier = Modifier.weight(1f)
                            ) {
                                RegisterScreen(
                                    onRegister = { email, password ->
                                        if (!busy) {
                                            busy = true
                                            message = ""
                                            scope.launch {
                                                val result = repository.register(email, password)
                                                busy = false
                                                result.onSuccess { account ->
                                                    currentAccount = account
                                                }.onFailure { error ->
                                                    message = error.message
                                                        ?: "Pendaftaran gagal"
                                                }
                                            }
                                        }
                                    },
                                    onLoginClick = {
                                        message = ""
                                        showRegister = false
                                    }
                                )
                            }
                        }

                        else -> {
                            androidx.compose.foundation.layout.Box(
                                modifier = Modifier.weight(1f)
                            ) {
                                LoginScreen(
                                    onLogin = { email, password ->
                                        if (!busy) {
                                            busy = true
                                            message = ""
                                            scope.launch {
                                                val result = repository.login(email, password)
                                                busy = false
                                                result.onSuccess { account ->
                                                    currentAccount = account
                                                }.onFailure { error ->
                                                    message = error.message
                                                        ?: "Login gagal"
                                                }
                                            }
                                        }
                                    },
                                    onRegisterClick = {
                                        message = ""
                                        showRegister = true
                                    }
                                )
                            }
                        }
                    }
                    if (busy) {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.CenterHorizontally),
                            color = Color(0xFF3A6B4C)
                        )
                        Text(
                            text = "Sedang memproses...",
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp)
                        )
                    }

                    if (message.isNotEmpty()) {
                        Text(
                            text = message,
                            color = Color(0xFFB3261E),
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}