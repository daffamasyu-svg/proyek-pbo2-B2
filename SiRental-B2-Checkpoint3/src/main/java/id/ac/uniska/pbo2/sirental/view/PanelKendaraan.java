package id.ac.uniska.pbo2.sirental.view;

import id.ac.uniska.pbo2.sirental.model.Kendaraan;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

/** JPanel Form untuk menampilkan dan memilih data kendaraan. Tidak mengakses DAO. */
public class PanelKendaraan extends javax.swing.JPanel {
    private final KendaraanTableModel model = new KendaraanTableModel();

    public PanelKendaraan() {
        initComponents();
        cariField.putClientProperty("JTextField.placeholderText", "Plat nomor atau merek");
        kendaraanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        kendaraanTable.getColumnModel().getColumn(0).setPreferredWidth(120);
        kendaraanTable.getColumnModel().getColumn(1).setPreferredWidth(130);
        kendaraanTable.getColumnModel().getColumn(2).setPreferredWidth(130);
        kendaraanTable.getSelectionModel().addListSelectionListener(e -> perbaruiTombol());
        perbaruiTombol();
    }

    private void kendaraanTableMouseClicked(java.awt.event.MouseEvent evt) {
        if (evt.getClickCount() == 2 && kendaraanTable.getSelectedRow() >= 0) {
            ubahButton.doClick();
        }
    }

    public JButton getTambahButton() { return tambahButton; }
    public JButton getUbahButton() { return ubahButton; }
    public JButton getHapusButton() { return hapusButton; }
    public JButton getCariButton() { return cariButton; }
    public JTextField getCariField() { return cariField; }
    public String getKataKunci() { return cariField.getText().trim(); }

    public void tampilkanData(List<Kendaraan> data) {
        model.setData(data);
        statusLabel.setText("Menampilkan " + data.size() + " kendaraan");
        perbaruiTombol();
    }

    public Kendaraan getKendaraanTerpilih() {
        int baris = kendaraanTable.getSelectedRow();
        return baris < 0 ? null : model.get(kendaraanTable.convertRowIndexToModel(baris));
    }

    public Kendaraan tampilkanDialog(String judul, Kendaraan awal) {
        return new DialogKendaraan(SwingUtilities.getWindowAncestor(this), judul, awal).tampilkan();
    }

    public void tampilkanInfo(String pesan) { statusLabel.setText(pesan); }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void perbaruiTombol() {
        boolean adaPilihan = kendaraanTable.getSelectedRow() >= 0;
        ubahButton.setEnabled(adaPilihan);
        hapusButton.setEnabled(adaPilihan);
    }

    @SuppressWarnings("unchecked")
    //GEN-BEGIN:initComponents
    private void initComponents() {
        atasPanel = new javax.swing.JPanel();
        tombolPanel = new javax.swing.JPanel();
        tambahButton = new javax.swing.JButton("Tambah");
        ubahButton = new javax.swing.JButton("Ubah");
        hapusButton = new javax.swing.JButton("Hapus");
        cariPanel = new javax.swing.JPanel();
        cariField = new javax.swing.JTextField(18);
        cariButton = new javax.swing.JButton("Cari");
        tabelScroll = new javax.swing.JScrollPane();
        kendaraanTable = new javax.swing.JTable();
        statusLabel = new javax.swing.JLabel(" ");

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));
        atasPanel.setLayout(new java.awt.BorderLayout());
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));
        tombolPanel.add(tambahButton); tombolPanel.add(ubahButton); tombolPanel.add(hapusButton);
        atasPanel.add(tombolPanel, java.awt.BorderLayout.WEST);
        cariPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        cariPanel.add(cariField); cariPanel.add(cariButton);
        atasPanel.add(cariPanel, java.awt.BorderLayout.EAST);
        add(atasPanel, java.awt.BorderLayout.NORTH);
        kendaraanTable.setModel(model);
        kendaraanTable.setAutoCreateRowSorter(true);
        kendaraanTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent evt) {
                kendaraanTableMouseClicked(evt);
            }
        });
        tabelScroll.setViewportView(kendaraanTable);
        add(tabelScroll, java.awt.BorderLayout.CENTER);
        add(statusLabel, java.awt.BorderLayout.SOUTH);
    }
    //GEN-END:initComponents

    //GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel, tombolPanel, cariPanel;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JTable kendaraanTable;
    private javax.swing.JButton tambahButton, ubahButton, hapusButton, cariButton;
    private javax.swing.JTextField cariField;
    private javax.swing.JLabel statusLabel;
    //GEN-END:variables
}
