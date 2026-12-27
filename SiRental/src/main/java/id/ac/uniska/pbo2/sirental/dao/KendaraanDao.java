package id.ac.uniska.pbo2.sirental.dao;

import id.ac.uniska.pbo2.sirental.model.Kendaraan;
import java.util.List;

/** Kontrak akses data master kendaraan. */
public interface KendaraanDao {
    List<Kendaraan> semua();

    /** Mencari berdasarkan plat nomor atau merek. */
    List<Kendaraan> cari(String kataKunci);

    /** Mengembalikan null jika plat nomor tidak ditemukan. */
    Kendaraan cariPlatNomor(String platNomor);

    /** Menambahkan kendaraan; plat nomor harus unik. */
    void tambah(Kendaraan kendaraan);

    /** Mengubah data kendaraan dengan plat nomor yang sama. */
    void ubah(Kendaraan kendaraan);

    /** Menghapus kendaraan; implementasi menolak kendaraan berstatus disewa. */
    void hapus(String platNomor);
}
