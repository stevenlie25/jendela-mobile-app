package com.kelompok2.jendela.feature.assessment.model

val companyTemplateScores: Map<AssessmentAspect, Int> = mapOf(
    AssessmentAspect.TASK to 4,
    AssessmentAspect.ADAPTATION to 4,
    AssessmentAspect.COMMUNICATION to 3
)

data class AspectResult(
    val aspect: AssessmentAspect,
    val workerScore: Int,
    val companyScore: Int
) {
    val needsDiscussion: Boolean
        get() = workerScore <= 2 || companyScore <= 2
}

fun Assessment.toSummary(
    companyScores: Map<AssessmentAspect, Int> = companyTemplateScores
): List<AspectResult> {
    require(assessorRole == AssessorRole.WORKER && hasCompleteScores) {
        "Ringkasan membutuhkan evaluasi pekerja dengan tiga skor lengkap."
    }
    require(AssessmentAspect.entries.all { companyScores[it] in 1..5 }) {
        "Template perusahaan harus memiliki tiga skor dalam rentang 1 sampai 5."
    }

    return AssessmentAspect.entries.map { aspect ->
        AspectResult(
            aspect = aspect,
            workerScore = scores.getValue(aspect),
            companyScore = companyScores.getValue(aspect)
        )
    }
}