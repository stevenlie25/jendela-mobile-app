package com.kelompok2.jendela.feature.assessment.data

import com.kelompok2.jendela.feature.assessment.model.Assessment
import com.kelompok2.jendela.feature.assessment.model.AssessorRole
import com.kelompok2.jendela.feature.assessment.model.companyTemplateScores
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class InMemoryAssessmentRepository : AssessmentRepository {

    private val workerAssessments = MutableStateFlow(emptyList<Assessment>())

    override fun observeAssessments(
        placementId: String,
        month: Int
    ): Flow<List<Assessment>> {
        val companyAssessment = Assessment(
            placementId = placementId,
            month = month,
            assessorRole = AssessorRole.COMPANY,
            scores = companyTemplateScores
        )

        return workerAssessments.map { assessments ->
            val workerAssessment = assessments.firstOrNull {
                it.placementId == placementId && it.month == month
            }

            listOfNotNull(companyAssessment, workerAssessment)
        }
    }

    override suspend fun save(assessment: Assessment) {
        require(assessment.assessorRole == AssessorRole.WORKER) {
            "Hanya evaluasi pekerja yang dapat dikirim."
        }
        require(assessment.hasCompleteScores) {
            "Lengkapi skor untuk ketiga aspek sebelum mengirim evaluasi."
        }

        workerAssessments.update { assessments ->
            val alreadySubmitted = assessments.any {
                it.placementId == assessment.placementId &&
                        it.month == assessment.month
            }

            if (alreadySubmitted) assessments else assessments + assessment
        }
    }
}