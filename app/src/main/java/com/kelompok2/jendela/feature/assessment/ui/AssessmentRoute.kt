package com.kelompok2.jendela.feature.assessment.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.findViewTreeViewModelStoreOwner
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.kelompok2.jendela.feature.assessment.data.RoomAssessmentRepository
import com.kelompok2.jendela.feature.assessment.data.local.AssessmentDatabase
import com.kelompok2.jendela.ui.theme.JendelaColors

@Composable
fun AssessmentRoute(
    placementId: String,
    onBackToDashboard: () -> Unit,
    modifier: Modifier = Modifier
) {
    require(placementId.isNotBlank()) { "ID penempatan harus diisi." }

    val context = LocalContext.current.applicationContext
    val repository = remember(context) {
        val database = AssessmentDatabase.getInstance(context)
        RoomAssessmentRepository(database.workerAssessmentDao())
    }

    key(placementId) {
        var selectedMonth by rememberSaveable { mutableStateOf<Int?>(null) }
        val month = selectedMonth

        val goBack: () -> Unit = {
            if (month == null) {
                onBackToDashboard()
            } else {
                selectedMonth = null
            }
        }

        BackHandler(onBack = goBack)

        val historyFlow = remember(repository, placementId) {
            repository.observeWorkerHistory(placementId)
        }
        val history by historyFlow.collectAsStateWithLifecycle(initialValue = null)

        Column(
            modifier = modifier
                .fillMaxSize()
                .background(JendelaColors.Surface)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clickable(role = Role.Button, onClick = goBack),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (month == null) "‹ Dashboard" else "‹ Riwayat",
                        style = MaterialTheme.typography.labelLarge,
                        color = JendelaColors.Primary
                    )
                }

                if (month != null) {
                    Text(
                        text = "›  Bulan $month",
                        style = MaterialTheme.typography.labelLarge,
                        color = JendelaColors.Forest
                    )
                }
            }

            if (month == null) {
                AssessmentHistoryScreen(
                    history = history,
                    onOpenMonth = { selectedMonth = it },
                    modifier = Modifier.weight(1f)
                )
            } else {
                key(month) {
                    val owner = checkNotNull(
                        LocalView.current.findViewTreeViewModelStoreOwner()
                    )

                    val assessmentViewModel = remember(
                        owner, repository, placementId, month
                    ) {
                        val factory = viewModelFactory {
                            initializer {
                                AssessmentViewModel(
                                    repository = repository,
                                    placementId = placementId,
                                    month = month
                                )
                            }
                        }

                        ViewModelProvider.create(owner, factory)[
                            "assessment-$placementId-$month",
                            AssessmentViewModel::class
                        ]
                    }

                    val uiState by assessmentViewModel.uiState
                        .collectAsStateWithLifecycle()

                    val previousAssessment = history.orEmpty()
                        .filter { it.month < month }
                        .maxByOrNull { it.month }

                    AssessmentDemoScreen(
                        month = month,
                        uiState = uiState,
                        previousAssessment = previousAssessment,
                        onSelectScore = assessmentViewModel::selectScore,
                        onFeedbackChange = assessmentViewModel::updateFeedback,
                        onSubmit = assessmentViewModel::submitWorkerAssessment,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}