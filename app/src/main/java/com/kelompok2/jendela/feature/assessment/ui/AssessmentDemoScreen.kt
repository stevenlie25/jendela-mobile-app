package com.kelompok2.jendela.feature.assessment.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kelompok2.jendela.feature.assessment.model.Assessment
import com.kelompok2.jendela.feature.assessment.model.AssessmentAspect
import com.kelompok2.jendela.feature.assessment.model.AssessorRole
import com.kelompok2.jendela.ui.components.JendelaActionButton
import com.kelompok2.jendela.ui.components.RatingCard
import com.kelompok2.jendela.ui.theme.JendelaColors
import com.kelompok2.jendela.ui.theme.JendelaShape

@Composable
fun AssessmentDemoScreen(
    month: Int,
    uiState: AssessmentUiState,
    onSelectScore: (AssessmentAspect, Int) -> Unit,
    onFeedbackChange: (String) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
    previousAssessment: Assessment? = null
) {
    val companySubmitted = AssessorRole.COMPANY in uiState.submittedRoles

    // Setelah formulir dikirim, buka ringkasan dari bagian atas.
    val scrollState = key(month, uiState.workerSubmitted) {
        rememberScrollState()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(JendelaColors.Surface)
            .imePadding()
            .verticalScroll(scrollState)
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 8.dp,
                bottom = 96.dp
            ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Evaluasi Berkala",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 23.sp,
            color = JendelaColors.Primary
        )

        if (uiState.isLoading) {
            Text("Memuat evaluasi…", color = JendelaColors.Muted)
            return@Column
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(JendelaColors.Mint, RoundedCornerShape(10.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Bulan $month",
                style = MaterialTheme.typography.titleLarge,
                color = JendelaColors.Forest
            )
            Text(
                text = "${uiState.submittedRoles.size} dari 2 evaluasi terisi",
                style = MaterialTheme.typography.bodyMedium,
                color = JendelaColors.Forest
            )
            Text(
                text = if (companySubmitted) {
                    "Perusahaan (simulasi) · Sudah mengisi"
                } else {
                    "Perusahaan (simulasi) · Belum mengisi"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = JendelaColors.Body
            )
            Text(
                text = if (uiState.workerSubmitted) {
                    "Anda · Sudah mengisi"
                } else {
                    "Anda · Belum mengisi"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = JendelaColors.Body
            )
        }

        if (uiState.workerSubmitted) {
            AssessmentResultSection(
                uiState = uiState,
                previousAssessment = previousAssessment
            )
            return@Column
        }

        Text(
            text = "Evaluasi diri",
            style = MaterialTheme.typography.titleLarge,
            color = JendelaColors.Heading
        )
        Text(
            text = "Pilih satu skor untuk setiap aspek. " +
                    "1 berarti sangat kurang dan 5 berarti sangat baik.",
            style = MaterialTheme.typography.bodyMedium,
            color = JendelaColors.Body
        )

        for (aspect in AssessmentAspect.entries) {
            RatingCard(
                title = aspect.title,
                score = uiState.selectedScores[aspect],
                onScoreChange = if (uiState.isSaving) null else { score ->
                    onSelectScore(aspect, score)
                }
            )

            if (uiState.showValidation && aspect in uiState.missingAspects) {
                Text(
                    text = "Pilih skor untuk ${aspect.title.lowercase()}.",
                    style = MaterialTheme.typography.bodySmall,
                    color = JendelaColors.Error
                )
            }
        }

        OutlinedTextField(
            value = uiState.feedback,
            onValueChange = onFeedbackChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isSaving,
            label = { Text("Refleksi dan masukan (opsional)") },
            placeholder = { Text("Apa pencapaian atau kendala Anda bulan ini?") },
            minLines = 3,
            shape = JendelaShape.Field,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = JendelaColors.White,
                unfocusedContainerColor = JendelaColors.White,
                focusedBorderColor = JendelaColors.Primary,
                unfocusedBorderColor = JendelaColors.Muted,
                focusedLabelColor = JendelaColors.Primary,
                unfocusedLabelColor = JendelaColors.Muted,
                cursorColor = JendelaColors.Primary
            )
        )

        if (uiState.showValidation && uiState.missingAspects.isNotEmpty()) {
            val missing = uiState.missingAspects.joinToString { it.title }
            Text(
                text = "Lengkapi skor sebelum mengirim: $missing.",
                modifier = Modifier.semantics {
                    liveRegion = LiveRegionMode.Polite
                },
                style = MaterialTheme.typography.bodyMedium,
                color = JendelaColors.Error
            )
        }

        uiState.errorMessage?.let { message ->
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = JendelaColors.Error
            )
        }

        if (uiState.isSaving) {
            Text("Menyimpan evaluasi…", color = JendelaColors.Muted)
        } else {
            JendelaActionButton(
                label = "Kirim evaluasi",
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun AssessmentResultSection(
    uiState: AssessmentUiState,
    previousAssessment: Assessment?
) {
    val cardShape = RoundedCornerShape(10.dp)

    Text(
        text = "Ringkasan hasil",
        style = MaterialTheme.typography.titleLarge,
        color = JendelaColors.Heading
    )

    for (result in uiState.summary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, cardShape)
                .background(JendelaColors.White, cardShape)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = result.aspect.title,
                style = MaterialTheme.typography.titleMedium,
                color = JendelaColors.Heading
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ScoreColumn(
                    label = "Anda",
                    score = result.workerScore,
                    modifier = Modifier.weight(1f)
                )
                ScoreColumn(
                    label = "Perusahaan",
                    score = result.companyScore,
                    modifier = Modifier.weight(1f)
                )
            }

            previousAssessment?.let { previous ->
                previous.scores[result.aspect]?.let { previousScore ->
                    val currentScore = result.workerScore
                    val change = when {
                        currentScore > previousScore ->
                            "Naik dari $previousScore/5 pada bulan ${previous.month} menjadi $currentScore/5."

                        currentScore < previousScore ->
                            "Turun dari $previousScore/5 pada bulan ${previous.month} menjadi $currentScore/5."

                        else ->
                            "Tetap $currentScore/5, sama seperti bulan ${previous.month}."
                    }

                    Text(
                        text = change,
                        style = MaterialTheme.typography.bodyMedium,
                        color = JendelaColors.Body
                    )
                }
            }

            if (result.needsDiscussion) {
                Text(
                    text = "Perlu dibahas",
                    modifier = Modifier
                        .background(JendelaColors.Mint, JendelaShape.Capsule)
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelMedium,
                    color = JendelaColors.Forest
                )
                Text(
                    text = result.aspect.advice,
                    style = MaterialTheme.typography.bodyMedium,
                    color = JendelaColors.Body
                )
            }
        }
    }

    if (uiState.summary.isNotEmpty() && uiState.summary.none { it.needsDiscussion }) {
        Text(
            text = "Tidak ada aspek yang perlu dibahas bulan ini.",
            style = MaterialTheme.typography.bodyMedium,
            color = JendelaColors.Body
        )
    }

    if (uiState.feedback.isNotBlank()) {
        Text(
            text = "Refleksi Anda",
            style = MaterialTheme.typography.titleMedium,
            color = JendelaColors.Heading
        )
        Text(
            text = uiState.feedback,
            style = MaterialTheme.typography.bodyMedium,
            color = JendelaColors.Body
        )
    }
}

@Composable
private fun ScoreColumn(
    label: String,
    score: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = JendelaColors.Muted
        )
        Text(
            text = "$score/5",
            style = MaterialTheme.typography.titleLarge,
            color = JendelaColors.Forest
        )
    }
}