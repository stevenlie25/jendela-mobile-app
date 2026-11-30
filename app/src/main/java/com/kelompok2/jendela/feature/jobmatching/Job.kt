package com.kelompok2.jendela.feature.jobmatching

data class Job(
    val id: String = "",
    val title: String = "",
    val company: String = "",
    val location: String = "",
    val salary: String = "",
    val description: String = "",
    val requiredCourseIds: List<String> = emptyList(),
    val requiredCourseNames: List<String> = emptyList(),
    val requiredSkills: List<String> = emptyList()
)