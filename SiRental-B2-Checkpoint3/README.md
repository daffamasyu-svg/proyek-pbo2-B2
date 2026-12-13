# SiRental - Kelompok B2 (P12)

Aplikasi desktop Java Swing untuk pengelolaan master kendaraan dan pelanggan. Tahap P12 menghubungkan kedua master ke MySQL melalui JDBC dan `PreparedStatement`.

## Anggota kelompok
- Daffa Masyu Abas (2410010481) - Ketua
- Febriawan Rezky (2410010589)
- Adib Baraa Taufani (2410010071)
- Randy Firmansyah (2410010268)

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