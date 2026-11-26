package com.kelompok2.jendela.feature.assessment.ui

import com.kelompok2.jendela.feature.assessment.model.AssessorRole

data class AssessmentUiState(
    val isLoading: Boolean = true,
    val submittedRoles: Set<AssessorRole> = emptySet(),
    val errorMessage: String? = null
)