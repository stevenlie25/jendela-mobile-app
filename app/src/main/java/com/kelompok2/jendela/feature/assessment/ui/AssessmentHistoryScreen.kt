package com.kelompok2.jendela.feature.assessment.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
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

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(JendelaColors.Surface),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Riwayat evaluasi",
                style = MaterialTheme.typography.headlineMedium,
                color = JendelaColors.Primary
            )
        }

        if (history == null) {
            item {
                Text("Memuat riwayat…", color = JendelaColors.Muted)
            }
        } else {
            item {
                Text(
                    text = "${completedMonths.size} dari 12 evaluasi bulanan sudah Anda isi.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = JendelaColors.Body
                )
            }

            items(items = (1..12).toList(), key = { month -> month }) { month ->
                val completed = month in completedMonths
                val action = if (completed) "Lihat hasil" else "Isi evaluasi"

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(JendelaShape.CardElevation, JendelaShape.Card)
                        .clip(JendelaShape.Card)
                        .background(JendelaColors.Surface)
                        .clickable(
                            role = Role.Button,
                            onClickLabel = "$action bulan $month",
                            onClick = { onOpenMonth(month) }
                        )
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Bulan $month",
                            style = MaterialTheme.typography.titleMedium,
                            color = JendelaColors.Forest
                        )
                        Text(
                            text = if (completed) "Sudah Anda isi" else "Belum Anda isi",
                            style = MaterialTheme.typography.bodySmall,
                            color = JendelaColors.Muted
                        )
                    }

                    Text(
                        text = action,
                        style = MaterialTheme.typography.labelLarge,
                        color = JendelaColors.Primary
                    )
                }
            }
        }
    }
}