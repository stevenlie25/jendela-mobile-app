package com.kelompok2.jendela.feature.assessment.data

import com.kelompok2.jendela.feature.assessment.model.Assessment
import com.kelompok2.jendela.feature.assessment.model.AssessorRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class InMemoryAssessmentRepository : AssessmentRepository {

    private val assessments = MutableStateFlow(
        listOf(
            Assessment(
                placementId = "placement-001",
                month = 1,
                assessorRole = AssessorRole.WORKER,
                feedback = "Saya mulai terbiasa dengan tugas, tetapi masih perlu arahan saat memakai alat baru."
            )
        )
    )

    override fun observeAssessments(
        placementId: String,
        month: Int
    ): Flow<List<Assessment>> = assessments.map { items ->
        items.filter { it.placementId == placementId && it.month == month }
    }

    override suspend fun save(assessment: Assessment) {
        assessments.update { items ->
            items.filterNot { existing ->
                existing.placementId == assessment.placementId &&
                        existing.month == assessment.month &&
                        existing.assessorRole == assessment.assessorRole
            } + assessment
        }
    }
}