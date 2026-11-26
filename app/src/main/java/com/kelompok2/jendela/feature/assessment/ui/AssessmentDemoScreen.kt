package com.kelompok2.jendela.feature.assessment.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kelompok2.jendela.feature.assessment.model.AssessorRole

@Composable
fun AssessmentDemoScreen(
    uiState: AssessmentUiState,
    onSubmitCompany: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var feedback by rememberSaveable { mutableStateOf("") }
    val workerSubmitted = AssessorRole.WORKER in uiState.submittedRoles
    val companySubmitted = AssessorRole.COMPANY in uiState.submittedRoles

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Evaluasi Bulan 1", style = MaterialTheme.typography.headlineSmall)

        if (uiState.isLoading) {
            Text("Memuat evaluasi…")
        } else {
            Text("${uiState.submittedRoles.size} dari 2 evaluasi terisi")
            Text("Pekerja — ${if (workerSubmitted) "Sudah mengisi" else "Belum mengisi"}")
            Text("Perusahaan — ${if (companySubmitted) "Sudah mengisi" else "Belum mengisi"}")

            if (!companySubmitted) {
                OutlinedTextField(
                    value = feedback,
                    onValueChange = { feedback = it },
                    label = { Text("Feedback perusahaan") },
                    modifier = Modifier.fillMaxWidth()
                )

                uiState.errorMessage?.let { message ->
                    Text(message, color = MaterialTheme.colorScheme.error)
                }

                Button(onClick = { onSubmitCompany(feedback) }) {
                    Text("Simpan evaluasi")
                }
            }
        }
    }
}