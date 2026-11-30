package com.kelompok2.jendela.feature.jobmatching

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun JobDetailScreen(
    job: Job,
    isEligible: Boolean,
    isApplied: Boolean,
    onDismiss: () -> Unit,
    onApply: () -> Unit
) {
    val green = Color(0xFF3A6B4C)

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        titleContentColor = green,
        textContentColor = Color.DarkGray,
        shape = RoundedCornerShape(16.dp),
        title = {
            Text(
                text = job.title,
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Perusahaan: ${job.company}")
                Text("Lokasi: ${job.location}")
                Text("Gaji: ${job.salary}")

                Text(
                    text = "Deskripsi pekerjaan",
                    style = MaterialTheme.typography.titleSmall,
                    color = green
                )

                Text(job.description)

                Text(
                    text = "Persyaratan kursus",
                    style = MaterialTheme.typography.titleSmall,
                    color = green
                )

                job.requiredCourseNames.forEach { course ->
                    Text("• $course")
                }

                Text(
                    text = "Keahlian yang dibutuhkan",
                    style = MaterialTheme.typography.titleSmall,
                    color = green
                )

                job.requiredSkills.forEach { skill ->
                    Text("• $skill")
                }

                Text(
                    text = when {
                        isApplied -> "Anda sudah memilih pekerjaan ini."
                        isEligible -> "Anda memenuhi persyaratan kursus."
                        else -> "Selesaikan kursus yang diwajibkan untuk memilih pekerjaan ini."
                    },
                    color = green
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onApply,
                enabled = isEligible && !isApplied,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = green,
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFFDFEBE0),
                    disabledContentColor = green
                )
            ) {
                Text(
                    text = if (isApplied) {
                        "Sudah dipilih"
                    } else {
                        "Pilih pekerjaan"
                    }
                )
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = green
                )
            ) {
                Text("Tutup")
            }
        }
    )
}