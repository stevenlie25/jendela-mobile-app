package com.kelompok2.jendela.feature.assessment.data

import com.kelompok2.jendela.feature.assessment.model.Assessment
import kotlinx.coroutines.flow.Flow

interface AssessmentRepository {
    fun observeAssessments(placementId: String, month: Int): Flow<List<Assessment>>

    suspend fun save(assessment: Assessment)
}