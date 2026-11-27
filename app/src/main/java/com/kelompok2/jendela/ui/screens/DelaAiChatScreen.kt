package com.kelompok2.jendela.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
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

// HANYA untuk pengujian lokal. Jangan unggah key ke GitHub.
private const val GEMINI_API_KEY = "AIzaSyBMeKw7vCwa47Ze7rEy6-KFsKnKuQo-Ksw"

// Ganti jika project kamu menggunakan model lain yang mendukung generateContent.
private const val GEMINI_MODEL = "gemini-3.5-flash-lite"

private val JendelaGreen = Color(0xFF3F6B4E)
private val HeaderTan = Color(0xFFC9B97D)
private val HeaderGreen = Color(0xFF477555)
private val TitleBarGray = Color(0xFFD6D6D6)
private val AvatarGold = Color(0xFFE8C46A)
private val BubbleWhite = Color(0xFFF8F9FC)
private val ChatTop = Color(0xFFE4EAE6)
private val ChatBottom = Color(0xFF3F6B4D)

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: String = "Baru saja"
)

@Composable
fun DelaAiChatScreen(navController: NavController) {
    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                text = "Hai! Aku Dela, pemandu AI pribadimu. " +
                        "Butuh bimbingan cepat atau bantuan navigasi fitur? " +
                        "Tulis pertanyaanmu di sini, ya!",
                isUser = false
            )
        )
    }

    var inputText by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(messages.size, isLoading) {
        // Item awal + pesan + indikator loading + item akhir.
        val lastIndex = messages.size + 1 + if (isLoading) 1 else 0
        listState.animateScrollToItem(lastIndex)
    }

    val sendMessage: () -> Unit = {
        if (inputText.isNotBlank() && !isLoading) {
            val prompt = inputText.trim()

            messages.add(ChatMessage(text = prompt, isUser = true))
            inputText = ""
            isLoading = true

            coroutineScope.launch {
                try {
                    val response = withContext(Dispatchers.IO) {
                        callGeminiRestApi(
                            prompt = prompt,
                            credential = GEMINI_API_KEY
                        )
                    }

                    messages.add(
                        ChatMessage(text = response, isUser = false)
                    )
                } catch (e: CancellationException) {
                    // Jangan ubah pembatalan coroutine menjadi pesan error.
                    throw e
                } catch (e: Exception) {
                    messages.add(
                        ChatMessage(
                            text = geminiErrorMessage(e),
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
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(ChatTop, ChatBottom))
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(HeaderTan, HeaderGreen)
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .statusBarsPadding()
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Jendela",
                    color = JendelaGreen,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.weight(1f)
                )

                // Isi rute sesuai navigasi aplikasi kamu.
                TopNavItem("Courses") { }
                TopNavItem("Business") { }
                TopNavItem("Profile") { }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(TitleBarGray)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DelaAvatar(size = 46)

            Text(
                text = "Dela AI",
                color = JendelaGreen,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp)
            )

            IconButton(
                onClick = { navController.popBackStack() }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Tutup",
                    tint = Color(0xFF222222),
                    modifier = Modifier.size(36.dp)
                )
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(messages) { message ->
                ChatBubble(message)
            }

            if (isLoading) {
                item {
                    ChatBubble(
                        ChatMessage(
                            text = "Dela sedang mengetik...",
                            isUser = false
                        )
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        Surface(
            shape = RoundedCornerShape(28.dp),
            color = BubbleWhite,
            shadowElevation = 8.dp,
            modifier = Modifier
                .navigationBarsPadding()
                .imePadding()
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 12.dp, end = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color.Black),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.KeyboardArrowUp,
                        contentDescription = "Unggah",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }

                TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier
                        .weight(1f)
                        .onPreviewKeyEvent { event ->
                            // Enter = kirim, Shift + Enter = baris baru.
                            if (
                                event.key == Key.Enter &&
                                !event.isShiftPressed
                            ) {
                                if (event.type == KeyEventType.KeyDown) {
                                    sendMessage()
                                }
                                true
                            } else {
                                false
                            }
                        },
                    placeholder = {
                        Text(
                            text = "Type a message",
                            color = Color(0xFF6B6B6B),
                            fontSize = 17.sp
                        )
                    },
                    maxLines = 4,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent
                    ),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Send
                    ),
                    keyboardActions = KeyboardActions(
                        onSend = { sendMessage() }
                    )
                )

                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .size(22.dp),
                        strokeWidth = 2.dp,
                        color = JendelaGreen
                    )
                } else if (inputText.isNotBlank()) {
                    IconButton(onClick = { sendMessage() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Kirim",
                            tint = JendelaGreen
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TopNavItem(label: String, onClick: () -> Unit) {
    Text(
        text = label,
        color = Color.White,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(start = 18.dp)
    )
}

@Composable
private fun DelaAvatar(size: Int) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(AvatarGold),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Filled.Face,
            contentDescription = "Dela AI",
            tint = Color(0xFF1B1B1B),
            modifier = Modifier.size((size * 0.6f).dp)
        )
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) {
            Arrangement.End
        } else {
            Arrangement.Start
        },
        verticalAlignment = Alignment.Top
    ) {
        if (!message.isUser) {
            DelaAvatar(size = 30)
            Spacer(modifier = Modifier.width(10.dp))
        }

        Box(
            modifier = Modifier
                .widthIn(max = if (message.isUser) 280.dp else 290.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    if (message.isUser) AvatarGold else BubbleWhite
                )
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Text(
                text = message.text,
                color = Color(0xFF1B1B1B),
                fontSize = 16.sp,
                lineHeight = 21.sp
            )
        }
    }
}

private class GeminiApiException(
    val httpCode: Int,
    val apiStatus: String,
    val detail: String
) : IOException(detail)

// Fungsi blocking: panggil melalui Dispatchers.IO.
fun callGeminiRestApi(
    prompt: String,
    credential: String
): String {
    val apiKey = credential.trim()

    require(apiKey.isNotEmpty()) {
        "Isi GEMINI_API_KEY dengan API key atau token yang valid."
    }

    require(apiKey.none { it.isWhitespace() }) {
        "API key mengandung spasi atau baris baru. Salin ulang key utuh."
    }

    val urlStr = "https://generativelanguage.googleapis.com/v1beta/models/$GEMINI_MODEL:generateContent"
    val url = URL(if (apiKey.startsWith("AIza")) "$urlStr?key=$apiKey" else urlStr)

    val connection = url.openConnection() as HttpURLConnection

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

        if (!apiKey.startsWith("AIza")) {
            connection.setRequestProperty("Authorization", "Bearer $apiKey")
        }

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
            output.write(
                body.toString().toByteArray(Charsets.UTF_8)
            )
        }

        val code = connection.responseCode

        val responseStream = if (code in 200..299) {
            connection.inputStream
        } else {
            connection.errorStream
        }

        val responseText = responseStream?.bufferedReader(
            Charsets.UTF_8
        )?.use { it.readText() }.orEmpty()

        if (code !in 200..299) {
            val error = runCatching {
                JSONObject(responseText).optJSONObject("error")
            }.getOrNull()

            // Hindari menampilkan key jika server mengulangnya di error.
            val detail = (
                    error?.optString("message")
                        ?.takeIf { it.isNotBlank() }
                        ?: "Server tidak memberikan detail error."
                    ).replace(apiKey, "[API KEY DISEMBUNYIKAN]")

            throw GeminiApiException(
                httpCode = code,
                apiStatus = error?.optString("status").orEmpty(),
                detail = detail
            )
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
            return "Permintaan tidak diproses oleh Gemini " +
                    "($blockReason). Coba ubah pertanyaanmu."
        }

        val candidate = response
            .optJSONArray("candidates")
            ?.optJSONObject(0)

        val parts = candidate
            ?.optJSONObject("content")
            ?.optJSONArray("parts")

        val answer = buildString {
            if (parts != null) {
                for (index in 0 until parts.length()) {
                    val part = parts.optJSONObject(index) ?: continue

                    // Abaikan bagian pemikiran internal, jika ada.
                    if (!part.optBoolean("thought", false)) {
                        append(part.optString("text", ""))
                    }
                }
            }
        }.trim()

        if (answer.isNotEmpty()) {
            return answer
        }

        val finishReason = candidate
            ?.optString("finishReason")
            .orEmpty()

        return if (finishReason.isNotBlank()) {
            "Gemini tidak mengembalikan teks jawaban. " +
                    "Status: $finishReason."
        } else {
            "Gemini mengembalikan respons kosong. Coba ulangi pertanyaan."
        }
    } finally {
        connection.disconnect()
    }
}

private fun geminiErrorMessage(error: Exception): String {
    return when (error) {
        is GeminiApiException -> {
            val explanation = when (error.httpCode) {
                400 -> "Permintaan ditolak. Periksa detail dari Google."
                401 -> "Autentikasi gagal. Periksa API key."
                403 -> "Akses ditolak. Periksa status key dan izin project."
                404 -> "Model atau endpoint tidak ditemukan. " +
                        "Periksa GEMINI_MODEL."
                429 -> "Kuota atau batas permintaan tercapai. " +
                        "Periksa Usage di Google AI Studio."
                in 500..599 -> "Layanan Gemini sedang bermasalah. " +
                        "Coba lagi nanti."
                else -> "Permintaan ke Gemini gagal."
            }

            buildString {
                append(explanation)
                append("\n\nHTTP: ${error.httpCode}")

                if (error.apiStatus.isNotBlank()) {
                    append("\nStatus: ${error.apiStatus}")
                }

                append("\nDetail: ${error.detail}")
            }
        }

        is SocketTimeoutException ->
            "Koneksi ke Gemini melewati batas waktu. Coba lagi."

        is UnknownHostException ->
            "Alamat server Gemini tidak dapat ditemukan. " +
                    "Periksa koneksi internet atau DNS."

        is IllegalArgumentException ->
            error.message ?: "Konfigurasi API belum benar."

        is SecurityException ->
            "Akses jaringan ditolak. Periksa izin INTERNET " +
                    "di AndroidManifest.xml."

        is IOException ->
            "Koneksi ke Gemini gagal. Periksa jaringan dan coba lagi."

        else ->
            "Respons Gemini tidak dapat diproses " +
                    "(${error.javaClass.simpleName})."
    }
}