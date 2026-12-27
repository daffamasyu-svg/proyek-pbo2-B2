package id.ac.uniska.pbo2.sirental.service;
import id.ac.uniska.pbo2.sirental.dao.*;
import id.ac.uniska.pbo2.sirental.model.*;
import java.time.LocalDate;
import java.util.logging.Logger;
/** Aturan bisnis penyewaan dan pengembalian berada di service, bukan view. */
public class TransaksiService {
 private static final Logger LOG=Logger.getLogger(TransaksiService.class.getName());
 private final PelangganDao pelangganDao; private final KendaraanDao kendaraanDao; private final TransaksiDao transaksiDao;
 public TransaksiService(PelangganDao p,KendaraanDao k,TransaksiDao t){pelangganDao=p;kendaraanDao=k;transaksiDao=t;}
 public TransaksiRental sewa(String nik,String plat,int idPetugas,LocalDate tanggal,int lama)throws AturanTransaksiException{
  if(nik==null||nik.isBlank()||pelangganDao.cariNik(nik)==null)throw new AturanTransaksiException("Pelanggan tidak ditemukan.");
  Kendaraan k=kendaraanDao.cariPlatNomor(plat);
  if(k==null)throw new AturanTransaksiException("Kendaraan tidak ditemukan.");
  if(!Kendaraan.STATUS_TERSEDIA.equals(k.status()))throw new AturanTransaksiException("Kendaraan sedang disewa.");
  if(tanggal==null)throw new AturanTransaksiException("Tanggal sewa wajib diisi.");
  if(lama<1)throw new AturanTransaksiException("Lama sewa minimal 1 hari.");
  double total=k.tarifPerHari()*lama;
  TransaksiRental hasil=transaksiDao.sewa(nik,plat,idPetugas,tanggal,lama,total);
  LOG.info("Transaksi sewa berhasil: "+hasil.id()); return hasil;
 }
 public double kembalikan(int id,LocalDate tanggal)throws AturanTransaksiException{
  TransaksiRental t=transaksiDao.cariAktif(id);
  if(t==null)throw new AturanTransaksiException("Transaksi aktif tidak ditemukan atau sudah dikembalikan.");
  if(tanggal==null||tanggal.isBefore(t.tanggalSewa()))throw new AturanTransaksiException("Tanggal kembali tidak boleh sebelum tanggal sewa.");
  double denda=Math.max(0,java.time.temporal.ChronoUnit.DAYS.between(t.tanggalSewa().plusDays(t.lamaSewa()),tanggal))*50000d;
  transaksiDao.kembalikan(id,tanggal,denda); LOG.info("Pengembalian transaksi "+id+" berhasil."); return denda;
 }
}