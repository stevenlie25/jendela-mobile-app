package com.kelompok2.jendela.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TrainingEnrollmentDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(enrollment: TrainingEnrollment): Long

    @Query(
        "SELECT trainingId FROM training_enrollments " +
                "WHERE userId = :userId ORDER BY enrolledAt DESC"
    )
    fun observeTrainingIds(userId: Long): Flow<List<Long>>
}