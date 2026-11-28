package com.kelompok2.jendela.feature.pelatihan

import com.kelompok2.jendela.data.local.TrainingEnrollment
import com.kelompok2.jendela.data.local.TrainingEnrollmentDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class EnrollmentRepository(
    private val dao: TrainingEnrollmentDao
) {
    fun observeTrainingIds(userId: Long): Flow<List<Long>> =
        dao.observeTrainingIds(userId)

    suspend fun enroll(userId: Long, trainingId: Long): Result<Unit> =
        withContext(Dispatchers.IO) {
            runCatching {
                require(TrainingSamples.items.any { it.id == trainingId }) {
                    "Pelatihan tidak ditemukan"
                }

                val result = dao.insert(
                    TrainingEnrollment(
                        userId = userId,
                        trainingId = trainingId
                    )
                )

                if (result == -1L) {
                    error("Kamu sudah terdaftar pada pelatihan ini")
                }
            }
        }
}