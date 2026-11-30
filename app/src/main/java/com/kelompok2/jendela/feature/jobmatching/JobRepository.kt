package com.kelompok2.jendela.feature.jobmatching

class JobRepository {

    private val jobs = listOf(
        Job(
            id = "JOB001",
            title = "Barista",
            company = "Coffee Shop",
            location = "Malang",
            salary = "Rp2.500.000",
            description = "Melayani pelanggan dan membuat berbagai jenis minuman kopi.",
            requiredCourseIds = listOf("COURSE001"),
            requiredCourseNames = listOf("Barista Training"),
            requiredSkills = listOf("Komunikasi", "Membuat Kopi")
        ),
        Job(
            id = "JOB002",
            title = "Automotive Mechanic",
            company = "Auto Service",
            location = "Surabaya",
            salary = "Rp3.500.000",
            description = "Melakukan pemeriksaan dan perbaikan kendaraan.",
            requiredCourseIds = listOf("COURSE002"),
            requiredCourseNames = listOf("Automotive Training"),
            requiredSkills = listOf("Perbaikan Mesin", "Analisis Kerusakan")
        ),
        Job(
            id = "JOB003",
            title = "Kitchen Staff",
            company = "Restaurant",
            location = "Malang",
            salary = "Rp2.800.000",
            description = "Membantu proses persiapan dan pengolahan makanan.",
            requiredCourseIds = listOf("COURSE003"),
            requiredCourseNames = listOf("Cooking Training"),
            requiredSkills = listOf("Memasak", "Kerja Sama Tim")
        ),
        Job(
            id = "JOB004",
            title = "Gardener",
            company = "Green Garden",
            location = "Batu",
            salary = "Rp2.300.000",
            description = "Merawat tanaman dan menjaga kebersihan taman.",
            requiredCourseIds = listOf("COURSE004"),
            requiredCourseNames = listOf("Gardening Training"),
            requiredSkills = listOf("Perawatan Tanaman")
        )
    )

    private val completedCourseIds = listOf(
        "COURSE001",
        "COURSE004"
    )

    fun getAllJobs(): List<Job> {
        return jobs
    }

    fun getJobById(id: String): Job? {
        return jobs.find { it.id == id }
    }

    fun getCompletedCourseIds(): List<String> {
        return completedCourseIds
    }
}