package com.kelompok2.jendela.feature.assessment.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kelompok2.jendela.feature.assessment.model.AssessmentAspect
import com.kelompok2.jendela.feature.assessment.model.AssessorRole
import com.kelompok2.jendela.ui.components.JendelaActionButton
import com.kelompok2.jendela.ui.components.RatingCard
import com.kelompok2.jendela.ui.theme.JendelaColors
import com.kelompok2.jendela.ui.theme.JendelaShape
import com.kelompok2.jendela.feature.assessment.model.Assessment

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
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(JendelaColors.Surface)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Evaluasi berkala",
            style = MaterialTheme.typography.headlineMedium,
            color = JendelaColors.Primary
        )

        if (uiState.isLoading) {
            Text("Memuat evaluasi…", color = JendelaColors.Muted)
            return@Column
        }

        val companySubmitted = AssessorRole.COMPANY in uiState.submittedRoles

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(JendelaColors.Mint, JendelaShape.Card)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Periode evaluasi · Bulan $month",
                style = MaterialTheme.typography.titleMedium,
                color = JendelaColors.Forest
            )
            Text(
                text = "${uiState.submittedRoles.size} dari 2 evaluasi terisi",
                color = JendelaColors.Forest
            )
            Text(
                text = if (companySubmitted) "Perusahaan (simulasi) · Sudah mengisi"
                else "Perusahaan · Belum mengisi",
                color = JendelaColors.Forest
            )
            Text(
                text = if (uiState.workerSubmitted) "Anda · Sudah mengisi"
                else "Anda · Belum mengisi",
                color = JendelaColors.Forest
            )
        }

        if (uiState.workerSubmitted) {
            AssessmentResultSection(
                uiState = uiState,
                previousAssessment = previousAssessment
            )
        } else {
            Text(
                text = "Evaluasi diri",
                style = MaterialTheme.typography.titleLarge,
                color = JendelaColors.Heading
            )
            Text(
                text = "Pilih skor untuk setiap aspek. 1 berarti sangat kurang dan 5 berarti sangat baik.",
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
                        text = "Pilih skor untuk aspek ${aspect.title.lowercase()}.",
                        style = MaterialTheme.typography.bodySmall,
                        color = JendelaColors.Forest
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
                    focusedContainerColor = JendelaColors.Surface,
                    unfocusedContainerColor = JendelaColors.Surface,
                    focusedBorderColor = JendelaColors.Primary,
                    unfocusedBorderColor = JendelaColors.Muted,
                    focusedLabelColor = JendelaColors.Primary,
                    unfocusedLabelColor = JendelaColors.Muted,
                    cursorColor = JendelaColors.Primary
                )
            )

            uiState.errorMessage?.let { message ->
                Text(message, color = JendelaColors.Forest)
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
}

@Composable
private fun AssessmentResultSection(
    uiState: AssessmentUiState,
    previousAssessment: Assessment?
) {

    for (result in uiState.summary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(JendelaColors.Mint, JendelaShape.Card)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = result.aspect.title,
                style = MaterialTheme.typography.titleMedium,
                color = JendelaColors.Forest
            )
            Text(
                text = "Anda ${result.workerScore}/5   ·   Perusahaan ${result.companyScore}/5",
                color = JendelaColors.Body
            )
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
                        style = MaterialTheme.typography.bodySmall,
                        color = JendelaColors.Muted
                    )
                }
            }

            if (result.needsDiscussion) {
                Text(
                    text = "Perlu dibahas",
                    style = MaterialTheme.typography.labelLarge,
                    color = JendelaColors.Forest
                )
                Text(result.aspect.advice, color = JendelaColors.Body)
            }
        }
    }

    if (uiState.summary.isNotEmpty() && uiState.summary.none { it.needsDiscussion }) {
        Text("Tidak ada aspek yang ditandai untuk dibahas bulan ini.")
    }

    if (uiState.feedback.isNotBlank()) {
        Text("Refleksi Anda", style = MaterialTheme.typography.titleMedium)
        Text(uiState.feedback, color = JendelaColors.Body)
    }
}