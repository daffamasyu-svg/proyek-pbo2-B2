package id.ac.uniska.pbo2.sirental.model;
import java.time.LocalDate;
public record BarisLaporanRental(int id, String nik, String pelanggan, String platNomor,
 String kendaraan, LocalDate tanggalSewa, int lamaSewa, double totalBiaya,
 LocalDate tanggalKembali, double denda) {
 public String status(){ return tanggalKembali == null ? "Disewa" : "Dikembalikan"; }
}