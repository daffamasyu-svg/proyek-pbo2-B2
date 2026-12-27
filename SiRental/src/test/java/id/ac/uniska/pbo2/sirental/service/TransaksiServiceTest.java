package id.ac.uniska.pbo2.sirental.service;
import static org.junit.jupiter.api.Assertions.*;
import id.ac.uniska.pbo2.sirental.dao.*;import id.ac.uniska.pbo2.sirental.dao.memori.*;
import id.ac.uniska.pbo2.sirental.model.*;import java.time.LocalDate;import java.util.*;
import org.junit.jupiter.api.*;
class TransaksiServiceTest{
 private PelangganDaoMemori pelanggan;private KendaraanDaoMemori kendaraan;private MemoriTransaksi transaksi;private TransaksiService service;private final LocalDate tanggal=LocalDate.of(2026,12,1);
 @BeforeEach void setup(){pelanggan=new PelangganDaoMemori();pelanggan.tambah(new Pelanggan("6371010101010001","Andi","081234567801","Banjarmasin"));kendaraan=new KendaraanDaoMemori();kendaraan.tambah(new Kendaraan("DA 1234 AB","Toyota","Avanza",350000,"tersedia"));transaksi=new MemoriTransaksi();service=new TransaksiService(pelanggan,kendaraan,transaksi);}
 @Test void sewaBerhasilDanHitungTotal()throws Exception{var t=service.sewa("6371010101010001","DA 1234 AB",1,tanggal,3);assertEquals(1050000,t.totalBiaya());assertEquals("disewa",kendaraan.cariPlatNomor("DA 1234 AB").status());}
 @Test void tolakPelangganTidakAda(){assertThrows(AturanTransaksiException.class,()->service.sewa("000","DA 1234 AB",1,tanggal,2));}
 @Test void tolakKendaraanTidakAda(){assertThrows(AturanTransaksiException.class,()->service.sewa("6371010101010001","XX",1,tanggal,2));}
 @Test void tolakKendaraanSedangDisewa(){kendaraan.ubah(kendaraan.cariPlatNomor("DA 1234 AB").denganStatus("disewa"));assertThrows(AturanTransaksiException.class,()->service.sewa("6371010101010001","DA 1234 AB",1,tanggal,2));}
 @Test void tolakLamaSewaTidakValid(){assertThrows(AturanTransaksiException.class,()->service.sewa("6371010101010001","DA 1234 AB",1,tanggal,0));}
 @Test void pengembalianMengubahStatusDanMenghitungDenda()throws Exception{var t=service.sewa("6371010101010001","DA 1234 AB",1,tanggal,2);double d=service.kembalikan(t.id(),tanggal.plusDays(4));assertEquals(100000,d);assertEquals("tersedia",kendaraan.cariPlatNomor("DA 1234 AB").status());}
 @Test void tolakPengembalianKeduaKali()throws Exception{var t=service.sewa("6371010101010001","DA 1234 AB",1,tanggal,2);service.kembalikan(t.id(),tanggal.plusDays(2));assertThrows(AturanTransaksiException.class,()->service.kembalikan(t.id(),tanggal.plusDays(3)));}
 class MemoriTransaksi implements TransaksiDao{
  private int seq=1;private final Map<Integer,TransaksiRental> data=new HashMap<>();
  public TransaksiRental sewa(String nik,String plat,int petugas,LocalDate t,int lama,double total){var x=new TransaksiRental(seq++,nik,"",plat,"",petugas,t,lama,total,null,0);data.put(x.id(),x);kendaraan.ubah(kendaraan.cariPlatNomor(plat).denganStatus("disewa"));return x;}
  public void kembalikan(int id,LocalDate t,double d){var x=data.get(id);data.put(id,new TransaksiRental(x.id(),x.nik(),x.namaPelanggan(),x.platNomor(),x.kendaraan(),x.idPetugas(),x.tanggalSewa(),x.lamaSewa(),x.totalBiaya(),t,d));kendaraan.ubah(kendaraan.cariPlatNomor(x.platNomor()).denganStatus("tersedia"));}
  public TransaksiRental cariAktif(int id){var x=data.get(id);return x==null||x.sudahKembali()?null:x;}
 }
}
