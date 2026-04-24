# LAPORAN PRAKTIKUM PENGEMBANGAN APLIKASI BERGERAK
# WEEK 05

**Disusun oleh:**

| Nama | NIM | Kelas |
| :--- | :--- | :--- |
| IHSAN RESTU ADI | L0124058 | C |
| RESYAD AGUNG WICAKSONO | L0124072 | C |
| MUHAMMAD RAFAEL AL FAHRIZAL DAISUKE | L0124064 | D |
| RADIT ALFA ANUGERAH BOMBING | L0124116 | D |

**PROGRAM STUDI INFORMATIKA**
**FAKULTAS TEKNOLOGI INFORMASI DAN SAINS DATA**
**UNIVERSITAS SEBELAS MARET**
**2025**

---

## Ringkasan Fitur Aplikasi BMI Calculator

Aplikasi ini adalah kalkulator indeks massa tubuh (BMI) modern yang dibangun menggunakan standar terbaru pengembangan Android. Fitur utama meliputi:

1.  **State-Driven Navigation**: Menggunakan **Jetpack Navigation 3** yang berbasis pada state (`SnapshotStateList`), memungkinkan kontrol navigasi yang lebih prediktif dan reaktif.
2.  **Type-Safe Data Passing**: Pengiriman data antar layar (skor BMI, kategori, dan rentang berat ideal) menggunakan data class yang dianotasi dengan `@Serializable`, menjamin keamanan tipe data saat runtime.
3.  **Real-time Validation**: Input berat dan tinggi badan divalidasi secara ketat. Navigasi hanya diizinkan jika input berupa angka valid dan lebih besar dari nol, lengkap dengan pesan error visual.
4.  **Ideal Weight Suggestion**: Selain menghitung BMI, aplikasi memberikan saran rentang berat badan ideal (BMI 18.5 - 25.0) yang disesuaikan dengan tinggi badan pengguna.
5.  **Modern Material 3 UI**: Antarmuka menggunakan komponen Material 3 seperti `Scaffold`, `TopAppBar`, `OutlinedTextField`, dan `Card` untuk tampilan yang bersih dan profesional.

---

## 1. Screenshot Source Code

Source code ini menerapkan prinsip **Clean Architecture** sederhana dengan pemisahan antara konfigurasi inti (core) dan fitur (feature).

### A. Routes.kt (Definisi Navigasi)

File ini mendefinisikan struktur navigasi aplikasi. Penggunaan `sealed interface` dan `@Serializable` memastikan bahwa setiap rute memiliki parameter yang jelas dan aman. Rute `Result` menampung semua data hasil kalkulasi untuk dikirim ke layar berikutnya.

### B. ComposeApp.kt & Compositions.kt (Navigation Host)

Bagian ini berfungsi sebagai dirigen navigasi. `ComposeApp` menggunakan `NavDisplay` untuk merender layar berdasarkan isi `backStack`. `LocalBackStack` digunakan agar seluruh komponen anak dapat mengakses fungsi navigasi (seperti `add` atau `removeLast`) tanpa perlu mempassing fungsi secara manual (callback hell).

### C. InputScreen.kt (Logika Bisnis)

Layar ini menangani state input pengguna. Di dalam blok `onClick` tombol kalkulasi, terdapat logika validasi dan perhitungan BMI menggunakan rumus:
`BMI = weight / (height_m * height_m)`.
Juga dilakukan perhitungan berat ideal:
`MinWeight = 18.5 * height_m^2` dan `MaxWeight = 25.0 * height_m^2`.

---

## 2. Screenshot Program

Berikut adalah tampilan dari aplikasi apabila source code dijalankan.

### A. Layar Input (InputScreen)

Pada gambar ini, terlihat form input untuk Berat Badan (kg) dan Tinggi Badan (cm). Apabila pengguna memasukkan teks non-angka atau angka 0, sistem akan menampilkan pesan error berwarna merah di bawah TextField dan mencegah perpindahan layar. Hal ini menjamin integritas data sebelum diproses.

### B. Layar Hasil (ResultScreen)

Setelah tombol kalkulasi ditekan, aplikasi berpindah ke layar hasil. Di sini ditampilkan:
1.  **Skor BMI**: Diformat satu angka di belakang koma.
2.  **Kategori**: (Underweight, Normal, Overweight, atau Obesity).
3.  **Ideal Weight Range**: Kartu (Card) di bagian bawah memberikan informasi spesifik mengenai berapa rentang berat badan yang seharusnya dimiliki pengguna berdasarkan tinggi badannya.
4.  **Fitur Back**: Terdapat tombol "Recalculate" dan icon back di TopBar untuk kembali ke input sebelumnya menggunakan fungsi `backStack.removeLastOrNull()`.
