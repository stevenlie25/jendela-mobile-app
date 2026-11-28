package com.kelompok2.jendela.feature.chatbot

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.kelompok2.jendela.BuildConfig
import com.kelompok2.jendela.R
import com.kelompok2.jendela.feature.pelatihan.JendelaHeader
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.URL
import java.net.UnknownHostException

private val DelaGreen = Color(0xFF3A6B4C)
private val DelaGold = Color(0xFFE7C777)
private val DelaSurface = Color(0xFFF8F9F8)

private data class DelaMessage(
    val text: String,
    val isUser: Boolean
)

@Composable
fun DelaAiChatScreen(
    onBack: () -> Unit,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val messages = remember {
        mutableStateListOf(
            DelaMessage(
                text = "Hai! Aku Dela, pemandu AI pribadimu. " +
                        "Apa yang ingin kamu tanyakan hari ini?",
                isUser = false
            )
        )
    }

    var inputText by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val itemCount = messages.size + if (isLoading) 1 else 0

    LaunchedEffect(itemCount) {
        if (itemCount > 0) {
            listState.animateScrollToItem(itemCount - 1)
        }
    }

    val sendMessage: () -> Unit = {
        val prompt = inputText.trim()

        if (prompt.isNotEmpty() && !isLoading) {
            messages.add(DelaMessage(prompt, isUser = true))
            inputText = ""
            isLoading = true

            scope.launch {
                try {
                    val answer = withContext(Dispatchers.IO) {
                        requestDelaAnswer(prompt)
                    }
                    messages.add(DelaMessage(answer, isUser = false))
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    messages.add(
                        DelaMessage(
                            text = delaErrorMessage(error),
                            isUser = false
                        )
                    )
                } finally {
                    isLoading = false
                }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFDFE7E2), DelaGreen)
                )
            )
    ) {
        JendelaHeader(
            selectedPage = "",
            onLogoClick = { onNavigate("dashboard") },
            onCoursesClick = { onNavigate("courses") },
            onBusinessClick = { onNavigate("business") },
            onProfileClick = { onNavigate("profile") }
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DelaSurface)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(DelaGold),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.dela_ai),
                    contentDescription = "Dela AI",
                    modifier = Modifier.size(30.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Text(
                text = "Dela AI",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleLarge,
                color = DelaGreen
            )

            TextButton(onClick = onBack) {
                Text("‹ Kembali", color = DelaGreen)
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { message ->
                DelaMessageBubble(message)
            }

            if (isLoading) {
                item {
                    DelaMessageBubble(
                        DelaMessage(
                            text = "Dela sedang mengetik…",
                            isUser = false
                        )
                    )
                }
            }
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(28.dp),
            color = DelaSurface,
            shadowElevation = 4.dp
        ) {
            Row(
                modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Tulis pesan…") },
                    maxLines = 4,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Send
                    ),
                    keyboardActions = KeyboardActions(
                        onSend = { sendMessage() }
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color(0xFF222222),
                        unfocusedTextColor = Color(0xFF222222),
                        disabledTextColor = Color.Gray,
                        focusedPlaceholderColor = Color(0xFF6E7370),
                        unfocusedPlaceholderColor = Color(0xFF6E7370),
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = DelaGreen
                    )
                )

                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .padding(12.dp)
                            .size(24.dp),
                        color = DelaGreen,
                        strokeWidth = 2.dp
                    )
                } else {
                    TextButton(
                        onClick = sendMessage,
                        enabled = inputText.isNotBlank()
                    ) {
                        Text(
                            text = "Kirim",
                            color = if (inputText.isBlank()) {
                                Color.Gray
                            } else {
                                DelaGreen
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DelaMessageBubble(message: DelaMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) {
            Arrangement.End
        } else {
            Arrangement.Start
        }
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 290.dp),
            shape = RoundedCornerShape(12.dp),
            color = if (message.isUser) DelaGold else DelaSurface
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(
                    horizontal = 14.dp,
                    vertical = 10.dp
                ),
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF222222)
            )
        }
    }
}

private class DelaRequestException(
    val statusCode: Int,
    detail: String
) : IOException(detail)

private fun requestDelaAnswer(prompt: String): String {
    val apiKey = BuildConfig.GEMINI_API_KEY.trim()
    val model = BuildConfig.GEMINI_MODEL.trim()

    require(apiKey.isNotBlank()) {
        "Kunci API Dela belum diisi pada konfigurasi lokal."
    }
    require(model.matches(Regex("[A-Za-z0-9._-]+"))) {
        "Nama model Dela belum diisi dengan benar."
    }

    val endpoint =
        "https://generativelanguage.googleapis.com/v1beta/models/" +
                "$model:generateContent"

    val connection = URL(endpoint).openConnection() as HttpURLConnection

    try {
        connection.requestMethod = "POST"
        connection.connectTimeout = 15_000
        connection.readTimeout = 60_000
        connection.doOutput = true
        connection.instanceFollowRedirects = false
        connection.setRequestProperty(
            "Content-Type",
            "application/json; charset=UTF-8"
        )
        connection.setRequestProperty("x-goog-api-key", apiKey)

        val body = JSONObject().apply {
            put(
                "contents",
                JSONArray().put(
                    JSONObject().apply {
                        put("role", "user")
                        put(
                            "parts",
                            JSONArray().put(
                                JSONObject().put("text", prompt)
                            )
                        )
                    }
                )
            )
        }

        connection.outputStream.use { output ->
            output.write(body.toString().toByteArray(Charsets.UTF_8))
        }

        val statusCode: Int = connection.responseCode
        val responseStream = if (statusCode in 200..299) {
            connection.inputStream
        } else {
            connection.errorStream
        }

        val responseText = responseStream
            ?.bufferedReader(Charsets.UTF_8)
            ?.use { it.readText() }
            .orEmpty()

        if (statusCode !in 200..299) {
            val detail = runCatching {
                JSONObject(responseText)
                    .optJSONObject("error")
                    ?.optString("message")
            }.getOrNull()
                .orEmpty()
                .ifBlank { "Permintaan ke layanan Dela gagal." }
                .replace(apiKey, "[disembunyikan]")

            throw DelaRequestException(statusCode, detail)
        }

        val response = JSONObject(responseText)
        val blockReason = response
            .optJSONObject("promptFeedback")
            ?.optString("blockReason")
            .orEmpty()

        if (
            blockReason.isNotBlank() &&
            blockReason != "BLOCK_REASON_UNSPECIFIED"
        ) {
            return "Pertanyaan belum dapat diproses. Coba ubah pertanyaan Anda."
        }

        val parts = response
            .optJSONArray("candidates")
            ?.optJSONObject(0)
            ?.optJSONObject("content")
            ?.optJSONArray("parts")

        val answer = buildString {
            if (parts != null) {
                for (index in 0 until parts.length()) {
                    val part = parts.optJSONObject(index) ?: continue

                    if (!part.optBoolean("thought", false)) {
                        append(part.optString("text"))
                    }
                }
            }
        }.trim()

        return answer.ifBlank {
            "Dela belum mendapatkan jawaban. Silakan coba lagi."
        }
    } finally {
        connection.disconnect()
    }
}

private fun delaErrorMessage(error: Exception): String {
    return when (error) {
        is DelaRequestException -> when (error.statusCode) {
            401, 403 ->
                "Akses Dela ditolak. Periksa konfigurasi API."

            404 ->
                "Model Dela belum tersedia. Periksa konfigurasi model."

            429 ->
                "Batas penggunaan Dela tercapai. Coba lagi nanti."

            in 500..599 ->
                "Layanan Dela sedang bermasalah. Coba lagi nanti."

            else ->
                "Permintaan gagal (${error.statusCode}). ${error.message}"
        }

        is SocketTimeoutException ->
            "Koneksi melewati batas waktu. Silakan coba lagi."

        is UnknownHostException ->
            "Server tidak dapat dijangkau. Periksa koneksi internet."

        is IllegalArgumentException ->
            error.message ?: "Konfigurasi Dela belum benar."

        is SecurityException ->
            "Akses internet belum diizinkan untuk aplikasi."

        is IOException ->
            "Koneksi gagal. Periksa jaringan dan coba lagi."

        else ->
            "Jawaban belum dapat diproses. Silakan coba lagi."
    }
}