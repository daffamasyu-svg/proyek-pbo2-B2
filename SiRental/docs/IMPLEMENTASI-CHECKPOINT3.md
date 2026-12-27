# Implementasi P12 - SiRental B2

## Pemetaan ketentuan repository
| Ketentuan | Lokasi |
|---|---|
| Skrip SQL | `database/sirental.sql` |
| Koneksi terpusat | `src/main/java/id/ac/uniska/pbo2/sirental/config/Database.java` |
| Template konfigurasi | `config.example.properties` |
| Pengecualian file rahasia | `.gitignore` (`config.properties`) |
| DAO JDBC kendaraan | `dao/jdbc/KendaraanDaoJdbc.java` |
| DAO JDBC pelanggan | `dao/jdbc/PelangganDaoJdbc.java` |
| CRUD kendaraan | `PanelKendaraan` + `KendaraanController` + `KendaraanDaoJdbc` |
| CRUD pelanggan | `PanelPelanggan` + `PelangganController` + `PelangganDaoJdbc` |

Semua query input memakai placeholder `?` dan binding `PreparedStatement`. Setiap operasi JDBC menutup resource menggunakan try-with-resources. Kunci master mengikuti dokumen desain: `kendaraan.plat_nomor` dan `pelanggan.nik`.

## Pengujian sebelum demonstrasi
1. Import SQL ke MySQL 8.
2. Buat `config.properties` lokal dari template.
3. Jalankan `mvn clean compile` lalu `mvn exec:java`.
4. Uji semua lima operasi pada masing-masing tab.
5. Uji duplikasi plat dan NIK, NIK kurang/lebih 16 digit, telepon tidak valid, tarif bukan angka, dan hapus kendaraan `disewa`.
6. Uji hapus pelanggan/kendaraan yang sudah direferensikan penyewaan; DB harus menolak karena foreign key.
