package com.kelompok2.jendela.feature.assessment.data

import com.kelompok2.jendela.feature.assessment.data.local.WorkerAssessmentDao
import com.kelompok2.jendela.feature.assessment.data.local.WorkerAssessmentEntity
import com.kelompok2.jendela.feature.assessment.model.Assessment
import com.kelompok2.jendela.feature.assessment.model.AssessmentAspect
import com.kelompok2.jendela.feature.assessment.model.AssessorRole
import com.kelompok2.jendela.feature.assessment.model.companyTemplateScores
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomAssessmentRepository(
    private val dao: WorkerAssessmentDao
) : AssessmentRepository {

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

        return dao.observeByMonth(placementId, month).map { workerEntity ->
            listOfNotNull(companyAssessment, workerEntity?.toAssessment())
        }
    }

    override suspend fun save(assessment: Assessment) {
        require(assessment.assessorRole == AssessorRole.WORKER) {
            "Hanya evaluasi pekerja yang dapat dikirim."
        }
        require(assessment.hasCompleteScores) {
            "Lengkapi skor untuk ketiga aspek sebelum mengirim evaluasi."
        }

        val entity = WorkerAssessmentEntity(
            placementId = assessment.placementId,
            month = assessment.month,
            taskScore = assessment.scores.getValue(AssessmentAspect.TASK),
            adaptationScore = assessment.scores.getValue(AssessmentAspect.ADAPTATION),
            communicationScore = assessment.scores.getValue(AssessmentAspect.COMMUNICATION),
            feedback = assessment.feedback.trim()
        )

        dao.insertIfAbsent(entity)
    }

    fun observeWorkerHistory(placementId: String): Flow<List<Assessment>> {
        return dao.observeHistory(placementId).map { entities ->
            entities.map { entity -> entity.toAssessment() }
        }
    }
    private fun WorkerAssessmentEntity.toAssessment(): Assessment {
        return Assessment(
            placementId = placementId,
            month = month,
            assessorRole = AssessorRole.WORKER,
            feedback = feedback,
            scores = mapOf(
                AssessmentAspect.TASK to taskScore,
                AssessmentAspect.ADAPTATION to adaptationScore,
                AssessmentAspect.COMMUNICATION to communicationScore
            )
        )
    }
}