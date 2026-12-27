# Catatan Implementasi Checkpoint 2

## Batas implementasi

Proyek ini menyiapkan kerangka yang diminta pada Modul P10 bagian D:
- Paket `model`, `dao`, `dao.memori`, `view`, dan `controller`.
- FlatLaf 3.5.4.
- Model domain sesuai class diagram SiRental: Kendaraan, Pelanggan, Petugas, Penyewaan, Pengembalian.
- Interface dan DAO memori untuk dua master: Kendaraan dan Pelanggan.
- Halaman master Kendaraan berbentuk `JPanel Form` (`PanelKendaraan.java` dan `PanelKendaraan.form`).
- JFrame perakit aplikasi dan dialog input kendaraan juga disertai file `.form`.

## Batas fitur

Yang dijalankan pada checkpoint ini adalah CRUD master kendaraan dan pencarian. DAO pelanggan sudah tersedia sebagai kerangka master kedua, tetapi belum dipasangkan dengan halaman Swing. Modul transaksi penyewaan/pengembalian, login, laporan, dan koneksi MySQL tidak diklaim selesai pada checkpoint ini.

## Hubungan MVC

- `PanelKendaraan` bertanggung jawab pada komponen Swing, mengambil pilihan pengguna, dan menampilkan pesan/data.
- `KendaraanController` memasang listener, melakukan alur tambah/ubah/hapus/cari, dan memanggil interface `KendaraanDao`.
- `KendaraanDaoMemori` mengelola koleksi data kendaraan di memori.
- `KendaraanDao` adalah kontrak sehingga implementasi penyimpanan dapat diganti tanpa membuat view mengetahui detail penyimpanan.

## Verifikasi lokal

Source Java diperiksa dengan JDK 21. Uji dasar DAO memeriksa data contoh, pencarian, penambahan, dan penolakan penghapusan kendaraan berstatus `disewa`. Build Maven tetap perlu dijalankan di NetBeans/komputer anggota karena Maven tidak tersedia pada lingkungan pembuatan berkas ini.
