package com.kelompok2.jendela.feature.assessment.model

enum class AssessorRole {
    WORKER,
    COMPANY
}

data class Assessment(
    val placementId: String,
    val month: Int,
    val assessorRole: AssessorRole,
    val feedback: String
)