package id.ac.uniska.pbo2.sirental.dao.jdbc;

import id.ac.uniska.pbo2.sirental.config.Database;
import id.ac.uniska.pbo2.sirental.dao.KendaraanDao;
import id.ac.uniska.pbo2.sirental.model.Kendaraan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Implementasi DAO kendaraan menggunakan JDBC dan PreparedStatement. */
public class KendaraanDaoJdbc implements KendaraanDao {
    private static final String KOLOM = "plat_nomor, merek, tipe, tarif_per_hari, status";
    private Kendaraan map(ResultSet rs) throws SQLException { return new Kendaraan(rs.getString("plat_nomor"),rs.getString("merek"),rs.getString("tipe"),rs.getBigDecimal("tarif_per_hari").doubleValue(),rs.getString("status")); }
    @Override public List<Kendaraan> semua() { return query("SELECT "+KOLOM+" FROM kendaraan ORDER BY plat_nomor", null); }
    @Override public List<Kendaraan> cari(String kata) { return query("SELECT "+KOLOM+" FROM kendaraan WHERE plat_nomor LIKE ? OR merek LIKE ? ORDER BY plat_nomor", ps -> {String q="%"+(kata==null?"":kata.trim())+"%"; ps.setString(1,q); ps.setString(2,q);}); }
    @Override public Kendaraan cariPlatNomor(String plat) { List<Kendaraan> r=query("SELECT "+KOLOM+" FROM kendaraan WHERE plat_nomor = ?",ps->ps.setString(1,plat)); return r.isEmpty()?null:r.get(0); }
    private List<Kendaraan> query(String sql, Binder binder) { List<Kendaraan> data=new ArrayList<>(); try(Connection c=Database.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){if(binder!=null)binder.bind(ps); try(ResultSet rs=ps.executeQuery()){while(rs.next())data.add(map(rs));} return data;}catch(SQLException e){throw gagal("Gagal membaca data kendaraan",e);} }
    @Override public void tambah(Kendaraan k) { JdbcValidasi.kendaraan(k); String sql="INSERT INTO kendaraan (plat_nomor,merek,tipe,tarif_per_hari,status) VALUES (?,?,?,?,?)"; update(sql,ps->isi(ps,k),"Plat nomor sudah terdaftar atau data kendaraan tidak sesuai."); }
    @Override public void ubah(Kendaraan k) { JdbcValidasi.kendaraan(k); String sql="UPDATE kendaraan SET merek=?, tipe=?, tarif_per_hari=?, status=? WHERE plat_nomor=?"; int n=update(sql,ps->{ps.setString(1,k.merek());ps.setString(2,k.tipe());ps.setBigDecimal(3,java.math.BigDecimal.valueOf(k.tarifPerHari()));ps.setString(4,k.status());ps.setString(5,k.platNomor());},"Gagal mengubah kendaraan."); if(n==0)throw new DaoJdbcException("Data kendaraan tidak ditemukan."); }
    @Override public void hapus(String plat) { Kendaraan k=cariPlatNomor(plat); if(k==null)throw new DaoJdbcException("Data kendaraan tidak ditemukan."); if(Kendaraan.STATUS_DISEWA.equals(k.status()))throw new IllegalStateException("Kendaraan berstatus disewa tidak dapat dihapus."); int n=update("DELETE FROM kendaraan WHERE plat_nomor=?",ps->ps.setString(1,plat),"Kendaraan tidak dapat dihapus karena masih memiliki relasi transaksi."); if(n==0)throw new DaoJdbcException("Data kendaraan tidak ditemukan."); }
    private void isi(PreparedStatement ps,Kendaraan k)throws SQLException{ps.setString(1,k.platNomor());ps.setString(2,k.merek());ps.setString(3,k.tipe());ps.setBigDecimal(4,java.math.BigDecimal.valueOf(k.tarifPerHari()));ps.setString(5,k.status());}
    private int update(String sql,Binder b,String pesan){try(Connection c=Database.getConnection();PreparedStatement ps=c.prepareStatement(sql)){b.bind(ps);return ps.executeUpdate();}catch(SQLIntegrityConstraintViolationException e){throw new DaoJdbcException(pesan+" Periksa plat nomor dan relasi transaksi.",e);}catch(SQLException e){throw gagal(pesan,e);}}
    private DaoJdbcException gagal(String pesan,SQLException e){return new DaoJdbcException(pesan+" Detail: "+e.getMessage(),e);}
    @FunctionalInterface private interface Binder{void bind(PreparedStatement ps)throws SQLException;}
}
