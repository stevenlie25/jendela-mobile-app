package com.kelompok2.jendela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.kelompok2.jendela.feature.assessment.data.InMemoryAssessmentRepository
import com.kelompok2.jendela.feature.assessment.model.AssessorRole
import com.kelompok2.jendela.feature.assessment.ui.AssessmentDemoScreen
import com.kelompok2.jendela.feature.assessment.ui.AssessmentViewModel
import com.kelompok2.jendela.ui.theme.JendelaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val factory = viewModelFactory {
            initializer {
                AssessmentViewModel(
                    repository = InMemoryAssessmentRepository(),
                    placementId = "placement-001",
                    month = 1
                )
            }
        }

        val assessmentViewModel =
            ViewModelProvider.create(this, factory)[AssessmentViewModel::class]

        setContent {
            JendelaTheme {
                val uiState by assessmentViewModel.uiState.collectAsStateWithLifecycle()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AssessmentDemoScreen(
                        uiState = uiState,
                        onSubmitCompany = { feedback ->
                            assessmentViewModel.submitAssessment(AssessorRole.COMPANY, feedback)
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}