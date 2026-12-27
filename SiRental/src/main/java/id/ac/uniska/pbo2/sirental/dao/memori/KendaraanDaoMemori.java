package id.ac.uniska.pbo2.sirental.dao.memori;

import id.ac.uniska.pbo2.sirental.dao.KendaraanDao;
import id.ac.uniska.pbo2.sirental.model.Kendaraan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Implementasi KendaraanDao dengan penyimpanan sementara di memori. */
public class KendaraanDaoMemori implements KendaraanDao {
    private final List<Kendaraan> daftar = new ArrayList<>();

    public static KendaraanDaoMemori denganContoh() {
        KendaraanDaoMemori dao = new KendaraanDaoMemori();
        dao.tambah(new Kendaraan("DA 1234 AB", "Toyota", "Avanza", 350000, "tersedia"));
        dao.tambah(new Kendaraan("DA 5678 CD", "Honda", "Brio", 275000, "tersedia"));
        dao.tambah(new Kendaraan("DA 9012 EF", "Mitsubishi", "Xpander", 400000, "disewa"));
        dao.tambah(new Kendaraan("DA 3456 GH", "Suzuki", "Ertiga", 325000, "tersedia"));
        return dao;
    }

    @Override
    public List<Kendaraan> semua() {
        return daftar.stream()
                .sorted(Comparator.comparing(Kendaraan::platNomor))
                .toList();
    }

    @Override
    public List<Kendaraan> cari(String kataKunci) {
        String kata = kataKunci == null ? "" : kataKunci.trim().toLowerCase(Locale.ROOT);
        if (kata.isEmpty()) return semua();
        return daftar.stream()
                .filter(k -> k.platNomor().toLowerCase(Locale.ROOT).contains(kata)
                        || k.merek().toLowerCase(Locale.ROOT).contains(kata))
                .sorted(Comparator.comparing(Kendaraan::platNomor))
                .toList();
    }

    @Override
    public Kendaraan cariPlatNomor(String platNomor) {
        return daftar.stream()
                .filter(k -> k.platNomor().equalsIgnoreCase(platNomor))
                .findFirst().orElse(null);
    }

    @Override
    public void tambah(Kendaraan kendaraan) {
        if (cariPlatNomor(kendaraan.platNomor()) != null) {
            throw new IllegalArgumentException("Plat nomor sudah terdaftar.");
        }
        daftar.add(kendaraan);
    }

    @Override
    public void ubah(Kendaraan kendaraan) {
        for (int i = 0; i < daftar.size(); i++) {
            Kendaraan lama = daftar.get(i);
            if (lama.platNomor().equalsIgnoreCase(kendaraan.platNomor())) {
                daftar.set(i, kendaraan);
                return;
            }
        }
        throw new IllegalArgumentException("Data kendaraan tidak ditemukan.");
    }

    @Override
    public void hapus(String platNomor) {
        Kendaraan kendaraan = cariPlatNomor(platNomor);
        if (kendaraan == null) {
            throw new IllegalArgumentException("Data kendaraan tidak ditemukan.");
        }
        if (Kendaraan.STATUS_DISEWA.equals(kendaraan.status())) {
            throw new IllegalStateException("Kendaraan berstatus disewa tidak dapat dihapus.");
        }
        daftar.removeIf(k -> k.platNomor().equalsIgnoreCase(platNomor));
    }
}
