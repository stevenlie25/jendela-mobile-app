package com.kelompok2.jendela.feature.assessment.data.local

import androidx.room.Entity

@Entity(
    tableName = "worker_assessments",
    primaryKeys = ["placementId", "month"]
)
data class WorkerAssessmentEntity(
    val placementId: String,
    val month: Int,
    val taskScore: Int,
    val adaptationScore: Int,
    val communicationScore: Int,
    val feedback: String
)