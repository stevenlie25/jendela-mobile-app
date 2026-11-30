package com.kelompok2.jendela.feature.pelatihan

data class Training(
    val id: Long,
    val title: String,
    val organizer: String,
    val location: String,
    val startDate: String,
    val endDate: String,
    val quota: Int,
    val skill: String,
    val description: String
)