# 📦 StockMate Sembako

## Smart Inventory & Sales Management Application

Aplikasi Android untuk membantu pengelolaan persediaan barang, pencatatan barang masuk, transaksi penjualan, dan laporan toko sembako.

![Platform](https://img.shields.io/badge/Platform-Android-green?logo=android)
![Language](https://img.shields.io/badge/Language-Kotlin-purple?logo=kotlin)
![UI](https://img.shields.io/badge/UI-Jetpack%20Compose-blue)
![Database](https://img.shields.io/badge/Database-Room-orange)
![Project](https://img.shields.io/badge/Project-UAS%20Pemrograman%20Bergerak-success)

---


##  Project Overview

**StockMate Sembako** adalah aplikasi manajemen persediaan dan transaksi penjualan berbasis Android yang dikembangkan untuk membantu pemilik toko sembako mengelola kegiatan operasional toko secara lebih praktis, terstruktur, dan efisien.

Aplikasi ini dikembangkan berdasarkan permasalahan pengelolaan stok barang secara manual, seperti kesulitan memantau persediaan dan kemungkinan terlupanya barang yang hampir habis.

Pengembangan StockMate Sembako dilakukan melalui dua tahap, yaitu perancangan UI/UX pada UTS menggunakan Figma dan implementasi aplikasi Android pada UAS menggunakan Kotlin, Jetpack Compose, dan Room Database.


## 🎯 Problem & Solution

### Permasalahan

Pengelolaan toko sembako secara manual memiliki beberapa kendala, antara lain:

- Data barang dan persediaan belum dikelola melalui sistem digital.
- Pemilik toko harus memeriksa stok secara langsung.
- Barang yang hampir habis berisiko terlupakan.
- Pencatatan barang masuk dan penjualan belum terintegrasi.
- Rekapitulasi penjualan membutuhkan pencatatan tersendiri.

### Solusi

StockMate Sembako dikembangkan sebagai aplikasi Android yang menyediakan pengelolaan data barang, pencatatan barang masuk, transaksi penjualan, pembaruan stok otomatis, serta laporan penjualan harian dan bulanan.

Dengan adanya aplikasi ini, pengelolaan persediaan dan aktivitas penjualan toko dapat dilakukan secara lebih terstruktur dalam satu sistem.



## ✨ Key Features

### 1. Dashboard
Menampilkan ringkasan informasi persediaan barang dan aktivitas toko.

### 2. Manajemen Barang
Mengelola data barang, termasuk menambah, melihat, mengubah, dan menghapus barang.

### 3. Barang Masuk
Mencatat penambahan stok barang serta menyimpan riwayat barang masuk.

### 4. Transaksi Penjualan
Mencatat transaksi penjualan barang dan menghitung total harga secara otomatis.

### 5. Pembaruan Stok Otomatis
Mengurangi jumlah stok barang berdasarkan transaksi penjualan yang berhasil disimpan.

### 6. Riwayat Penjualan
Menampilkan catatan transaksi penjualan yang telah dilakukan.

### 7. Laporan Penjualan
Menyediakan rekapitulasi penjualan berdasarkan periode harian dan bulanan.


## 📱 Application Preview

### Implementasi Aplikasi Android — UAS

Berikut merupakan tampilan aplikasi StockMate Sembako yang telah diimplementasikan menggunakan Kotlin dan Jetpack Compose.

### 1. Dashboard

![Dashboard UAS](screenshots-fitur-aplikasi/dashboard-atas.png)

![Dashboard UAS - Menu Utama](screenshots-fitur-aplikasi/dashboard-bawah.png)

### 2. Data Barang

![Data Barang UAS](screenshots-fitur-aplikasi/data-barang.png)

### 3. Barang Masuk

![Barang Masuk UAS](screenshots-fitur-aplikasi/barang-masuk.png)

### 4. Transaksi Penjualan

![Transaksi Penjualan UAS](screenshots-fitur-aplikasi/transaksi-penjualan.png)

### 5. Laporan Penjualan

![Laporan Penjualan UAS](screenshots-fitur-aplikasi/laporan-penjualan.png)

### UI/UX Design — UTS

Sebelum tahap implementasi, rancangan antarmuka StockMate Sembako dibuat menggunakan Figma.

### 1. Dashboard
![Dashboard](dashboard.PNG)

### 2. Data Barang
![Data Barang](Data%20barang.PNG)

### 3. Form Barang Masuk
![Form Barang Masuk](form%20barang%20masuk.PNG)

### 4. Transaksi Penjualan
![Transaksi Penjualan](transaksi%20penjualan.PNG)

### 5. Laporan Penjualan
![Laporan Penjualan](laporan%20penjualan.PNG)

## 🛠️ Technology Stack

Teknologi dan tools yang digunakan dalam pengembangan StockMate Sembako:

| Teknologi | Penggunaan |
|---|---|
| Kotlin | Bahasa pemrograman utama aplikasi Android |
| Jetpack Compose | Membangun antarmuka pengguna (UI) |
| Room Database | Mengelola dan menyimpan data secara lokal |
| Android Studio | IDE untuk pengembangan aplikasi |
| Gradle | Mengelola konfigurasi dan proses build aplikasi |
| GitHub | Version control dan dokumentasi proyek |
| Figma | Perancangan UI/UX pada tahap UTS |

### Arsitektur dan Penyimpanan Data

StockMate Sembako menggunakan Room Database sebagai penyimpanan lokal sehingga data aplikasi dapat dikelola langsung pada perangkat Android tanpa memerlukan koneksi internet untuk operasional utama.



## 🔄 Development Process

Pengembangan StockMate Sembako dilakukan secara bertahap melalui beberapa proses:

### UTS — UI/UX Design

- Melakukan analisis kebutuhan berdasarkan permasalahan pengelolaan toko sembako.
- Menentukan fitur dan kebutuhan aplikasi.
- Merancang antarmuka menggunakan Figma.
- Membuat prototype dan alur navigasi aplikasi.

### UAS — Android Application Development

- Mengimplementasikan desain UI/UX ke dalam aplikasi Android.
- Mengembangkan aplikasi menggunakan Kotlin dan Jetpack Compose.
- Mengintegrasikan Room Database untuk penyimpanan data lokal.
- Mengimplementasikan fitur manajemen barang, barang masuk, transaksi penjualan, dan laporan.
- Melakukan pengujian fungsi aplikasi.

### Future Development

- Pengembangan fitur kasir yang lebih lengkap.
- Pengembangan analisis penjualan.
- Penerapan metode forecasting untuk membantu perencanaan kebutuhan stok.

## 📚 Project Documentation

Dokumentasi pendukung pengembangan StockMate Sembako:

[**Buka Prototype StockMate Sembako**](https://www.figma.com/proto/NZNqmCpf8fAB5ks0IsIICN/UI--UX-StockMate-Sembako?node-id=10-68&t=VTYWiH25QPLUYJjB-0&scaling=scale-down&content-scaling=fixed&page-id=0%3A1&starting-point-node-id=10%3A68)

[**Lihat Laporan UTS StockMate Sembako**](Laporan-Uts.md)

[Laporan UAS StockMate Sembako](Laporan-UAS.md)


## 👨‍💻 Developer

**StockMate Sembako**  
Name         : Kustiawan Harit kusuma

NIM          : 2305101129

Project      : Pemrograman Bergerak  

Program Studi: Teknik Informatika

---

**Developed as an academic mobile application project.**

