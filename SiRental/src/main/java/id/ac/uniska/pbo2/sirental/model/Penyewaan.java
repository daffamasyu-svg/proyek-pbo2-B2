package id.ac.uniska.pbo2.sirental.model;

import java.time.LocalDate;

/** Data domain penyewaan sebagaimana tercantum pada class diagram SiRental. */
public record Penyewaan(
        int idPenyewaan,
        LocalDate tanggalSewa,
        int lamaSewa,
        double totalBiaya
) {
}
