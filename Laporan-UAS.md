# LAPORAN UJIAN AKHIR SEMESTER (UAS)
# IMPLEMENTASI APLIKASI STOCKMATE SEMBAKO

## Disusun Oleh:

- Nama: Kustiawan Harit Kusuma
- NIM: 2305101129
- Program Studi: Teknik Informatika
- Kelas: 7E
- Mata Kuliah: Pemrograman Bergerak
- Dosen Pengampu: Moch Yusuf Asyhari, S.Tr.Kom., M.Kom.

---

## KATA PENGANTAR

Puji syukur ke hadirat Tuhan Yang Maha Esa karena atas rahmat-Nya, laporan Ujian Akhir Semester (UAS) mata kuliah Pemrograman Bergerak ini dapat disusun.

Laporan ini membahas proses implementasi aplikasi **StockMate Sembako**, yaitu aplikasi Android yang dikembangkan untuk membantu pengelolaan persediaan barang, pencatatan barang masuk, transaksi penjualan, dan laporan penjualan pada toko sembako.

Pengembangan aplikasi dilakukan menggunakan Kotlin, Jetpack Compose, dan Room Database. Laporan ini disusun sebagai dokumentasi proses pengembangan, implementasi fitur, serta pengujian aplikasi.

Diharapkan aplikasi StockMate Sembako dapat menjadi solusi digital yang membantu pengelolaan kegiatan operasional toko secara lebih terstruktur.

# BAB I
# PENDAHULUAN

## 1.1 Latar Belakang

Perkembangan teknologi informasi telah memberikan kemudahan dalam berbagai aktivitas, termasuk pengelolaan kegiatan usaha. Salah satu bidang usaha yang membutuhkan pengelolaan data secara teratur adalah toko sembako. Aktivitas seperti pencatatan persediaan barang, barang masuk, transaksi penjualan, dan pembuatan laporan membutuhkan pengelolaan yang baik agar kegiatan operasional dapat berjalan lebih efektif.

Pada toko sembako, pengelolaan persediaan yang masih dilakukan secara manual dapat menimbulkan beberapa kendala. Pemilik toko perlu memeriksa ketersediaan barang secara langsung, sehingga barang yang jumlahnya hampir habis berisiko terlupakan. Selain itu, pencatatan barang masuk dan transaksi penjualan yang belum terintegrasi dapat menyulitkan proses pemantauan stok dan rekapitulasi penjualan.

Berdasarkan permasalahan tersebut, dikembangkan aplikasi **StockMate Sembako** sebagai sistem pengelolaan persediaan dan transaksi penjualan berbasis Android. Aplikasi ini dirancang untuk membantu pemilik toko dalam mengelola data barang, mencatat barang masuk, melakukan transaksi penjualan, memperbarui jumlah stok secara otomatis, serta melihat laporan penjualan harian dan bulanan.

Aplikasi StockMate Sembako diimplementasikan menggunakan bahasa pemrograman Kotlin dengan Jetpack Compose untuk membangun antarmuka pengguna dan Room Database untuk penyimpanan data secara lokal pada perangkat Android.

Melalui pengembangan aplikasi ini, diharapkan pengelolaan persediaan dan aktivitas penjualan toko sembako dapat dilakukan secara lebih praktis, terstruktur, dan mudah dipantau.

## 1.2 Rumusan Masalah

Berdasarkan latar belakang tersebut, rumusan masalah dalam pengembangan aplikasi ini adalah:

1. Bagaimana mengembangkan aplikasi Android untuk membantu pengelolaan persediaan barang pada toko sembako?
2. Bagaimana mengimplementasikan pencatatan barang masuk dan transaksi penjualan dalam satu aplikasi?
3. Bagaimana menerapkan pembaruan stok barang secara otomatis berdasarkan transaksi penjualan?
4. Bagaimana menyediakan laporan penjualan harian dan bulanan melalui aplikasi?
5. Bagaimana mengelola dan menyimpan data aplikasi menggunakan Room Database?

## 1.3 Tujuan Pengembangan

Tujuan pengembangan aplikasi StockMate Sembako adalah:

1. Menghasilkan aplikasi Android untuk membantu pengelolaan persediaan barang toko sembako.
2. Memudahkan proses pencatatan dan pengelolaan data barang.
3. Menyediakan fitur pencatatan barang masuk dan transaksi penjualan.
4. Mengimplementasikan pembaruan stok secara otomatis ketika transaksi penjualan berhasil disimpan.
5. Menyediakan informasi laporan penjualan berdasarkan periode harian dan bulanan.
6. Menerapkan Room Database sebagai media penyimpanan data lokal.

## 1.4 Manfaat Pengembangan

Manfaat yang diharapkan dari pengembangan aplikasi StockMate Sembako adalah:

**1. Bagi Pemilik Toko**
- Memudahkan pemantauan persediaan barang.
- Membantu pencatatan barang masuk dan transaksi penjualan.
- Memudahkan pemantauan barang dengan stok menipis.
- Membantu melihat rekapitulasi penjualan harian dan bulanan.

**2. Bagi Pengembang**
- Menerapkan pengetahuan pemrograman Android menggunakan Kotlin.
- Memahami pengembangan antarmuka menggunakan Jetpack Compose.
- Mempelajari penerapan Room Database untuk penyimpanan data lokal.
- Memperoleh pengalaman dalam mengembangkan dan menguji aplikasi Android.

## 1.5 Batasan Pengembangan

Agar pengembangan aplikasi lebih terarah, batasan sistem yang diterapkan adalah:

1. Aplikasi dikembangkan untuk perangkat berbasis Android.
2. Aplikasi difokuskan pada pengelolaan persediaan dan transaksi penjualan toko sembako.
3. Pengelolaan data meliputi data barang, barang masuk, dan transaksi penjualan.
4. Pembaruan stok dilakukan berdasarkan pencatatan barang masuk dan transaksi penjualan.
5. Laporan yang disediakan mencakup laporan penjualan harian dan bulanan.
6. Data disimpan secara lokal menggunakan Room Database.
7. Aplikasi dikembangkan untuk penggunaan oleh satu pengguna pada satu perangkat


# BAB II
# ANALISIS KEBUTUHAN SISTEM

## 2.1 Analisis Sistem Berjalan

Sebelum aplikasi StockMate Sembako dikembangkan, pengelolaan persediaan dan aktivitas penjualan toko masih dilakukan secara manual.

Pemilik toko memeriksa ketersediaan barang secara langsung pada rak penyimpanan. Pencatatan barang masuk dan penjualan juga dilakukan secara manual sehingga informasi persediaan belum tersimpan dalam satu sistem digital.

Kondisi tersebut menimbulkan beberapa kendala, antara lain:

1. Pemantauan jumlah stok membutuhkan pemeriksaan barang secara langsung.
2. Barang yang hampir habis berisiko terlupakan.
3. Pencatatan barang masuk dan penjualan belum terintegrasi.
4. Perhitungan jumlah persediaan membutuhkan pencatatan secara terpisah.
5. Pembuatan rekapitulasi penjualan membutuhkan waktu dan pencatatan tambahan.

## 2.2 Analisis Sistem yang Diusulkan

Untuk mengatasi permasalahan tersebut, dikembangkan aplikasi StockMate Sembako berbasis Android.

Aplikasi ini menyediakan beberapa fungsi utama, yaitu pengelolaan data barang, pencatatan barang masuk, transaksi penjualan, pembaruan stok otomatis, riwayat transaksi, dan laporan penjualan.

Sistem menggunakan Room Database untuk menyimpan data secara lokal pada perangkat Android. Dengan demikian, operasional utama aplikasi tidak bergantung pada koneksi internet.

## 2.3 Kebutuhan Fungsional

Kebutuhan fungsional merupakan kebutuhan yang berkaitan dengan layanan atau fungsi yang harus disediakan oleh aplikasi.

| No. | Kebutuhan Fungsional | Keterangan |
|---|---|---|
| 1 | Dashboard | Menampilkan ringkasan informasi toko. |
| 2 | Manajemen Barang | Menambah, melihat, mengubah, dan menghapus data barang. |
| 3 | Barang Masuk | Mencatat penambahan jumlah persediaan barang. |
| 4 | Riwayat Barang Masuk | Menampilkan catatan barang yang telah masuk. |
| 5 | Transaksi Penjualan | Mencatat barang yang dijual dan menghitung total transaksi. |
| 6 | Pembaruan Stok | Mengurangi stok berdasarkan transaksi penjualan yang berhasil disimpan. |
| 7 | Riwayat Penjualan | Menampilkan catatan transaksi penjualan. |
| 8 | Laporan Penjualan | Menampilkan rekapitulasi penjualan harian dan bulanan. |
| 9 | Informasi Stok Menipis | Menampilkan informasi barang dengan persediaan yang rendah. |

## 2.4 Kebutuhan Nonfungsional

Kebutuhan nonfungsional berkaitan dengan karakteristik dan kualitas aplikasi.

1. **Platform:** Aplikasi dikembangkan untuk sistem operasi Android.
2. **Antarmuka:** Menggunakan Jetpack Compose dengan tampilan yang sederhana dan mudah digunakan.
3. **Penyimpanan Data:** Menggunakan Room Database untuk penyimpanan lokal.
4. **Kinerja:** Aplikasi diharapkan dapat menjalankan fungsi pencatatan dan pengelolaan data dengan baik.
5. **Kemudahan Penggunaan:** Navigasi dirancang agar pengguna dapat mengakses fitur utama dengan mudah.
6. **Konektivitas:** Operasional utama aplikasi dapat dilakukan tanpa koneksi internet karena data disimpan secara lokal.

## 2.5 Kebutuhan Perangkat Keras

Perangkat keras yang digunakan dalam proses pengembangan dan pengujian aplikasi meliputi:

1. Laptop dengan prosesor AMD Ryzen 7 Pro.
2. RAM sebesar 16 GB.
3. Penyimpanan SSD sebesar 256 GB.
4. Perangkat komputer yang digunakan untuk menjalankan Android Studio dan emulator Android.

## 2.6 Kebutuhan Perangkat Lunak

Perangkat lunak dan teknologi yang digunakan dalam pengembangan aplikasi adalah:

| No. | Perangkat Lunak/Teknologi | Fungsi |
|---|---|---|
| 1 | Windows | Sistem operasi komputer pengembangan. |
| 2 | Android Studio | Lingkungan pengembangan aplikasi Android. |
| 3 | Kotlin | Bahasa pemrograman utama. |
| 4 | Jetpack Compose | Membangun antarmuka pengguna. |
| 5 | Room Database | Mengelola penyimpanan data lokal. |
| 6 | Gradle | Mengelola konfigurasi dan proses build aplikasi. |
| 7 | GitHub | Menyimpan kode sumber dan dokumentasi proyek. |
| 8 | Android Emulator | Menjalankan dan menguji aplikasi Android. |

## 2.7 Pengguna Sistem

Aplikasi StockMate Sembako dirancang untuk digunakan oleh satu pengguna, yaitu pemilik toko sembako melalui satu perangkat Android.

Pengguna dapat mengakses seluruh fitur utama aplikasi, mulai dari pengelolaan data barang, pencatatan barang masuk, transaksi penjualan, hingga melihat laporan penjualan.


# BAB III
# PERANCANGAN SISTEM DAN ANTARMUKA

## 3.1 Gambaran Umum Perancangan Sistem

Perancangan aplikasi StockMate Sembako dilakukan untuk menentukan struktur fitur, alur penggunaan, dan tampilan antarmuka sebelum aplikasi diimplementasikan.

Pada tahap awal, rancangan UI/UX dibuat menggunakan Figma sebagai bagian dari tugas Ujian Tengah Semester (UTS). Rancangan tersebut kemudian menjadi acuan dalam proses implementasi aplikasi Android pada Ujian Akhir Semester (UAS).

Aplikasi dirancang dengan tampilan sederhana dan navigasi yang mudah dipahami agar pemilik toko dapat menggunakan fitur pengelolaan persediaan dan penjualan secara praktis.

## 3.2 Struktur Menu Aplikasi

Aplikasi StockMate Sembako memiliki empat menu navigasi utama yang dapat diakses melalui bagian bawah layar.

| No. | Menu Utama | Fungsi |
|---|---|---|
| 1 | Beranda | Menampilkan dashboard dan ringkasan informasi toko. |
| 2 | Barang | Mengelola data barang dan pencatatan barang masuk. |
| 3 | Penjualan | Melakukan transaksi dan melihat riwayat penjualan. |
| 4 | Laporan | Menampilkan laporan penjualan harian dan bulanan. |

Selain menu utama, aplikasi juga menyediakan halaman pendukung seperti formulir tambah dan edit barang, formulir barang masuk, serta halaman riwayat barang masuk dan penjualan.

## 3.3 Perancangan Alur Navigasi

Alur navigasi dirancang agar pengguna dapat berpindah antarfitur melalui menu utama maupun tombol navigasi pada halaman terkait.

Alur navigasi utama aplikasi adalah sebagai berikut:

1. Pengguna membuka aplikasi dan masuk ke halaman Beranda.
2. Pengguna memilih menu Barang untuk melihat dan mengelola data persediaan.
3. Pengguna dapat menambahkan barang atau mencatat barang masuk.
4. Pengguna memilih menu Penjualan untuk melakukan transaksi.
5. Pengguna dapat melihat riwayat transaksi penjualan.
6. Pengguna memilih menu Laporan untuk melihat rekapitulasi penjualan.

Navigasi utama tetap tersedia pada bagian bawah aplikasi sehingga pengguna dapat berpindah menu tanpa harus kembali ke halaman Beranda terlebih dahulu.

## 3.4 Perancangan Antarmuka Dashboard

Dashboard merupakan halaman utama yang menampilkan ringkasan informasi mengenai kondisi persediaan dan aktivitas toko.

Informasi yang ditampilkan meliputi ringkasan jumlah barang, informasi stok, dan ringkasan aktivitas penjualan. Dashboard juga menyediakan akses menuju fitur-fitur utama aplikasi.

Tampilan dashboard dirancang menggunakan kombinasi warna hijau dan putih untuk memberikan kesan sederhana, bersih, dan konsisten.

## 3.5 Perancangan Antarmuka Data Barang

Halaman Data Barang digunakan untuk menampilkan dan mengelola daftar barang yang tersedia di toko.

Fitur yang disediakan pada halaman ini meliputi:

1. Menampilkan daftar barang.
2. Mencari barang berdasarkan nama.
3. Menambahkan data barang baru.
4. Mengubah informasi barang.
5. Menghapus data barang.
6. Menampilkan informasi jumlah stok dan harga barang.

## 3.6 Perancangan Antarmuka Barang Masuk

Halaman Barang Masuk digunakan untuk mencatat penambahan persediaan barang.

Pada halaman ini, pengguna dapat memilih barang yang tersedia, memasukkan jumlah barang masuk, menentukan tanggal, dan menambahkan keterangan apabila diperlukan.

Data barang masuk yang disimpan akan digunakan untuk memperbarui jumlah persediaan barang dan dicatat dalam riwayat barang masuk.

## 3.7 Perancangan Antarmuka Transaksi Penjualan

Halaman Transaksi Penjualan digunakan untuk mencatat aktivitas penjualan barang.

Pengguna dapat memilih barang yang dijual, memasukkan jumlah pembelian, dan melihat perhitungan total harga transaksi secara otomatis.

Setelah transaksi berhasil disimpan, jumlah stok barang akan diperbarui sesuai dengan jumlah barang yang terjual.

## 3.8 Perancangan Antarmuka Laporan

Halaman Laporan digunakan untuk menampilkan rekapitulasi aktivitas penjualan toko.

Laporan disediakan berdasarkan dua periode, yaitu:

1. **Laporan Harian**, untuk menampilkan informasi penjualan berdasarkan tanggal.
2. **Laporan Bulanan**, untuk menampilkan informasi penjualan berdasarkan bulan.

Halaman ini membantu pengguna mengetahui ringkasan aktivitas penjualan berdasarkan periode yang dipilih.

## 3.9 Konsistensi Desain Antarmuka

Dalam pengembangan antarmuka, aplikasi menggunakan prinsip desain yang sederhana dan konsisten.

Beberapa penerapan desain tersebut meliputi:

1. Penggunaan warna hijau sebagai warna utama aplikasi.
2. Penggunaan latar belakang terang agar informasi mudah dibaca.
3. Penggunaan komponen kartu untuk menampilkan informasi.
4. Penggunaan sudut komponen yang membulat.
5. Penggunaan navigasi bawah untuk memudahkan perpindahan halaman.
6. Penggunaan formulir dengan label yang jelas untuk memudahkan input data.

# BAB IV
# IMPLEMENTASI APLIKASI ANDROID

## 4.1 Lingkungan Implementasi

Aplikasi StockMate Sembako dikembangkan menggunakan Android Studio dengan bahasa pemrograman Kotlin. Antarmuka aplikasi dibangun menggunakan Jetpack Compose, sedangkan pengelolaan penyimpanan data lokal menggunakan Room Database.

Proses pengembangan dan pengujian dilakukan menggunakan Android Emulator yang tersedia pada Android Studio.

Lingkungan implementasi yang digunakan meliputi:

| Komponen | Teknologi |
|---|---|
| IDE | Android Studio |
| Bahasa Pemrograman | Kotlin |
| UI Framework | Jetpack Compose |
| Database | Room Database |
| Build System | Gradle |
| Platform Pengujian | Android Emulator |

## 4.2 Implementasi Antarmuka Aplikasi

Implementasi antarmuka dilakukan dengan menerapkan rancangan UI/UX yang telah dibuat pada tahap UTS menggunakan Figma.

Pada tahap UAS, rancangan tersebut dikembangkan menjadi komponen antarmuka Android menggunakan Jetpack Compose.

Antarmuka aplikasi menggunakan warna hijau sebagai warna utama, latar belakang terang, komponen kartu, formulir input, serta navigasi bawah untuk mempermudah pengguna mengakses fitur aplikasi.

## 4.3 Implementasi Dashboard

Dashboard merupakan halaman awal aplikasi yang menampilkan ringkasan informasi persediaan dan aktivitas toko.

Pada halaman ini terdapat informasi ringkasan stok serta akses menuju fitur utama aplikasi.

Dashboard juga dilengkapi dengan navigasi bawah yang memungkinkan pengguna berpindah ke menu Beranda, Barang, Penjualan, dan Laporan.

## 4.4 Implementasi Manajemen Data Barang

Fitur manajemen barang digunakan untuk mengelola informasi persediaan produk yang tersedia di toko.

Fungsi yang telah diimplementasikan meliputi:

1. Menampilkan daftar barang.
2. Menambahkan data barang.
3. Mengubah data barang.
4. Menghapus data barang.
5. Mencari barang.
6. Menampilkan informasi stok dan harga barang.

Data barang yang dikelola disimpan menggunakan Room Database sehingga dapat digunakan kembali ketika aplikasi dibuka.

## 4.5 Implementasi Barang Masuk

Fitur barang masuk digunakan untuk mencatat penambahan persediaan barang.

Pengguna dapat memilih barang, memasukkan jumlah barang masuk, menentukan tanggal, serta menambahkan keterangan.

Setelah pencatatan berhasil disimpan, jumlah stok barang akan bertambah


# BAB V
# IMPLEMENTASI DATABASE ROOM

## 5.1 Pengertian Room Database

Room Database merupakan bagian dari Android Jetpack yang digunakan untuk mengelola penyimpanan data lokal pada aplikasi Android.

Pada aplikasi StockMate Sembako, Room Database digunakan sebagai media penyimpanan data agar informasi barang, pencatatan barang masuk, dan transaksi penjualan dapat disimpan pada perangkat Android.

Penggunaan Room Database memungkinkan aplikasi melakukan operasi penyimpanan dan pengambilan data tanpa harus bergantung pada server eksternal.

## 5.2 Struktur Komponen Room Database

Implementasi Room Database terdiri dari beberapa komponen utama, yaitu:

1. **Entity**

   Entity digunakan untuk merepresentasikan struktur tabel yang menyimpan data dalam database.

2. **DAO (Data Access Object)**

   DAO digunakan untuk menyediakan fungsi akses data, seperti menambahkan, membaca, memperbarui, dan menghapus data.

3. **Room Database**

   Komponen Database digunakan sebagai penghubung antara aplikasi dan database lokal serta mengatur akses terhadap DAO.

Ketiga komponen tersebut bekerja bersama untuk mengelola penyimpanan data aplikasi.

## 5.3 Pengelolaan Data Barang

Data barang disimpan dalam database agar informasi persediaan dapat digunakan oleh berbagai fitur aplikasi.

Informasi barang yang dikelola mencakup data produk, jumlah stok, satuan, dan harga sesuai dengan data yang dimasukkan oleh pengguna.

Melalui fitur manajemen barang, pengguna dapat menambahkan, melihat, mengubah, dan menghapus data barang.

## 5.4 Pengelolaan Data Barang Masuk

Pencatatan barang masuk disimpan sebagai riwayat penambahan persediaan.

Data tersebut digunakan untuk mencatat aktivitas penambahan stok sehingga pengguna dapat melihat kembali riwayat barang yang telah dimasukkan.

Ketika data barang masuk berhasil disimpan, jumlah stok barang terkait akan diperbarui.

## 5.5 Pengelolaan Data Transaksi Penjualan

Data transaksi penjualan disimpan agar setiap aktivitas penjualan dapat dicatat dan ditampilkan kembali melalui fitur riwayat penjualan.

Informasi transaksi digunakan untuk mendukung proses rekapitulasi penjualan harian dan bulanan.

Penyimpanan transaksi juga berkaitan dengan pembaruan persediaan karena jumlah stok barang akan dikurangi berdasarkan jumlah barang yang berhasil dijual.

## 5.6 Alur Pengelolaan Data

Secara umum, alur pengelolaan data pada aplikasi StockMate Sembako adalah sebagai berikut:

1. Pengguna melakukan input melalui antarmuka aplikasi.
2. Aplikasi memproses data yang dimasukkan.
3. Data disimpan atau diperbarui melalui komponen akses database.
4. Room Database mengelola penyimpanan data secara lokal.
5. Data yang tersimpan dapat diambil kembali untuk ditampilkan pada halaman aplikasi.

## 5.7 Keunggulan Penggunaan Room Database

Penggunaan Room Database pada aplikasi StockMate Sembako memiliki beberapa keunggulan:

1. Data dapat disimpan secara lokal pada perangkat Android.
2. Pengelolaan data menjadi lebih terstruktur.
3. Mendukung operasi tambah, baca, ubah, dan hapus data.
4. Memudahkan integrasi data antarfitur aplikasi.
5. Operasional utama aplikasi dapat dilakukan tanpa koneksi internet.


# BAB VI
# PENGUJIAN APLIKASI

## 6.1 Tujuan Pengujian

Pengujian aplikasi dilakukan untuk mengetahui apakah setiap fitur pada aplikasi StockMate Sembako dapat berjalan sesuai dengan kebutuhan yang telah ditentukan.

Pengujian berfokus pada fungsi utama aplikasi, yaitu pengelolaan data barang, pencatatan barang masuk, transaksi penjualan, pembaruan stok, riwayat transaksi, dan laporan penjualan.

## 6.2 Metode Pengujian

Metode pengujian yang digunakan adalah Black Box Testing. Pengujian dilakukan dengan menjalankan aplikasi dan memberikan input pada setiap fitur, kemudian mengamati apakah hasil yang ditampilkan sudah sesuai dengan hasil yang diharapkan.

Pengujian dilakukan melalui Android Emulator pada Android Studio.

## 6.3 Skenario Pengujian

Berikut merupakan skenario pengujian fitur aplikasi StockMate Sembako.

| No. | Fitur yang Diuji | Skenario Pengujian | Hasil yang Diharapkan |
|---|---|---|---|
| 1 | Dashboard | Membuka halaman utama aplikasi | Ringkasan informasi ditampilkan |
| 2 | Tambah Barang | Memasukkan data barang baru | Data barang berhasil disimpan |
| 3 | Edit Barang | Mengubah informasi barang | Data barang diperbarui |
| 4 | Hapus Barang | Menghapus data barang | Data barang terhapus |
| 5 | Barang Masuk | Memilih barang dan memasukkan jumlah stok | Stok barang bertambah |
| 6 | Riwayat Barang Masuk | Membuka halaman riwayat barang masuk | Riwayat barang masuk ditampilkan |
| 7 | Transaksi Penjualan | Memasukkan barang dan jumlah penjualan | Transaksi berhasil dicatat |
| 8 | Perhitungan Transaksi | Memasukkan jumlah barang yang dijual | Total harga dihitung secara otomatis |
| 9 | Pembaruan Stok | Menyelesaikan transaksi penjualan | Stok barang berkurang sesuai jumlah penjualan |
| 10 | Riwayat Penjualan | Membuka halaman riwayat penjualan | Data transaksi ditampilkan |
| 11 | Laporan Harian | Membuka laporan harian | Rekapitulasi penjualan harian ditampilkan |
| 12 | Laporan Bulanan | Membuka laporan bulanan | Rekapitulasi penjualan bulanan ditampilkan |
| 13 | Navigasi | Berpindah melalui menu navigasi bawah | Halaman yang dipilih dapat dibuka |

## 6.4 Hasil Pengujian

Berdasarkan pengujian yang telah dilakukan menggunakan Android Emulator, fitur-fitur utama aplikasi StockMate Sembako dapat berjalan sesuai dengan hasil yang diharapkan.

Berikut merupakan hasil pengujian aplikasi:

| No. | Fitur | Hasil Aktual | Status |
|---|---|---|---|
| 1 | Dashboard | Ringkasan informasi berhasil ditampilkan | Berhasil |
| 2 | Tambah Barang | Data barang berhasil disimpan | Berhasil |
| 3 | Edit Barang | Informasi barang berhasil diperbarui | Berhasil |
| 4 | Hapus Barang | Data barang berhasil dihapus | Berhasil |
| 5 | Barang Masuk | Stok barang berhasil bertambah | Berhasil |
| 6 | Riwayat Barang Masuk | Riwayat barang masuk berhasil ditampilkan | Berhasil |
| 7 | Transaksi Penjualan | Transaksi berhasil dicatat | Berhasil |
| 8 | Perhitungan Transaksi | Total harga berhasil dihitung otomatis | Berhasil |
| 9 | Pembaruan Stok | Stok berkurang sesuai jumlah penjualan | Berhasil |
| 10 | Riwayat Penjualan | Riwayat transaksi berhasil ditampilkan | Berhasil |
| 11 | Laporan Harian | Rekapitulasi penjualan harian berhasil ditampilkan | Berhasil |
| 12 | Laporan Bulanan | Rekapitulasi penjualan bulanan berhasil ditampilkan | Berhasil |
| 13 | Navigasi Aplikasi | Perpindahan antarhalaman berjalan dengan baik | Berhasil |

Berdasarkan hasil pengujian tersebut, seluruh fitur utama yang diuji dinyatakan berhasil berjalan sesuai dengan fungsi yang diharapkan.



## 6.5 Kesimpulan Pengujian

Pengujian dilakukan untuk memastikan bahwa fungsi-fungsi utama aplikasi StockMate Sembako telah berjalan sesuai kebutuhan. Hasil akhir pengujian digunakan sebagai dasar untuk mengevaluasi kestabilan aplikasi dan mengidentifikasi bagian yang masih perlu diperbaiki.

# BAB VII
# HASIL IMPLEMENTASI DAN PEMBAHASAN

## 7.1 Hasil Implementasi Aplikasi

Aplikasi StockMate Sembako telah dikembangkan menjadi aplikasi Android menggunakan bahasa pemrograman Kotlin dan Jetpack Compose. Aplikasi ini dirancang untuk membantu proses pengelolaan persediaan barang dan pencatatan penjualan pada toko sembako.

Implementasi aplikasi merupakan pengembangan dari rancangan UI/UX yang telah dibuat pada tahap Ujian Tengah Semester (UTS). Pada tahap Ujian Akhir Semester (UAS), rancangan tersebut direalisasikan menjadi aplikasi yang memiliki fungsi pengelolaan data dan penyimpanan lokal menggunakan Room Database.

## 7.2 Tampilan Dashboard

Halaman Dashboard merupakan halaman utama yang menampilkan ringkasan informasi mengenai kondisi persediaan dan aktivitas toko.

Halaman ini menyediakan akses menuju fitur utama aplikasi melalui navigasi bawah, yaitu Beranda, Barang, Penjualan, dan Laporan.

**Gambar 7.1 Tampilan Dashboard StockMate Sembako**

![Tampilan Dashboard](screenshots-fitur-aplikasi/dashboard-atas.png)

**Gambar 7.2 Tampilan Bagian Bawah Dashboard**

![Tampilan Dashboard Bagian Bawah](screenshots-fitur-aplikasi/dashboard-bawah.png)

## 7.3 Tampilan Manajemen Data Barang

Halaman Data Barang digunakan untuk mengelola informasi produk yang tersedia di toko. Pengguna dapat menambahkan barang baru, melihat daftar barang, mengubah informasi barang, dan menghapus data barang.

Halaman ini juga menyediakan informasi stok dan harga barang sehingga memudahkan pengguna dalam memantau persediaan.

**Gambar 7.3 Tampilan Data Barang**

![Tampilan Data Barang](screenshots-fitur-aplikasi/data-barang.png)

## 7.4 Tampilan Pencatatan Barang Masuk

Halaman Barang Masuk digunakan untuk mencatat penambahan persediaan barang. Pengguna dapat memilih barang, memasukkan jumlah barang yang diterima, mengisi tanggal masuk, serta menambahkan keterangan jika diperlukan.

Setelah pencatatan berhasil, jumlah stok barang akan bertambah dan aktivitasnya dapat dilihat melalui riwayat barang masuk.

**Gambar 7.4 Tampilan Barang Masuk**

![Tampilan Barang Masuk](screenshots-fitur-aplikasi/barang-masuk.png)

## 7.5 Tampilan Transaksi Penjualan

Halaman Transaksi Penjualan digunakan untuk mencatat barang yang terjual. Pengguna dapat memilih barang, memasukkan jumlah penjualan, dan melihat perhitungan total harga transaksi secara otomatis.

Setelah transaksi berhasil disimpan, stok barang akan berkurang sesuai jumlah barang yang terjual.

**Gambar 7.5 Tampilan Transaksi Penjualan**

![Tampilan Transaksi Penjualan](screenshots-fitur-aplikasi/transaksi-penjualan.png)

## 7.6 Tampilan Laporan Penjualan

Halaman Laporan digunakan untuk menampilkan rekapitulasi penjualan berdasarkan periode harian dan bulanan.

Fitur ini membantu pengguna mengetahui aktivitas penjualan dan total pendapatan berdasarkan data transaksi yang telah tersimpan.

**Gambar 7.6 Tampilan Laporan Penjualan**

![Tampilan Laporan Penjualan](screenshots-fitur-aplikasi/laporan-penjualan.png)

## 7.7 Pembahasan Hasil Implementasi

Berdasarkan hasil implementasi, aplikasi StockMate Sembako telah menyediakan fitur utama yang dirancang pada tahap analisis kebutuhan dan perancangan UI/UX.

Penggunaan Jetpack Compose membantu proses pembuatan antarmuka aplikasi, sedangkan Room Database digunakan untuk menyimpan data secara lokal.

Integrasi antara pencatatan barang masuk dan transaksi penjualan dengan data persediaan memungkinkan perubahan jumlah stok dilakukan berdasarkan aktivitas yang dicatat pengguna.

Dengan adanya fitur riwayat dan laporan penjualan, informasi aktivitas toko dapat dilihat kembali melalui aplikasi.

## 7.8 Keterbatasan Aplikasi

Aplikasi StockMate Sembako masih memiliki beberapa keterbatasan, antara lain:

1. Aplikasi difokuskan untuk penggunaan oleh satu pengguna pada satu perangkat Android.
2. Penyimpanan data masih menggunakan database lokal pada perangkat.
3. Aplikasi belum menyediakan sinkronisasi data secara online.
4. Aplikasi belum memiliki fitur peramalan permintaan atau prediksi kebutuhan stok barang.

# BAB VIII
# KESIMPULAN DAN SARAN

## 8.1 Kesimpulan

Berdasarkan proses analisis, perancangan, implementasi, dan pengembangan yang telah dilakukan, dapat disimpulkan bahwa:

1. Aplikasi StockMate Sembako berhasil dikembangkan sebagai aplikasi Android untuk membantu pengelolaan persediaan barang dan pencatatan penjualan pada toko sembako.
2. Aplikasi menyediakan fitur utama berupa dashboard, manajemen data barang, pencatatan barang masuk, transaksi penjualan, riwayat transaksi, serta laporan penjualan harian dan bulanan.
3. Penggunaan Kotlin dan Jetpack Compose mendukung pengembangan antarmuka aplikasi Android, sedangkan Room Database digunakan untuk penyimpanan data secara lokal.
4. Pembaruan stok secara otomatis berdasarkan pencatatan barang masuk dan transaksi penjualan membantu pengguna memantau persediaan barang dengan lebih terstruktur.
5. Pengembangan aplikasi ini merupakan kelanjutan dari rancangan UI/UX pada Ujian Tengah Semester (UTS) yang kemudian direalisasikan menjadi aplikasi Android pada Ujian Akhir Semester (UAS).

Dengan demikian, aplikasi StockMate Sembako diharapkan dapat menjadi solusi sederhana untuk membantu proses pencatatan persediaan dan penjualan pada toko sembako.

## 8.2 Saran Pengembangan

Aplikasi StockMate Sembako masih dapat dikembangkan lebih lanjut agar memiliki fungsi yang lebih lengkap. Beberapa saran pengembangan antara lain:

1. Menambahkan fitur pencadangan dan pemulihan data untuk mengurangi risiko kehilangan data.
2. Mengembangkan sinkronisasi data berbasis cloud agar data dapat diakses melalui perangkat lain.
3. Menambahkan fitur notifikasi ketika stok barang mulai menipis.
4. Menambahkan pengelolaan data supplier dan informasi pembelian barang.
5. Mengembangkan fitur analisis penjualan untuk mengetahui pola penjualan setiap barang.
6. Mengembangkan metode peramalan (forecasting) untuk membantu memperkirakan kebutuhan stok berdasarkan riwayat penjualan apabila data historis sudah mencukupi.

## 8.3 Penutup

Demikian laporan implementasi aplikasi StockMate Sembako ini disusun sebagai dokumentasi pelaksanaan Ujian Akhir Semester mata kuliah Pemrograman Bergerak.

Diharapkan aplikasi ini dapat memberikan manfaat dalam membantu pengelolaan persediaan dan pencatatan penjualan toko sembako. Selain itu, proses pengembangan aplikasi ini menjadi pengalaman dalam menerapkan konsep pemrograman Android, pengelolaan database lokal, dan perancangan antarmuka pengguna ke dalam sebuah aplikasi yang dapat digunakan secara nyata.


