package com.kelompok2.jendela.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import com.kelompok2.jendela.data.account.UserAccount

@Entity(
    tableName = "training_enrollments",
    primaryKeys = ["userId", "trainingId"],
    foreignKeys = [
        ForeignKey(
            entity = UserAccount::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class TrainingEnrollment(
    val userId: Long,
    val trainingId: Long,
    val enrolledAt: Long = System.currentTimeMillis()
)