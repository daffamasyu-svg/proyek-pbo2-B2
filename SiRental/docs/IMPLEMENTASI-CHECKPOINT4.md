# Implementasi Checkpoint 4 — SiRental B2

## Acuan
Implementasi mengikuti ketentuan Modul 14 bagian E dan G: transaksi melalui service, dua laporan, unit test, uji kegunaan, temuan/perbaikan, serta halaman Swing.

## Pemetaan kode
| Ketentuan | Implementasi |
|---|---|
| Transaksi melalui service | `service/TransaksiService.java` |
| Aturan sewa dan pengembalian | Validasi pelanggan, kendaraan tersedia, lama sewa, tanggal kembali, dan perhitungan denda di service |
| Transaksi database atomik | `dao/jdbc/TransaksiDaoJdbc.java` menggunakan transaksi JDBC dan commit/rollback; menyimpan penyewaan/pengembalian serta memperbarui status kendaraan |
| Laporan daftar dengan JOIN | `dao/jdbc/LaporanRentalDaoJdbc.java`, metode `daftar()` |
| Filter tanggal/status | `LaporanRentalDaoJdbc.daftar()` dan `PanelLaporan` |
| Laporan ringkasan GROUP BY | `LaporanRentalDaoJdbc.ringkasan()` |
| Ekspor CSV dan cetak | `util/EksporCsv.java`, `PanelLaporan` |
| Minimal 5 unit test | `src/test/java/id/ac/uniska/pbo2/sirental/service/TransaksiServiceTest.java` |
| Tampilan transaksi/laporan | `view/PanelTransaksi.java` + `.form`; `view/PanelLaporan.java` + `.form` |

## Aturan transaksi yang diterapkan
1. Pelanggan harus terdaftar.
2. Kendaraan harus terdaftar dan berstatus `tersedia`.
3. Lama sewa minimal 1 hari.
4. Total biaya = tarif per hari × lama sewa.
5. Saat penyewaan disimpan, status kendaraan berubah menjadi `disewa`.
6. Pengembalian hanya dapat dilakukan untuk transaksi aktif dan tanggal kembali tidak boleh sebelum tanggal sewa.
7. Denda dihitung Rp50.000 per hari setelah tanggal jatuh tempo (tanggal sewa + lama sewa). Tarif denda ini merupakan asumsi implementasi karena dokumen Checkpoint 3 tidak menetapkan nominal; konfirmasikan dengan ketentuan kelompok/dosen bila ada nominal resmi.
8. Petugas demonstrasi memakai `id_petugas = 1`; skrip SQL menyiapkan akun contoh `admin` dengan ID tersebut. Ini bukan autentikasi login.

## Menjalankan
1. Jalankan MySQL dan import `database/sirental.sql`.
2. Pastikan `config.properties` berisi URL database `sirental_b2`, user, dan password yang benar.
3. Jalankan `mvn clean test`.
4. Jika semua test lulus, jalankan `mvn exec:java`.
5. Pada tab Transaksi, pilih pelanggan/kendaraan, isi tanggal `yyyy-mm-dd` dan lama sewa, lalu proses sewa. ID transaksi ditampilkan setelah berhasil.
6. Untuk pengembalian, masukkan ID transaksi aktif dan tanggal kembali.
7. Pada tab Laporan, tentukan rentang tanggal dan status, lalu Tampilkan. Tab kedua menampilkan ringkasan per kendaraan. Pilih Ekspor CSV atau Cetak.

## Catatan verifikasi
Build Maven dan pengujian JUnit perlu dijalankan di komputer anggota/NetBeans karena Maven tidak tersedia pada lingkungan penyusunan berkas ini. Jangan menyatakan seluruh test lulus sebelum menjalankan `mvn clean test` dan menyimpan screenshot hasilnya.

## Uji kegunaan
Isi dokumen PDF `docs/Laporan-Uji-Kegunaan-Checkpoint4.pdf` setelah pengujian nyata dengan minimal 3 peserta dan 4 skenario. Jangan mengisi hasil observasi, tingkat keparahan, atau bukti screenshot berdasarkan dugaan.
