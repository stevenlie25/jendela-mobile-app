package com.kelompok2.jendela.feature.assessment.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkerAssessmentDao {

    @Query(
        """
        SELECT * FROM worker_assessments
        WHERE placementId = :placementId AND month = :month
        """
    )
    fun observeByMonth(
        placementId: String,
        month: Int
    ): Flow<WorkerAssessmentEntity?>

    @Query(
        """
        SELECT * FROM worker_assessments
        WHERE placementId = :placementId
        ORDER BY month ASC
        """
    )
    fun observeHistory(
        placementId: String
    ): Flow<List<WorkerAssessmentEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIfAbsent(
        assessment: WorkerAssessmentEntity
    ): Long
}