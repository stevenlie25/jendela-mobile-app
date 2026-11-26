package com.kelompok2.jendela.feature.pelatihan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TrainingDetailScreen(
    training: Training,
    isEnrolled: Boolean,
    onBack: () -> Unit,
    onEnroll: () -> Unit
) {
    val green = Color(0xFF3A6B4C)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9F8))
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFFE7C777), green)
                    )
                )
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            TextButton(onClick = onBack) {
                Text("← Kembali", color = Color.White)
            }
        }

        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "Detail Pelatihan",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = green
            )

            Spacer(modifier = Modifier.height(18.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = training.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = training.organizer,
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )
                    Text("Lokasi: ${training.location}", color = Color.Black)
                    Text(
                        "Tanggal: ${training.startDate} – ${training.endDate}",
                        color = Color.Black
                    )
                    Text("Kuota: ${training.quota} peserta", color = Color.Black)
                    Text("Keterampilan: ${training.skill}", color = green)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Tentang pelatihan",
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(training.description, color = Color.DarkGray)

                    Button(
                        onClick = onEnroll,
                        enabled = !isEnrolled,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = green,
                            disabledContainerColor = green.copy(alpha = 0.6f),
                            disabledContentColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (isEnrolled) "Sudah terdaftar" else "Daftar pelatihan")
                    }
                }
            }
        }
    }
}