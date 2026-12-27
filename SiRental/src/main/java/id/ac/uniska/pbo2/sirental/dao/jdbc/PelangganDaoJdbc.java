package id.ac.uniska.pbo2.sirental.dao.jdbc;

import id.ac.uniska.pbo2.sirental.config.Database;
import id.ac.uniska.pbo2.sirental.dao.PelangganDao;
import id.ac.uniska.pbo2.sirental.model.Pelanggan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Implementasi DAO pelanggan menggunakan JDBC dan PreparedStatement. */
public class PelangganDaoJdbc implements PelangganDao {
    private static final String KOLOM="nik, nama, nomor_telepon, alamat";
    private Pelanggan map(ResultSet rs)throws SQLException{return new Pelanggan(rs.getString("nik"),rs.getString("nama"),rs.getString("nomor_telepon"),rs.getString("alamat"));}
    @Override public List<Pelanggan> semua(){return query("SELECT "+KOLOM+" FROM pelanggan ORDER BY nama",null);}
    @Override public List<Pelanggan> cari(String kata){return query("SELECT "+KOLOM+" FROM pelanggan WHERE nik LIKE ? OR nama LIKE ? OR nomor_telepon LIKE ? ORDER BY nama",ps->{String q="%"+(kata==null?"":kata.trim())+"%";ps.setString(1,q);ps.setString(2,q);ps.setString(3,q);});}
    @Override public Pelanggan cariNik(String nik){List<Pelanggan> r=query("SELECT "+KOLOM+" FROM pelanggan WHERE nik=?",ps->ps.setString(1,nik));return r.isEmpty()?null:r.get(0);}
    private List<Pelanggan> query(String sql,Binder b){List<Pelanggan>d=new ArrayList<>();try(Connection c=Database.getConnection();PreparedStatement ps=c.prepareStatement(sql)){if(b!=null)b.bind(ps);try(ResultSet rs=ps.executeQuery()){while(rs.next())d.add(map(rs));}return d;}catch(SQLException e){throw gagal("Gagal membaca data pelanggan",e);}}
    @Override public void tambah(Pelanggan p){JdbcValidasi.pelanggan(p);update("INSERT INTO pelanggan (nik,nama,nomor_telepon,alamat) VALUES (?,?,?,?)",ps->isi(ps,p),"NIK sudah terdaftar atau data pelanggan tidak sesuai.");}
    @Override public void ubah(Pelanggan p){JdbcValidasi.pelanggan(p);int n=update("UPDATE pelanggan SET nama=?, nomor_telepon=?, alamat=? WHERE nik=?",ps->{ps.setString(1,p.nama());ps.setString(2,p.nomorTelepon());ps.setString(3,p.alamat());ps.setString(4,p.nik());},"Gagal mengubah pelanggan.");if(n==0)throw new DaoJdbcException("Data pelanggan tidak ditemukan.");}
    @Override public void hapus(String nik){int n=update("DELETE FROM pelanggan WHERE nik=?",ps->ps.setString(1,nik),"Pelanggan tidak dapat dihapus karena masih memiliki riwayat penyewaan.");if(n==0)throw new DaoJdbcException("Data pelanggan tidak ditemukan.");}
    private void isi(PreparedStatement ps,Pelanggan p)throws SQLException{ps.setString(1,p.nik());ps.setString(2,p.nama());ps.setString(3,p.nomorTelepon());ps.setString(4,p.alamat());}
    private int update(String sql,Binder b,String pesan){try(Connection c=Database.getConnection();PreparedStatement ps=c.prepareStatement(sql)){b.bind(ps);return ps.executeUpdate();}catch(SQLIntegrityConstraintViolationException e){throw new DaoJdbcException(pesan+" Periksa NIK dan relasi transaksi.",e);}catch(SQLException e){throw gagal(pesan,e);}}
    private DaoJdbcException gagal(String pesan,SQLException e){return new DaoJdbcException(pesan+" Detail: "+e.getMessage(),e);}
    @FunctionalInterface private interface Binder{void bind(PreparedStatement ps)throws SQLException;}
}
