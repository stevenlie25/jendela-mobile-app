package com.kelompok2.jendela.data.account

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "user_accounts",
    indices = [Index(value = ["email"], unique = true)]
)
data class UserAccount(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val email: String,
    val passwordHash: String,
    val passwordSalt: String,
    val username: String = "",
    val phone: String = "",
    val birthDate: String = "",
    val location: String = "",
    val interests: String = ""
)