package com.kelompok2.jendela.feature.assessment.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok2.jendela.feature.assessment.data.AssessmentRepository
import com.kelompok2.jendela.feature.assessment.model.Assessment
import com.kelompok2.jendela.feature.assessment.model.AssessmentAspect
import com.kelompok2.jendela.feature.assessment.model.AssessorRole
import com.kelompok2.jendela.feature.assessment.model.toSummary
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AssessmentViewModel(
    private val repository: AssessmentRepository,
    private val placementId: String,
    private val month: Int
) : ViewModel() {

    private val _uiState = MutableStateFlow(AssessmentUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeAssessments(placementId, month).collect { assessments ->
                val company = assessments.firstOrNull {
                    it.assessorRole == AssessorRole.COMPANY
                }
                val worker = assessments.firstOrNull {
                    it.assessorRole == AssessorRole.WORKER
                }

                val results = if (
                    worker?.hasCompleteScores == true &&
                    company?.hasCompleteScores == true
                ) {
                    worker.toSummary(company.scores)
                } else {
                    emptyList()
                }

                _uiState.update { current ->
                    current.copy(
                        isLoading = false,
                        isSaving = current.isSaving && worker == null,
                        submittedRoles = assessments.map { it.assessorRole }.toSet(),
                        selectedScores = worker?.scores ?: current.selectedScores,
                        feedback = worker?.feedback ?: current.feedback,
                        summary = results
                    )
                }
            }
        }
    }

    fun selectScore(aspect: AssessmentAspect, score: Int) {
        if (score !in 1..5) return

        _uiState.update { current ->
            if (current.workerSubmitted || current.isSaving) {
                current
            } else {
                current.copy(
                    selectedScores = current.selectedScores + (aspect to score),
                    errorMessage = null
                )
            }
        }
    }

    fun updateFeedback(value: String) {
        _uiState.update { current ->
            if (current.workerSubmitted || current.isSaving) {
                current
            } else {
                current.copy(feedback = value, errorMessage = null)
            }
        }
    }

    fun submitWorkerAssessment() {
        val current = _uiState.value

        if (current.isLoading || current.isSaving || current.workerSubmitted) return

        if (current.missingAspects.isNotEmpty()) {
            _uiState.update { it.copy(showValidation = true) }
            return
        }

        val assessment = Assessment(
            placementId = placementId,
            month = month,
            assessorRole = AssessorRole.WORKER,
            feedback = current.feedback.trim(),
            scores = current.selectedScores
        )

        _uiState.update {
            it.copy(isSaving = true, showValidation = false, errorMessage = null)
        }

        viewModelScope.launch {
            try {
                repository.save(assessment)
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = "Evaluasi gagal disimpan. Silakan coba lagi."
                    )
                }
            }
        }
    }
}