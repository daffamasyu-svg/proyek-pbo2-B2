# SiRental - Kelompok B2 (P12)

Aplikasi desktop Java Swing untuk pengelolaan master kendaraan dan pelanggan. Tahap P12 menghubungkan kedua master ke MySQL melalui JDBC dan `PreparedStatement`.

## Anggota kelompok
| Nama | NPM | Peran |
|---|---|---|
| Daffa Masyu Abas | 2410010481 | Ketua kelompok |
| Febriawan Rezky | 2410010589 | Anggota |
| Adib Baraa Taufani | 2410010071 | Anggota |
| Randy Firmansyah | 2410010268 | Anggota |

## Teknologi
- JDK 21
- Maven
- MySQL 8 dan MySQL Connector/J 8.4.0
- Swing dan FlatLaf

## Persiapan database
1. Jalankan MySQL 8 melalui XAMPP, Laragon, atau layanan MySQL lain.
2. Buka phpMyAdmin/HeidiSQL/MySQL client.
3. Import `database/sirental.sql`. Skrip membuat database `sirental_b2`, lima tabel sesuai rancangan database, serta minimal lima contoh data pada setiap tabel master.
4. Salin `config.example.properties` menjadi `config.properties` di root proyek.
5. Sesuaikan `db.url`, `db.user`, dan `db.password` dengan MySQL lokal. Jangan commit `config.properties`.

## Menjalankan aplikasi
```bash
mvn clean compile
mvn exec:java
```
Atau buka proyek melalui Apache NetBeans dan jalankan `AplikasiSiRental.java`.

## Fitur checkPoint 3 yang diimplementasikan
- Master kendaraan: tampil, cari plat/merek, tambah, ubah, hapus.
- Master pelanggan: tampil, cari NIK/nama, tambah, ubah, hapus.
- Validasi format plat nomor, NIK 16 digit, nomor telepon, kolom wajib, tarif, dan status.
- Primary key mencegah plat nomor/NIK ganda; pesan kesalahan ditampilkan melalui dialog.
- DAO JDBC menggunakan `PreparedStatement`; `Connection`, `PreparedStatement`, dan `ResultSet` memakai try-with-resources.
- Penghapusan kendaraan berstatus `disewa` ditolak; penghapusan master yang masih direferensikan transaksi ditolak oleh foreign key.

## Struktur penting
- `database/sirental.sql` - skema dan data contoh.
- `config.example.properties` - template koneksi.
- `src/main/java/.../config/Database.java` - koneksi terpusat.
- `dao/jdbc/KendaraanDaoJdbc.java` dan `PelangganDaoJdbc.java` - implementasi JDBC.
- `dao/memori/` - implementasi memori dari checkpoint sebelumnya.

## Catatan ruang lingkup
Checkpoint ini menyelesaikan akses CRUD JDBC untuk dua tabel master sesuai instruksi P12. Modul transaksi penyewaan/pengembalian, autentikasi, dan laporan pada dokumen kebutuhan bukan bagian dari dua master CRUD yang diminta pada checkpoint ini.

## Deklarasi Penggunaan Artificial Intelligence (AI)

Dalam proses pengembangan proyek SiRental B2, kami menggunakan bantuan Artificial Intelligence (AI), yaitu ChatGPT, sebagai alat pendukung dalam memahami konsep pemrograman, membantu penyusunan dan perbaikan kode program, melakukan debugging, serta memberikan saran terkait implementasi JDBC, PreparedStatement, validasi data, dan antarmuka pengguna.

-----------------------------------------------------------------------------------------------------------------------------------------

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
