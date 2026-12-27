package id.ac.uniska.pbo2.sirental.dao.memori;

import id.ac.uniska.pbo2.sirental.dao.PelangganDao;
import id.ac.uniska.pbo2.sirental.model.Pelanggan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Implementasi PelangganDao dengan penyimpanan sementara di memori. */
public class PelangganDaoMemori implements PelangganDao {
    private final List<Pelanggan> daftar = new ArrayList<>();

    public static PelangganDaoMemori denganContoh() {
        PelangganDaoMemori dao = new PelangganDaoMemori();
        dao.tambah(new Pelanggan("6371010101010001", "Andi Saputra", "081234567801", "Banjarmasin"));
        dao.tambah(new Pelanggan("6371010202020002", "Siti Rahma", "081234567802", "Banjarbaru"));
        dao.tambah(new Pelanggan("6371010303030003", "Budi Santoso", "081234567803", "Martapura"));
        return dao;
    }

    @Override
    public List<Pelanggan> semua() {
        return daftar.stream().sorted(Comparator.comparing(Pelanggan::nama)).toList();
    }

    @Override
    public List<Pelanggan> cari(String kataKunci) {
        String kata = kataKunci == null ? "" : kataKunci.trim().toLowerCase(Locale.ROOT);
        if (kata.isEmpty()) return semua();
        return daftar.stream()
                .filter(p -> p.nik().toLowerCase(Locale.ROOT).contains(kata)
                        || p.nama().toLowerCase(Locale.ROOT).contains(kata)
                        || p.nomorTelepon().toLowerCase(Locale.ROOT).contains(kata))
                .sorted(Comparator.comparing(Pelanggan::nama))
                .toList();
    }

    @Override
    public Pelanggan cariNik(String nik) {
        return daftar.stream().filter(p -> p.nik().equals(nik)).findFirst().orElse(null);
    }

    @Override
    public void tambah(Pelanggan pelanggan) {
        validasiNik(pelanggan);
        if (cariNik(pelanggan.nik()) != null) {
            throw new IllegalArgumentException("NIK sudah terdaftar.");
        }
        daftar.add(pelanggan);
    }

    @Override
    public void ubah(Pelanggan pelanggan) {
        validasiNik(pelanggan);
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).nik().equals(pelanggan.nik())) {
                daftar.set(i, pelanggan);
                return;
            }
        }
        throw new IllegalArgumentException("Data pelanggan tidak ditemukan.");
    }


    private void validasiNik(Pelanggan pelanggan) {
        if (pelanggan == null || pelanggan.nik() == null
                || !pelanggan.nik().matches("[0-9]{16}")) {
            throw new IllegalArgumentException("NIK harus tepat 16 digit angka.");
        }
    }

    @Override
    public void hapus(String nik) {
        boolean terhapus = daftar.removeIf(p -> p.nik().equals(nik));
        if (!terhapus) throw new IllegalArgumentException("Data pelanggan tidak ditemukan.");
    }
}
