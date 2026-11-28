package com.kelompok2.jendela.feature.jobmatching

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun JobCard(
    job: Job,
    isEligible: Boolean,
    isApplied: Boolean,
    onClick: () -> Unit
) {
    val cardShape = RoundedCornerShape(10.dp)
    val green = Color(0xFF3A6B4C)
    val gold = Color(0xFFE7C777)
    val positiveStatus = isEligible || isApplied

    val status = when {
        isApplied -> "Sudah dipilih"
        isEligible -> "Memenuhi syarat"
        else -> "Kursus belum terpenuhi"
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, cardShape)
            .clip(cardShape)
            .background(Color.White)
            .clickable(
                role = Role.Button,
                onClickLabel = "Lihat detail ${job.title}",
                onClick = onClick
            )
            .height(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .width(72.dp)
                .fillMaxHeight()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(gold, green)
                    )
                )
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = job.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Text(
                text = job.company,
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray
            )

            Text(
                text = "Lokasi: ${job.location}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray
            )

            Text(
                text = "Gaji: ${job.salary}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray
            )

            if (job.requiredCourseNames.isNotEmpty()) {
                Text(
                    text = "Kursus: ${job.requiredCourseNames.joinToString()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.DarkGray
                )
            }

            Text(
                text = status,
                modifier = Modifier
                    .background(
                        color = if (positiveStatus) {
                            Color(0xFFDFEBE0)
                        } else {
                            Color(0xFFF4E7DD)
                        },
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 3.dp),
                style = MaterialTheme.typography.labelSmall,
                color = if (positiveStatus) green else Color(0xFF784B2D)
            )
        }
    }
}