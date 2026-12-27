package id.ac.uniska.pbo2.sirental.dao;

import id.ac.uniska.pbo2.sirental.model.Pelanggan;
import java.util.List;

/** Kontrak akses data master pelanggan. */
public interface PelangganDao {
    List<Pelanggan> semua();

    /** Mencari berdasarkan nama atau NIK. */
    List<Pelanggan> cari(String kataKunci);

    /** Mengembalikan null jika NIK tidak ditemukan. */
    Pelanggan cariNik(String nik);

    /** Menambahkan pelanggan; NIK harus unik. */
    void tambah(Pelanggan pelanggan);

    /** Mengubah data pelanggan dengan NIK yang sama. */
    void ubah(Pelanggan pelanggan);

    void hapus(String nik);
}
