package com.kelompok2.jendela.feature.assessment.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [WorkerAssessmentEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AssessmentDatabase : RoomDatabase() {

    abstract fun workerAssessmentDao(): WorkerAssessmentDao

    companion object {
        @Volatile
        private var instance: AssessmentDatabase? = null

        fun getInstance(context: Context): AssessmentDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AssessmentDatabase::class.java,
                    "jendela_assessment.db"
                ).build().also { instance = it }
            }
        }
    }
}