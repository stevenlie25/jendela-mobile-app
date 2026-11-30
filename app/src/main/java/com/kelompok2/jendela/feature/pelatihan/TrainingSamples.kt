package com.kelompok2.jendela.feature.pelatihan

object TrainingSamples {
    private val organizerNames = listOf(
        "Balai Keterampilan Karya Mandiri",
        "Pusat Pelatihan Teknik Sejahtera",
        "Komunitas Aksara Berkarya",
        "Akademi Kuliner Cita Rasa",
        "Rumah Kopi dan Keterampilan",
        "Sanggar Jahit Karya Baru",
        "Bengkel Belajar Nusantara",
        "Pusat Literasi Digital Mandiri",
        "Dapur Karya Bersama",
        "Akademi Pemasaran Kreatif",
        "Sanggar Kecantikan Anggun",
        "Studio Desain Tumbuh",
        "Komunitas Tani Lestari",
        "Pusat Layanan Prima",
        "Lembaga Administrasi Terampil",
        "Studio Foto Karya Lokal",
        "Rumah Tanam Hijau",
        "Balai Teknik Logam Mandiri",
        "Rumah Wirausaha Berdaya",
        "Pusat Kreasi Produk Lokal"
    )

    private fun training(
        id: Long,
        title: String,
        skill: String,
        description: String,
        day: Int,
        quota: Int,
        location: String
    ) = Training(
        id = id,
        title = title,
        organizer = organizerNames[(id - 1).toInt()],
        location = location,
        startDate = "$day Desember 2026",
        endDate = "${day + 1} Desember 2026",
        quota = quota,
        skill = skill,
        description = description
    )

    val items = listOf(
        training(1, "Basic Carpentry", "Pertukangan", "Pengenalan alat dan pembuatan produk kayu sederhana.", 2, 20, "Malang"),
        training(2, "Automotive Repair Basics", "Otomotif", "Dasar perawatan kendaraan dan penggunaan alat bengkel.", 3, 15, "Malang"),
        training(3, "Creative Writing Workshop", "Menulis", "Latihan menyusun ide dan menulis cerita pendek.", 4, 25, "Malang"),
        training(4, "Dasar Memasak", "Kuliner", "Teknik memasak dasar dan menjaga kebersihan makanan.", 5, 20, "Surabaya"),
        training(5, "Barista Pemula", "Kuliner", "Mengenal kopi, peralatan, dan pelayanan pelanggan.", 6, 16, "Surabaya"),
        training(6, "Menjahit Dasar", "Menjahit", "Menggunakan mesin jahit dan membuat jahitan sederhana.", 7, 18, "Batu"),
        training(7, "Servis Sepeda Motor", "Otomotif", "Pemeriksaan dan perawatan dasar sepeda motor.", 8, 15, "Batu"),
        training(8, "Komputer untuk Kerja", "Komputer", "Menggunakan komputer, dokumen, dan email untuk bekerja.", 9, 24, "Surabaya"),
        training(9, "Pengolahan Makanan Rumahan", "Kuliner", "Menyiapkan produk makanan rumahan secara higienis.", 10, 20, "Malang"),
        training(10, "Pemasaran Digital Dasar", "Pemasaran", "Membuat materi promosi sederhana untuk media digital.", 11, 25, "Surabaya"),
        training(11, "Tata Rias Dasar", "Kecantikan", "Pengenalan alat dan teknik tata rias sehari-hari.", 12, 18, "Batu"),
        training(12, "Desain Grafis Pemula", "Desain", "Membuat poster dan materi visual sederhana.", 13, 20, "Surabaya"),
        training(13, "Budi Daya Sayuran", "Pertanian", "Menanam dan merawat sayuran pada lahan terbatas.", 14, 22, "Malang"),
        training(14, "Layanan Pelanggan", "Pelayanan", "Berkomunikasi dengan pelanggan dan menangani keluhan.", 15, 24, "Surabaya"),
        training(15, "Administrasi Perkantoran", "Administrasi", "Mengelola dokumen, jadwal, dan pencatatan dasar.", 16, 20, "Surabaya"),
        training(16, "Fotografi Produk", "Fotografi", "Mengambil foto produk dengan pencahayaan sederhana.", 17, 18, "Batu"),
        training(17, "Perawatan Tanaman Hias", "Pertanian", "Merawat tanaman hias dan mengenali kebutuhan tumbuhnya.", 18, 20, "Malang"),
        training(18, "Dasar Pengelasan", "Pengelasan", "Pengenalan alat las dan keselamatan kerja.", 19, 12, "Batu"),
        training(19, "Memulai Usaha Kecil", "Kewirausahaan", "Menyusun ide usaha, biaya, dan rencana penjualan.", 20, 25, "Surabaya"),
        training(20, "Pengemasan Produk", "Kewirausahaan", "Memilih kemasan dan menyiapkan label produk sederhana.", 21, 24, "Malang")
    )
}