package id.ac.uniska.pbo2.sirental.dao.jdbc;

import id.ac.uniska.pbo2.sirental.model.Kendaraan;
import id.ac.uniska.pbo2.sirental.model.Pelanggan;
import java.util.regex.Pattern;

final class JdbcValidasi {
    private static final Pattern PLAT = Pattern.compile("^[A-Z]{1,2}\\s[0-9]{1,4}\\s[A-Z]{1,3}$");
    private static final Pattern NIK = Pattern.compile("^[0-9]{16}$");
    private static final Pattern TELEPON = Pattern.compile("^[0-9+][0-9 -]{7,14}$");
    private JdbcValidasi() { }
    static void kendaraan(Kendaraan k) {
        if (k == null) throw new IllegalArgumentException("Data kendaraan wajib diisi.");
        if (!PLAT.matcher(k.platNomor()).matches()) throw new IllegalArgumentException("Format plat nomor tidak valid. Contoh: DA 1234 AB.");
        if (k.merek().isBlank() || k.merek().length()>50) throw new IllegalArgumentException("Merek wajib diisi (maksimal 50 karakter).");
        if (k.tipe().isBlank() || k.tipe().length()>50) throw new IllegalArgumentException("Tipe wajib diisi (maksimal 50 karakter).");
        if (!Double.isFinite(k.tarifPerHari()) || k.tarifPerHari()<=0 || k.tarifPerHari()>9999999999.99) throw new IllegalArgumentException("Tarif harus angka lebih dari 0 dan sesuai batas DECIMAL(12,2).");
        if (!Kendaraan.STATUS_TERSEDIA.equals(k.status()) && !Kendaraan.STATUS_DISEWA.equals(k.status())) throw new IllegalArgumentException("Status harus tersedia atau disewa.");
    }
    static void pelanggan(Pelanggan p) {
        if (p == null) throw new IllegalArgumentException("Data pelanggan wajib diisi.");
        if (!NIK.matcher(p.nik()).matches()) throw new IllegalArgumentException("NIK harus tepat 16 digit angka.");
        if (p.nama().isBlank() || p.nama().length()>100) throw new IllegalArgumentException("Nama wajib diisi (maksimal 100 karakter).");
        if (!TELEPON.matcher(p.nomorTelepon()).matches() || p.nomorTelepon().length()>15) throw new IllegalArgumentException("Format nomor telepon tidak valid (maksimal 15 karakter).");
        if (p.alamat().isBlank() || p.alamat().length()>255) throw new IllegalArgumentException("Alamat wajib diisi (maksimal 255 karakter).");
    }
}
