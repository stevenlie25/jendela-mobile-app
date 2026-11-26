package com.kelompok2.jendela.feature.assessment.model

enum class AssessorRole {
    WORKER,
    COMPANY
}

data class Assessment(
    val placementId: String,
    val month: Int,
    val assessorRole: AssessorRole,
    val feedback: String = "",
    val scores: Map<AssessmentAspect, Int> = emptyMap()
) {
    init {
        require(placementId.isNotBlank()) {
            "ID penempatan wajib diisi."
        }
        require(month in 1..12) {
            "Bulan evaluasi harus berada dalam rentang 1 sampai 12."
        }
        require(scores.values.all { it in 1..5 }) {
            "Setiap skor harus berada dalam rentang 1 sampai 5."
        }
    }

    val hasCompleteScores: Boolean
        get() = AssessmentAspect.entries.all { aspect -> aspect in scores }
}