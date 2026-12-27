# SiRental B2 — Checkpoint 4

Aplikasi desktop Java Swing untuk pengelolaan data kendaraan, pelanggan, transaksi penyewaan/pengembalian, dan laporan.

## Teknologi
- Java 21, Maven
- Swing + FlatLaf
- MySQL 8 + JDBC (`PreparedStatement`)
- JUnit 5

## Persiapan
1. Import `database/sirental.sql` ke MySQL.
2. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan user/password database.
3. Jalankan:
   ```bash
   mvn clean test
   mvn exec:java
   ```

## Fitur Checkpoint 4
- Transaksi penyewaan dan pengembalian melalui `TransaksiService`.
- Perubahan status kendaraan disimpan bersama transaksi database.
- Laporan daftar transaksi memakai JOIN dengan filter tanggal dan status.
- Ringkasan transaksi per kendaraan memakai GROUP BY.
- Ekspor CSV dan cetak.
- Unit test service transaksi.

## Dokumentasi
Lihat `docs/IMPLEMENTASI-CHECKPOINT4.md` dan template `docs/Laporan-Uji-Kegunaan-Checkpoint4.pdf`.

## Catatan
Nominal denda sementara Rp50.000/hari setelah jatuh tempo dan petugas demonstrasi memakai ID 1. Pastikan aturan tersebut sesuai kesepakatan kelompok/dosen sebelum demo.
