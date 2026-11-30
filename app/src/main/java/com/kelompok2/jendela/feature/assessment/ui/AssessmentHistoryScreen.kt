package com.kelompok2.jendela.feature.assessment.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kelompok2.jendela.feature.assessment.model.Assessment
import com.kelompok2.jendela.ui.theme.JendelaColors
import com.kelompok2.jendela.ui.theme.JendelaShape

@Composable
fun AssessmentHistoryScreen(
    history: List<Assessment>?,
    onOpenMonth: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val completedMonths = history.orEmpty().map { it.month }.toSet()
    val cardShape = RoundedCornerShape(10.dp)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(JendelaColors.Surface),
        contentPadding = PaddingValues(
            start = 24.dp,
            end = 24.dp,
            top = 8.dp,
            bottom = 96.dp
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Riwayat Evaluasi",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 23.sp,
                    color = JendelaColors.Primary
                )

                Text(
                    text = if (history == null) {
                        "Memuat riwayat evaluasi…"
                    } else {
                        "${completedMonths.size} dari 12 evaluasi bulanan sudah Anda isi."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 13.sp,
                    color = JendelaColors.Body
                )
            }
        }

        if (history != null) {
            items(
                items = (1..12).toList(),
                key = { month -> month }
            ) { month ->
                val completed = month in completedMonths
                val status = if (completed) "Sudah diisi" else "Belum diisi"
                val action = if (completed) "Lihat hasil" else "Isi evaluasi"

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(4.dp, cardShape)
                        .clip(cardShape)
                        .background(JendelaColors.White)
                        .clickable(
                            role = Role.Button,
                            onClickLabel = "$action bulan $month",
                            onClick = { onOpenMonth(month) }
                        )
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Bulan $month",
                            style = MaterialTheme.typography.titleMedium,
                            color = JendelaColors.Heading
                        )

                        Text(
                            text = status,
                            modifier = Modifier
                                .background(
                                    color = if (completed) {
                                        JendelaColors.Mint
                                    } else {
                                        JendelaColors.Inactive
                                    },
                                    shape = JendelaShape.Capsule
                                )
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = if (completed) {
                                JendelaColors.Forest
                            } else {
                                JendelaColors.Body
                            }
                        )
                    }

                    Text(
                        text = "$action ›",
                        style = MaterialTheme.typography.labelLarge,
                        color = JendelaColors.Primary
                    )
                }
            }
        }
    }
}