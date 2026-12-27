# SiRental – Proyek PBO 2 Kelompok B2

Aplikasi desktop Java Swing untuk pengelolaan data rental kendaraan. Repository ini merupakan kerangka **Checkpoint Proyek 2 (Modul P10)** dengan pola MVC dan penyimpanan sementara di memori.

## Identitas kelompok

| Nama | NPM | Peran |
|---|---|---|
| Daffa Masyu Abas | 2410010481 | Ketua kelompok |
| Febriawan Rezky | 2410010589 | Anggota |
| Adib Baraa Taufani | 2410010071 | Anggota |
| Randy Firmansyah | 2410010268 | Anggota |

**Topik:** Rental Kendaraan  
**Nama aplikasi:** SiRental  
**Nomor kelompok:** B2

## Teknologi

- Java JDK 21
- Maven
- Java Swing
- FlatLaf 3.5.4
- DAO dengan penyimpanan memori (belum menggunakan MySQL pada checkpoint ini)

## Struktur paket

```text
id.ac.uniska.pbo2.sirental
├── AplikasiSiRental.java
├── model
│   ├── Kendaraan.java
│   ├── Pelanggan.java
│   ├── Petugas.java
│   ├── Penyewaan.java
│   └── Pengembalian.java
├── dao
│   ├── KendaraanDao.java
│   └── PelangganDao.java
├── dao/memori
│   ├── KendaraanDaoMemori.java
│   └── PelangganDaoMemori.java
├── view
│   ├── JendelaUtama.java
│   ├── JendelaUtama.form
│   ├── PanelKendaraan.java
│   ├── PanelKendaraan.form
│   ├── DialogKendaraan.java
│   ├── DialogKendaraan.form
│   └── KendaraanTableModel.java
└── controller
    └── KendaraanController.java
```

## Fitur yang sudah tersedia

- Menampilkan data kendaraan dari `KendaraanDaoMemori`.
- Menambah kendaraan dengan validasi input dan plat nomor unik.
- Mengubah data kendaraan.
- Menghapus kendaraan, kecuali kendaraan yang berstatus `disewa`.
- Mencari kendaraan berdasarkan plat nomor atau merek.
- Data contoh kendaraan dimuat saat aplikasi dibuka.
- FlatLaf diterapkan pada antarmuka.

Interface dan implementasi `PelangganDao` juga disediakan sebagai kerangka DAO untuk master kedua. Halaman pelanggan belum dirakit pada antarmuka checkpoint ini.

> Penyimpanan masih di memori. Data yang ditambahkan atau diubah akan kembali ke data contoh ketika aplikasi ditutup dan dibuka ulang. Integrasi MySQL dan fitur transaksi bukan cakupan implementasi awal ini.

## Pemetaan terhadap Modul P10 bagian D dan F

- **Class diagram domain:** model `Kendaraan` dan `Pelanggan` menggunakan atribut sesuai dokumen kebutuhan.
- **Konsistensi diagram dan kode:** nama kelas, atribut, dan operasi DAO diselaraskan.
- **Struktur MVC:** `PanelKendaraan` tidak mengakses DAO; `KendaraanController` menjadi penghubung.
- **Repository dan README:** identitas kelompok, teknologi, struktur paket, dan cara menjalankan dicantumkan di sini.
- File `.form` disertakan untuk halaman JPanel Form dan JFrame Form.

## Deklarasi penggunaan AI

OpenAI ChatGPT digunakan untuk membantu membuatkan step, perbaikan code yang masih error membantu membuatkan draft penting pada aplikasi siRental.
