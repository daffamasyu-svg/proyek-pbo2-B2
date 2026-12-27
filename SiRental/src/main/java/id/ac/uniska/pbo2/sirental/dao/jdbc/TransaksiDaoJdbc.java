package id.ac.uniska.pbo2.sirental.dao.jdbc;
import id.ac.uniska.pbo2.sirental.config.Database;
import id.ac.uniska.pbo2.sirental.dao.TransaksiDao;
import id.ac.uniska.pbo2.sirental.model.TransaksiRental;
import java.sql.*;import java.time.LocalDate;
/** Satu transaksi database menjaga konsistensi tabel penyewaan/pengembalian dan status kendaraan. */
public class TransaksiDaoJdbc implements TransaksiDao {
 public TransaksiRental sewa(String nik,String plat,int petugas,LocalDate tanggal,int lama,double total){
  String ins="INSERT INTO penyewaan(nik,plat_nomor,id_petugas,tanggal_sewa,lama_sewa,total_biaya) VALUES(?,?,?,?,?,?)";
  try(Connection c=Database.getConnection()){
   c.setAutoCommit(false);
   try(PreparedStatement p=c.prepareStatement(ins,Statement.RETURN_GENERATED_KEYS)){
    p.setString(1,nik);p.setString(2,plat);p.setInt(3,petugas);p.setObject(4,tanggal);p.setInt(5,lama);p.setBigDecimal(6,java.math.BigDecimal.valueOf(total));p.executeUpdate();
    int id;try(ResultSet k=p.getGeneratedKeys()){if(!k.next())throw new SQLException("ID transaksi tidak tersedia.");id=k.getInt(1);}
    try(PreparedStatement u=c.prepareStatement("UPDATE kendaraan SET status='disewa' WHERE plat_nomor=? AND status='tersedia'")){u.setString(1,plat);if(u.executeUpdate()!=1)throw new SQLException("Kendaraan sudah tidak tersedia.");}
    c.commit();return new TransaksiRental(id,nik,"",plat,"",petugas,tanggal,lama,total,null,0);
   }catch(SQLException e){c.rollback();throw e;}
  }catch(SQLException e){throw new DaoJdbcException("Transaksi penyewaan gagal: "+e.getMessage(),e);}
 }
 public TransaksiRental cariAktif(int id){
  String q="SELECT p.id_penyewaan,p.nik,p.plat_nomor,p.id_petugas,p.tanggal_sewa,p.lama_sewa,p.total_biaya FROM penyewaan p LEFT JOIN pengembalian g ON g.id_penyewaan=p.id_penyewaan WHERE p.id_penyewaan=? AND g.id_pengembalian IS NULL";
  try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,id);try(ResultSet r=p.executeQuery()){if(!r.next())return null;return new TransaksiRental(r.getInt(1),r.getString(2),"",r.getString(3),"",r.getInt(4),r.getObject(5,LocalDate.class),r.getInt(6),r.getBigDecimal(7).doubleValue(),null,0);}}
  catch(SQLException e){throw new DaoJdbcException("Transaksi gagal dibaca.",e);}
 }
 public void kembalikan(int id,LocalDate tanggal,double denda){
  String q="SELECT plat_nomor FROM penyewaan WHERE id_penyewaan=?";
  try(Connection c=Database.getConnection()){c.setAutoCommit(false);String plat;
   try(PreparedStatement s=c.prepareStatement(q)){s.setInt(1,id);try(ResultSet r=s.executeQuery()){if(!r.next())throw new SQLException("Transaksi tidak ditemukan.");plat=r.getString(1);}}
   try(PreparedStatement s=c.prepareStatement("INSERT INTO pengembalian(id_penyewaan,id_petugas,tanggal_kembali,denda) VALUES(?,?,?,?)")){s.setInt(1,id);s.setInt(2,1);s.setObject(3,tanggal);s.setBigDecimal(4,java.math.BigDecimal.valueOf(denda));s.executeUpdate();}
   try(PreparedStatement s=c.prepareStatement("UPDATE kendaraan SET status='tersedia' WHERE plat_nomor=? AND status='disewa'")){s.setString(1,plat);if(s.executeUpdate()!=1)throw new SQLException("Status kendaraan tidak konsisten.");}
   c.commit();
  }catch(SQLException e){throw new DaoJdbcException("Pengembalian gagal: "+e.getMessage(),e);}
 }
}