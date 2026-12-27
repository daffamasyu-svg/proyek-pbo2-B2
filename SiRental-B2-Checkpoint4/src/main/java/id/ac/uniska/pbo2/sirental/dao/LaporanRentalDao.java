package id.ac.uniska.pbo2.sirental.dao;
import id.ac.uniska.pbo2.sirental.model.*;
import java.time.LocalDate;
import java.util.List;
public interface LaporanRentalDao {
 List<BarisLaporanRental> daftar(LocalDate dari,LocalDate sampai,String status);
 List<RekapKendaraan> ringkasan(LocalDate dari,LocalDate sampai);
 List<BarisLaporanRental> transaksiAktif();
}