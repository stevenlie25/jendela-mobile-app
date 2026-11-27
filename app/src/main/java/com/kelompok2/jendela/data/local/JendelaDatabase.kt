package com.kelompok2.jendela.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.kelompok2.jendela.data.account.UserAccount
import com.kelompok2.jendela.data.account.UserAccountDao

@Database(
    entities = [
        UserAccount::class,
        TrainingEnrollment::class
    ],
    version = 4,
    exportSchema = false
)
abstract class JendelaDatabase : RoomDatabase() {

    abstract fun userAccountDao(): UserAccountDao
    abstract fun trainingEnrollmentDao(): TrainingEnrollmentDao

    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS training_enrollments (
                        userId INTEGER NOT NULL,
                        trainingId INTEGER NOT NULL,
                        enrolledAt INTEGER NOT NULL,
                        PRIMARY KEY(userId, trainingId),
                        FOREIGN KEY(userId)
                            REFERENCES user_accounts(id)
                            ON UPDATE NO ACTION
                            ON DELETE CASCADE
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE user_accounts " +
                            "ADD COLUMN username TEXT NOT NULL DEFAULT ''"
                )
                db.execSQL(
                    "ALTER TABLE user_accounts " +
                            "ADD COLUMN phone TEXT NOT NULL DEFAULT ''"
                )
                db.execSQL(
                    "ALTER TABLE user_accounts " +
                            "ADD COLUMN birthDate TEXT NOT NULL DEFAULT ''"
                )
                db.execSQL(
                    "ALTER TABLE user_accounts " +
                            "ADD COLUMN location TEXT NOT NULL DEFAULT ''"
                )
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE user_accounts " +
                            "ADD COLUMN interests TEXT NOT NULL DEFAULT ''"
                )
            }
        }

        @Volatile
        private var instance: JendelaDatabase? = null

        fun getInstance(context: Context): JendelaDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    JendelaDatabase::class.java,
                    "jendela.db"
                )
                    .addMigrations(
                        MIGRATION_1_2,
                        MIGRATION_2_3,
                        MIGRATION_3_4
                    )
                    .build()
                    .also { instance = it }
            }
        }
    }
}