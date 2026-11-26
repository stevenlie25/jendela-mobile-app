package com.kelompok2.jendela.feature.assessment.ui

import com.kelompok2.jendela.feature.assessment.model.AspectResult
import com.kelompok2.jendela.feature.assessment.model.AssessmentAspect
import com.kelompok2.jendela.feature.assessment.model.AssessorRole

data class AssessmentUiState(
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val submittedRoles: Set<AssessorRole> = emptySet(),
    val selectedScores: Map<AssessmentAspect, Int> = emptyMap(),
    val feedback: String = "",
    val showValidation: Boolean = false,
    val summary: List<AspectResult> = emptyList(),
    val errorMessage: String? = null
) {
    val workerSubmitted: Boolean
        get() = AssessorRole.WORKER in submittedRoles

    val missingAspects: List<AssessmentAspect>
        get() = AssessmentAspect.entries.filter { it !in selectedScores }
}