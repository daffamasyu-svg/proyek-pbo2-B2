package id.ac.uniska.pbo2.sirental.model;

/**
 * Data master kendaraan SiRental.
 * Plat nomor menjadi identitas unik kendaraan.
 */
public record Kendaraan(
        String platNomor,
        String merek,
        String tipe,
        double tarifPerHari,
        String status
) {
    public static final String STATUS_TERSEDIA = "tersedia";
    public static final String STATUS_DISEWA = "disewa";

    public Kendaraan {
        platNomor = platNomor == null ? "" : platNomor.trim().toUpperCase();
        merek = merek == null ? "" : merek.trim();
        tipe = tipe == null ? "" : tipe.trim();
        status = status == null ? "" : status.trim().toLowerCase();
    }

    public Kendaraan denganStatus(String statusBaru) {
        return new Kendaraan(platNomor, merek, tipe, tarifPerHari, statusBaru);
    }
}
