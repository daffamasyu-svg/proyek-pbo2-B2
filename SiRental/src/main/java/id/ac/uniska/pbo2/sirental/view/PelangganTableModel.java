package id.ac.uniska.pbo2.sirental.view;
import id.ac.uniska.pbo2.sirental.model.Pelanggan;
import java.util.List;
import javax.swing.table.AbstractTableModel;
public class PelangganTableModel extends AbstractTableModel {
 private final String[] kolom={"NIK","Nama","Nomor Telepon","Alamat"}; private List<Pelanggan> data=List.of();
 public void setData(List<Pelanggan> d){data=List.copyOf(d);fireTableDataChanged();} public Pelanggan get(int r){return data.get(r);}
 public int getRowCount(){return data.size();} public int getColumnCount(){return kolom.length;} public String getColumnName(int c){return kolom[c];}
 public Object getValueAt(int r,int c){Pelanggan x=data.get(r);return switch(c){case 0->x.nik();case 1->x.nama();case 2->x.nomorTelepon();default->x.alamat();};}
}
