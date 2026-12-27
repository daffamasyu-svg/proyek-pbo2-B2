package id.ac.uniska.pbo2.sirental.model;

import java.time.LocalDate;

/** Data domain pengembalian sebagaimana tercantum pada class diagram SiRental. */
public record Pengembalian(
        int idPengembalian,
        LocalDate tanggalKembali,
        double denda
) {
}
