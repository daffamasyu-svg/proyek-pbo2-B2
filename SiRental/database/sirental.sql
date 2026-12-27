-- SiRental Kelompok B2 - skema dan data contoh master P12
-- Dibuat sesuai Bagian 10 Dokumen Kebutuhan dan Desain.
CREATE DATABASE IF NOT EXISTS sirental_b2 CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE sirental_b2;

CREATE TABLE IF NOT EXISTS kendaraan (
  plat_nomor VARCHAR(15) NOT NULL,
  merek VARCHAR(50) NOT NULL,
  tipe VARCHAR(50) NOT NULL,
  tarif_per_hari DECIMAL(12,2) NOT NULL,
  status VARCHAR(10) NOT NULL,
  PRIMARY KEY (plat_nomor),
  CONSTRAINT chk_kendaraan_status CHECK (status IN ('tersedia','disewa'))
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS pelanggan (
  nik VARCHAR(16) NOT NULL,
  nama VARCHAR(100) NOT NULL,
  nomor_telepon VARCHAR(15) NOT NULL,
  alamat VARCHAR(255) NOT NULL,
  PRIMARY KEY (nik)
) ENGINE=InnoDB;

-- Tabel transaksi dan petugas sesuai rancangan SiRental.
CREATE TABLE IF NOT EXISTS petugas (
  id_petugas INT NOT NULL AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL,
  password_hash VARCHAR(60) NOT NULL,
  PRIMARY KEY (id_petugas), UNIQUE KEY uq_petugas_username (username)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS penyewaan (
  id_penyewaan INT NOT NULL AUTO_INCREMENT,
  nik VARCHAR(16) NOT NULL,
  plat_nomor VARCHAR(15) NOT NULL,
  id_petugas INT NOT NULL,
  tanggal_sewa DATE NOT NULL,
  lama_sewa INT NOT NULL,
  total_biaya DECIMAL(12,2) NOT NULL,
  PRIMARY KEY (id_penyewaan),
  CONSTRAINT fk_penyewaan_pelanggan FOREIGN KEY (nik) REFERENCES pelanggan(nik),
  CONSTRAINT fk_penyewaan_kendaraan FOREIGN KEY (plat_nomor) REFERENCES kendaraan(plat_nomor),
  CONSTRAINT fk_penyewaan_petugas FOREIGN KEY (id_petugas) REFERENCES petugas(id_petugas),
  CONSTRAINT chk_penyewaan_lama CHECK (lama_sewa > 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS pengembalian (
  id_pengembalian INT NOT NULL AUTO_INCREMENT,
  id_penyewaan INT NOT NULL,
  id_petugas INT NOT NULL,
  tanggal_kembali DATE NOT NULL,
  denda DECIMAL(12,2) NOT NULL DEFAULT 0,
  PRIMARY KEY (id_pengembalian), UNIQUE KEY uq_pengembalian_penyewaan (id_penyewaan),
  CONSTRAINT fk_pengembalian_penyewaan FOREIGN KEY (id_penyewaan) REFERENCES penyewaan(id_penyewaan),
  CONSTRAINT fk_pengembalian_petugas FOREIGN KEY (id_petugas) REFERENCES petugas(id_petugas),
  CONSTRAINT chk_pengembalian_denda CHECK (denda >= 0)
) ENGINE=InnoDB;

-- Contoh data master minimal 5 baris per tabel. Aman dijalankan ulang tanpa duplikasi.
INSERT INTO kendaraan (plat_nomor,merek,tipe,tarif_per_hari,status) VALUES
('DA 1234 AB','Toyota','Avanza',350000.00,'tersedia'),
('DA 3456 GH','Suzuki','Ertiga',325000.00,'tersedia'),
('DA 5678 CD','Honda','Brio',275000.00,'tersedia'),
('DA 7890 JK','Daihatsu','Xenia',300000.00,'tersedia'),
('DA 9012 EF','Mitsubishi','Xpander',400000.00,'disewa')
ON DUPLICATE KEY UPDATE merek=VALUES(merek), tipe=VALUES(tipe), tarif_per_hari=VALUES(tarif_per_hari), status=VALUES(status);

INSERT INTO pelanggan (nik,nama,nomor_telepon,alamat) VALUES
('6371010101010001','Andi Saputra','081234567801','Banjarmasin'),
('6371010202020002','Siti Rahma','081234567802','Banjarbaru'),
('6371010303030003','Budi Santoso','081234567803','Martapura'),
('6371010404040004','Rina Amelia','081234567804','Banjarmasin'),
('6371010505050005','Fajar Ramadhan','081234567805','Gambut')
ON DUPLICATE KEY UPDATE nama=VALUES(nama), nomor_telepon=VALUES(nomor_telepon), alamat=VALUES(alamat);

-- Petugas contoh untuk transaksi demonstrasi (id tetap 1 agar konsisten dengan form).
INSERT INTO petugas (id_petugas, username, password_hash)
VALUES (1, 'admin', 'demo-hash')
ON DUPLICATE KEY UPDATE username=VALUES(username);

