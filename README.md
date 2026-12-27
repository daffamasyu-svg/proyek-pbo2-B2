# SiRental – Proyek PBO 2 Kelompok B2

Aplikasi desktop Java Swing untuk pengelolaan data rental kendaraan dengan pola arsitektur **MVC (Model-View-Controller)**. Dokumen ini mencatat progres pengembangan secara berkesinambungan mulai dari **Checkpoint Proyek 2 (Modul P10)** hingga **Checkpoint Proyek 3 (Modul P12)**.

## Identitas Kelompok

| Nama | NPM | Peran |
|---|---|---|
| Daffa Masyu Abas | 2410010481 | Ketua kelompok |
| Febriawan Rezky | 2410010589 | Anggota |
| Adib Baraa Taufani | 2410010071 | Anggota |
| Randy Firmansyah | 2410010268 | Anggota |

- **Topik:** Rental Kendaraan
- **Nama Aplikasi:** SiRental
- **Nomor Kelompok:** B2

## Teknologi

- Java JDK 21
- Maven
- Java Swing & FlatLaf 3.5.4
- MySQL 8 & MySQL Connector/J 8.4.0 (JDBC & `PreparedStatement`)
- DAO Pattern (Implementasi Memori pada P10 & JDBC pada P12)

## Persiapan Database (P12)

1. Jalankan MySQL 8 melalui XAMPP, Laragon, atau layanan MySQL lain.
2. Buka phpMyAdmin, HeidiSQL, atau MySQL client.
3. Import file `database/sirental.sql`. Skrip ini akan membuat database `sirental_b2`, lima tabel sesuai rancangan database, serta minimal lima contoh data pada setiap tabel master.
4. Salin `config.example.properties` menjadi `config.properties` di root proyek.
5. Sesuaikan `db.url`, `db.user`, dan `db.password` dengan konfigurasi MySQL lokal. **Jangan commit `config.properties`.**

## Menjalankan Aplikasi

```bash
mvn clean compile
mvn exec:java
```
Atau buka proyek melalui Apache NetBeans dan jalankan kelas `AplikasiSiRental.java`.

## Struktur Proyek & Paket

- `database/sirental.sql` – Skema database dan data contoh.
- `config.example.properties` – Template konfigurasi koneksi database.
- `src/main/java/id/ac/uniska/pbo2/sirental/`
  - `AplikasiSiRental.java`
  - `config/Database.java` – Koneksi terpusat ke MySQL.
  - `model/` – `Kendaraan.java`, `Pelanggan.java`, `Petugas.java`, `Penyewaan.java`, `Pengembalian.java`
  - `dao/` – `KendaraanDao.java`, `PelangganDao.java`
  - `dao/memori/` – `KendaraanDaoMemori.java`, `PelangganDaoMemori.java` (implementasi dari Checkpoint P10)
  - `dao/jdbc/` – `KendaraanDaoJdbc.java`, `PelangganDaoJdbc.java` (implementasi dari Checkpoint P12)
  - `view/` – `JendelaUtama` (`.java`/`.form`), `PanelKendaraan` (`.java`/`.form`), `DialogKendaraan` (`.java`/`.form`), `KendaraanTableModel.java` (serta komponen antarmuka pelanggan pada P12)
  - `controller/` – `KendaraanController.java`

---

## Riwayat Progres Pengembangan

### Checkpoint Proyek 3 (Modul P12) – Integrasi MySQL JDBC (Terkini)
Tahap ini menghubungkan kedua master (kendaraan dan pelanggan) ke MySQL melalui JDBC dan `PreparedStatement`.

**Fitur yang diimplementasikan:**
- **Master Kendaraan:** tampil, cari plat/merek, tambah, ubah, dan hapus.
- **Master Pelanggan:** tampil, cari NIK/nama, tambah, ubah, dan hapus.
- **Validasi Input:** validasi format plat nomor, NIK 16 digit, nomor telepon, kolom wajib, tarif, dan status.
- **Integritas Data:** Primary key mencegah plat nomor/NIK ganda; pesan kesalahan ditampilkan melalui dialog.
- **Standar JDBC:** DAO JDBC menggunakan `PreparedStatement`; serta `Connection`, `PreparedStatement`, dan `ResultSet` menggunakan `try-with-resources`.
- **Aturan Bisnis Penghapusan:** penghapusan kendaraan berstatus `disewa` ditolak; penghapusan data master yang masih direferensikan oleh tabel transaksi ditolak oleh *foreign key*.

**Catatan Ruang Lingkup:**
Checkpoint ini menyelesaikan akses CRUD JDBC untuk dua tabel master sesuai instruksi P12. Modul transaksi penyewaan/pengembalian, autentikasi, dan laporan pada dokumen kebutuhan bukan bagian dari dua master CRUD yang diminta pada checkpoint ini.

### Checkpoint Proyek 2 (Modul P10) – Kerangka MVC & Memori
Tahap awal yang membangun kerangka aplikasi dengan pola MVC dan penyimpanan sementara di memori.

**Fitur yang diimplementasikan:**
- Menampilkan data kendaraan dari `KendaraanDaoMemori` (data contoh dimuat saat aplikasi dibuka).
- Menambah kendaraan dengan validasi input dan plat nomor unik, mengubah, menghapus (kecuali status `disewa`), serta mencari berdasarkan plat nomor atau merek.
- Antarmuka modern menggunakan FlatLaf.
- Kerangka interface dan implementasi `PelangganDao` disediakan sebagai persiapan untuk master kedua (halaman pelanggan belum dirakit pada antarmuka P10).

**Pemetaan terhadap Modul P10 bagian D dan F:**
- **Class diagram domain:** model `Kendaraan` dan `Pelanggan` menggunakan atribut sesuai dokumen kebutuhan.
- **Konsistensi diagram dan kode:** nama kelas, atribut, dan operasi DAO diselaraskan.
- **Struktur MVC:** `PanelKendaraan` tidak mengakses DAO secara langsung; `KendaraanController` menjadi penghubung.
- **Repository dan README:** identitas kelompok, teknologi, struktur paket, dan cara menjalankan didokumentasikan dengan lengkap.
- File `.form` disertakan untuk halaman JPanel Form dan JFrame Form.

---

## Deklarasi Penggunaan Artificial Intelligence (AI)

Dalam proses pengembangan proyek SiRental B2 (mulai dari tahap P10 hingga P12), kami menggunakan bantuan Artificial Intelligence (AI), yaitu OpenAI ChatGPT, sebagai alat pendukung dalam:
- Memahami konsep pemrograman dan membuatkan langkah-langkah (*step-by-step*) pengembangan.
- Membantu penyusunan draf penting serta perbaikan kode program yang mengalami error (*debugging*).
- Memberikan saran terkait implementasi JDBC, `PreparedStatement`, validasi data, dan antarmuka pengguna.
