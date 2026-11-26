package com.kelompok2.jendela.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kelompok2.jendela.data.account.UserAccount
import com.kelompok2.jendela.data.account.UserAccountDao

@Database(
    entities = [UserAccount::class],
    version = 1,
    exportSchema = false
)
abstract class JendelaDatabase : RoomDatabase() {

    abstract fun userAccountDao(): UserAccountDao

    companion object {
        @Volatile
        private var instance: JendelaDatabase? = null

        fun getInstance(context: Context): JendelaDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    JendelaDatabase::class.java,
                    "jendela.db"
                ).build().also { instance = it }
            }
        }
    }
}