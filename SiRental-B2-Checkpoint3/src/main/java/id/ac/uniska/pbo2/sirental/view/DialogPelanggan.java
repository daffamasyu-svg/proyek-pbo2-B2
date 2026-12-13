package id.ac.uniska.pbo2.sirental.view;
import id.ac.uniska.pbo2.sirental.model.Pelanggan;
import java.awt.*;import javax.swing.*;
/** Form dialog pelanggan; validasi format dasar dilakukan sebelum data dikirim ke controller. */
public class DialogPelanggan extends JDialog {
 private final JTextField nik=new JTextField(20),nama=new JTextField(20),telepon=new JTextField(20); private final JTextArea alamat=new JTextArea(3,20); private Pelanggan hasil;
 public DialogPelanggan(Window owner,String title,Pelanggan awal){super(owner,title,ModalityType.APPLICATION_MODAL); JPanel form=new JPanel(new GridLayout(0,2,8,8));form.setBorder(BorderFactory.createEmptyBorder(12,12,8,12));
  form.add(new JLabel("NIK (16 digit)"));form.add(nik);form.add(new JLabel("Nama"));form.add(nama);form.add(new JLabel("Nomor telepon"));form.add(telepon);form.add(new JLabel("Alamat"));form.add(new JScrollPane(alamat));
  if(awal!=null){nik.setText(awal.nik());nik.setEditable(false);nama.setText(awal.nama());telepon.setText(awal.nomorTelepon());alamat.setText(awal.alamat());}
  JLabel pesan=new JLabel(" ");pesan.setForeground(new Color(200,35,35));JButton batal=new JButton("Batal"),simpan=new JButton("Simpan");JPanel bawah=new JPanel(new BorderLayout());bawah.setBorder(BorderFactory.createEmptyBorder(0,12,12,12));JPanel tombol=new JPanel(new FlowLayout(FlowLayout.RIGHT));tombol.add(batal);tombol.add(simpan);bawah.add(pesan,BorderLayout.NORTH);bawah.add(tombol,BorderLayout.SOUTH);
  add(form,BorderLayout.CENTER);add(bawah,BorderLayout.SOUTH);batal.addActionListener(e->dispose());simpan.addActionListener(e->{String n=nik.getText().trim(),nm=nama.getText().trim(),t=telepon.getText().trim(),a=alamat.getText().trim();if(!n.matches("[0-9]{16}")){pesan.setText("NIK harus tepat 16 digit angka.");return;}if(nm.isBlank()||nm.length()>100){pesan.setText("Nama wajib diisi (maks. 100 karakter).");return;}if(!t.matches("[0-9+][0-9 -]{7,14}")){pesan.setText("Format nomor telepon tidak valid.");return;}if(a.isBlank()||a.length()>255){pesan.setText("Alamat wajib diisi (maks. 255 karakter).");return;}hasil=new Pelanggan(n,nm,t,a);dispose();});pack();setResizable(false);setLocationRelativeTo(owner);
 }
 public Pelanggan tampilkan(){setVisible(true);return hasil;}
}
