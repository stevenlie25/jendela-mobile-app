package com.kelompok2.jendela.feature.assessment.model

enum class AssessmentAspect(
    val title: String,
    val advice: String
) {
    TASK(
        title = "Kejelasan tugas",
        advice = "Minta contoh hasil kerja yang diharapkan dan konfirmasikan prioritas tugas dengan pembimbing."
    ),
    ADAPTATION(
        title = "Adaptasi kerja",
        advice = "Pilih satu rutinitas yang masih sulit dan diskusikan cara melatihnya dengan pembimbing."
    ),
    COMMUNICATION(
        title = "Komunikasi",
        advice = "Sepakati dengan pembimbing siapa yang bisa dihubungi saat Anda membutuhkan bantuan."
    )
}