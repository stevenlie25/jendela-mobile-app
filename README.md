# Jendela

Jendela adalah aplikasi Android yang membantu mantan narapidana mengembangkan keterampilan melalui pelatihan dan menemukan peluang kerja yang sesuai.

## Fitur

- **Rekomendasi Pelatihan Keterampilan:** membantu pengguna menemukan pelatihan.
- **Job-Matching:** mencocokkan pengguna dengan peluang pekerjaan.
- **Two-Way-Assessment:** mendukung evaluasi berkala dari sisi pekerja. Evaluasi perusahaan masih berupa simulasi.
- **Dela AI:** asisten chatbot berbasis Gemini API.
- **Fitur pendukung:** login, registrasi, dashboard, dan profil pengguna.

Implementasi saat ini berfokus pada pengguna pencari kerja. Antarmuka perusahaan belum tersedia.

## Teknologi

Kotlin, Jetpack Compose, Room Database, Gradle Kotlin DSL, dan Gemini API.

## Cara Menjalankan

### 1. Clone dan Buka Project

```bash
git clone https://github.com/stevenlie25/jendela-mobile-app.git
cd jendela-mobile-app
git switch main
```

Buka folder project melalui Android Studio. Siapkan Android SDK, JDK yang sesuai dengan konfigurasi project, serta emulator atau perangkat Android.

### 2. Konfigurasi Gemini API Key dan Model

Untuk menggunakan Dela AI, setiap pengembang atau penguji perlu menggunakan API key sendiri serta mengatur nama model.

1. Buat API key melalui [Google AI Studio](https://aistudio.google.com/apikey).
2. Buka atau buat `local.properties` di root project, sejajar dengan `settings.gradle.kts`.
3. Pertahankan konfigurasi `sdk.dir` yang sudah ada, lalu tambahkan:

```properties
GEMINI_API_KEY=YOUR_GEMINI_API_KEY
GEMINI_MODEL=gemini-3.5-flash-lite
```

Ganti `YOUR_GEMINI_API_KEY` dengan key milik sendiri, tanpa tanda kutip. 

Setelah menyimpan perubahan, lakukan **Sync Project with Gradle Files**, lalu **Run** ulang aplikasi.

**Jangan commit `local.properties` atau API key ke repository.** Pastikan file tersebut diabaikan Git.

### 3. Jalankan Aplikasi

Lakukan **Sync Project with Gradle Files**, pilih perangkat, lalu klik **Run ▶**. Gunakan koneksi internet untuk mengakses Dela AI.

Jika sinkronisasi awal gagal karena API key belum diatur, selesaikan konfigurasi di atas lalu ulangi sinkronisasi. Setelah mengganti key, lakukan Sync dan Run ulang.

## Tim dan Kolaborasi

| Anggota | Kontribusi | Branch |
|---|---|---|
| Rizaldi | Pelatihan, autentikasi, dashboard, dan profil | `fitur/pelatihan-rizaldi` |
| Rafly | Job-Matching | `RaflyAbdu-patch-1` |
| Steven | Two-Way-Assessment dan integrasi | `feature/two-way-assessments` |
| Yazid | Dela AI | `feature/dela-ai-chatbot` |

Branch fitur digabungkan ke `release/jendela-final`, kemudian diselaraskan dengan `integration/all-features` sebelum digabungkan ke `main`.

Bukti kontribusi tersedia pada [riwayat commit main](https://github.com/stevenlie25/jendela-mobile-app/commits/main/) dan [pull request](https://github.com/stevenlie25/jendela-mobile-app/pulls?q=is%3Apr).

## Kendala Umum

- **Dela AI gagal merespons:** periksa koneksi internet, validitas API key, izin, dan kuota proyek Google. Setelah memperbarui key, lakukan Sync dan Run ulang.
- **Gradle Sync atau build gagal:** periksa detail error, koneksi internet, serta konfigurasi Android SDK dan JDK.

## Catatan Keamanan

Jika API key terungkap, cabut dan ganti key tersebut. Konfigurasi ini ditujukan untuk pengujian source code; untuk distribusi publik, gunakan backend agar kredensial tidak disimpan di APK.
