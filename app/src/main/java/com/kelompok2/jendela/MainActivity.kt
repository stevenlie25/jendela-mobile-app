package com.kelompok2.jendela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.kelompok2.jendela.feature.assessment.data.RoomAssessmentRepository
import com.kelompok2.jendela.feature.assessment.data.local.AssessmentDatabase
import com.kelompok2.jendela.feature.assessment.ui.AssessmentDemoScreen
import com.kelompok2.jendela.feature.assessment.ui.AssessmentHistoryScreen
import com.kelompok2.jendela.feature.assessment.ui.AssessmentViewModel
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.semantics.Role
import com.kelompok2.jendela.ui.theme.JendelaColors
import com.kelompok2.jendela.ui.theme.JendelaTheme
import com.kelompok2.jendela.ui.components.JendelaNavItem
import com.kelompok2.jendela.ui.components.JendelaTopBar
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val placementId = "placement-001"
        val database = AssessmentDatabase.getInstance(applicationContext)
        val repository = RoomAssessmentRepository(database.workerAssessmentDao())
        val historyFlow = repository.observeWorkerHistory(placementId)

        setContent {
            JendelaTheme {
                var selectedMonth by rememberSaveable {
                    mutableStateOf<Int?>(null)
                }

                BackHandler(enabled = selectedMonth != null) {
                    selectedMonth = null
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = JendelaColors.Surface,
                    topBar = {
                        JendelaTopBar(
                            logo = painterResource(R.drawable.jendela_logo),
                            items = listOf(
                                JendelaNavItem("courses", "Courses"),
                                JendelaNavItem("business", "Business"),
                                JendelaNavItem("profile", "Profile")
                            ),
                            activeId = null,
                            onNavigate = {},
                            enableNavigation = false
                        )
                    }
                ) { innerPadding ->
                    val month = selectedMonth
                    val contentModifier = Modifier.padding(innerPadding)

                    val history by historyFlow.collectAsStateWithLifecycle(initialValue = null)

                    if (month == null) {
                        AssessmentHistoryScreen(
                            history = history,
                            onOpenMonth = { selectedMonth = it },
                            modifier = contentModifier
                        )
                    } else {
                        key(placementId, month) {
                            val assessmentViewModel = remember(placementId, month) {
                                val factory = viewModelFactory {
                                    initializer {
                                        AssessmentViewModel(
                                            repository = repository,
                                            placementId = placementId,
                                            month = month
                                        )
                                    }
                                }

                                ViewModelProvider.create(this@MainActivity, factory)[
                                    "assessment-$placementId-$month",
                                    AssessmentViewModel::class
                                ]
                            }

                            val uiState by assessmentViewModel.uiState
                                .collectAsStateWithLifecycle()

                            Column(modifier = contentModifier.fillMaxSize()) {
                                Row(
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .clickable(
                                                role = Role.Button,
                                                onClickLabel = "Kembali ke riwayat",
                                                onClick = { selectedMonth = null }
                                            ),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Riwayat",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = JendelaColors.Primary
                                        )
                                    }

                                    Text(
                                        text = "›",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = JendelaColors.Muted
                                    )

                                    Text(
                                        text = "Bulan $month",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = JendelaColors.Forest
                                    )
                                }

                                AssessmentDemoScreen(
                                    month = month,
                                    uiState = uiState,
                                    previousAssessment = history.orEmpty().filter { it.month < month }.maxByOrNull { it.month },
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
        }
    }
}