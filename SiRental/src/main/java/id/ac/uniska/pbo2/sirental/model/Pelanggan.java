package id.ac.uniska.pbo2.sirental.model;

/**
 * Data master pelanggan SiRental.
 * NIK menjadi identitas unik pelanggan.
 */
public record Pelanggan(
        String nik,
        String nama,
        String nomorTelepon,
        String alamat
) {
    public Pelanggan {
        nik = nik == null ? "" : nik.trim();
        nama = nama == null ? "" : nama.trim();
        nomorTelepon = nomorTelepon == null ? "" : nomorTelepon.trim();
        alamat = alamat == null ? "" : alamat.trim();
    }
}
