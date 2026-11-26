package com.kelompok2.jendela.feature.assessment.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok2.jendela.feature.assessment.data.AssessmentRepository
import com.kelompok2.jendela.feature.assessment.model.Assessment
import com.kelompok2.jendela.feature.assessment.model.AssessorRole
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
                val submittedRoles = assessments.map { it.assessorRole }.toSet()
                _uiState.update {
                    it.copy(isLoading = false, submittedRoles = submittedRoles)
                }
            }
        }
    }

    fun submitAssessment(role: AssessorRole, feedback: String) {
        val trimmedFeedback = feedback.trim()

        if (trimmedFeedback.isEmpty()) {
            _uiState.update { it.copy(errorMessage = "Feedback wajib diisi.") }
            return
        }

        _uiState.update { it.copy(errorMessage = null) }

        viewModelScope.launch {
            try {
                repository.save(
                    Assessment(placementId, month, role, trimmedFeedback)
                )
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                _uiState.update {
                    it.copy(errorMessage = "Evaluasi gagal disimpan.")
                }
            }
        }
    }
}