package com.kelompok2.jendela.feature.pelatihan

object TrainingRecommender {

    fun recommend(
        trainings: List<Training>,
        interests: String,
        limit: Int = 3
    ): List<Training> {
        val selectedSkills = interests
            .split("|")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toSet()

        if (selectedSkills.isEmpty()) {
            return trainings.take(limit)
        }

        val matching = trainings.filter { training ->
            training.skill in selectedSkills
        }

        val remaining = trainings.filter { training ->
            training.skill !in selectedSkills
        }

        return (matching + remaining).take(limit)
    }
}