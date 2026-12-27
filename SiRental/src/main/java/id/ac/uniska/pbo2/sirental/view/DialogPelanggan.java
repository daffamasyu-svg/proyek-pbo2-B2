package id.ac.uniska.pbo2.sirental.view;

import id.ac.uniska.pbo2.sirental.model.Pelanggan;
import java.awt.Color;
import java.awt.Window;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/** Dialog tambah/ubah pelanggan. Tampilan dirancang melalui NetBeans GUI Builder. */
public class DialogPelanggan extends javax.swing.JDialog {
    private Pelanggan hasil;

    public DialogPelanggan(Window pemilik, String judul, Pelanggan awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        initComponents();
        ((AbstractDocument) nikField.getDocument()).setDocumentFilter(new DigitLimitFilter(16));

        if (awal != null) {
            nikField.setText(awal.nik());
            nikField.setEditable(false);
            namaField.setText(awal.nama());
            teleponField.setText(awal.nomorTelepon());
            alamatArea.setText(awal.alamat());
        }

        pesanLabel.setForeground(new Color(0xC62828));
        getRootPane().setDefaultButton(simpanButton);
        pack();
        setLocationRelativeTo(pemilik);
    }

    private void batalButtonActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {
        simpan();
    }

    private void simpan() {
        String nik = nikField.getText().trim();
        String nama = namaField.getText().trim();
        String telepon = teleponField.getText().trim();
        String alamat = alamatArea.getText().trim();

        if (!nik.matches("[0-9]{16}")) {
            tandai(nikField, "NIK wajib tepat 16 digit angka.");
            return;
        }
        if (nama.isBlank() || nama.length() > 100) {
            tandai(namaField, "Nama wajib diisi (maksimal 100 karakter).");
            return;
        }
        if (!telepon.matches("[0-9+][0-9 -]{7,14}")) {
            tandai(teleponField, "Format nomor telepon tidak valid (maksimal 15 karakter).");
            return;
        }
        if (alamat.isBlank() || alamat.length() > 255) {
            pesanLabel.setText("Alamat wajib diisi (maksimal 255 karakter).");
            alamatArea.requestFocusInWindow();
            return;
        }

        hasil = new Pelanggan(nik, nama, telepon, alamat);
        dispose();
    }

    private void tandai(JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    public Pelanggan tampilkan() {
        setVisible(true);
        return hasil;
    }

    private static final class DigitLimitFilter extends DocumentFilter {
        private final int batas;
        DigitLimitFilter(int batas) { this.batas = batas; }

        @Override
        public void insertString(FilterBypass fb, int offset, String text, AttributeSet attr)
                throws BadLocationException {
            if (text != null && text.matches("[0-9]*")
                    && fb.getDocument().getLength() + text.length() <= batas) {
                super.insertString(fb, offset, text, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {
            String nilai = text == null ? "" : text;
            if (nilai.matches("[0-9]*")
                    && fb.getDocument().getLength() - length + nilai.length() <= batas) {
                super.replace(fb, offset, length, nilai, attrs);
            }
        }
    }

    @SuppressWarnings("unchecked")
    //GEN-BEGIN:initComponents
    private void initComponents() {
        formPanel = new javax.swing.JPanel();
        labelPanel = new javax.swing.JPanel();
        nikLabel = new javax.swing.JLabel("NIK (16 digit)");
        namaLabel = new javax.swing.JLabel("Nama");
        teleponLabel = new javax.swing.JLabel("Nomor telepon");
        alamatLabel = new javax.swing.JLabel("Alamat");
        isianPanel = new javax.swing.JPanel();
        nikField = new javax.swing.JTextField(22);
        namaField = new javax.swing.JTextField(22);
        teleponField = new javax.swing.JTextField(22);
        alamatArea = new javax.swing.JTextArea(3, 22);
        alamatScroll = new javax.swing.JScrollPane(alamatArea);
        bawahPanel = new javax.swing.JPanel();
        pesanLabel = new javax.swing.JLabel(" ");
        tombolPanel = new javax.swing.JPanel();
        batalButton = new javax.swing.JButton("Batal");
        simpanButton = new javax.swing.JButton("Simpan");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new java.awt.BorderLayout(0, 10));
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 14, 8, 14));
        formPanel.setLayout(new java.awt.BorderLayout(12, 0));
        labelPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 10));
        nikLabel.setLabelFor(nikField);
        namaLabel.setLabelFor(namaField);
        teleponLabel.setLabelFor(teleponField);
        alamatLabel.setLabelFor(alamatArea);
        labelPanel.add(nikLabel);
        labelPanel.add(namaLabel);
        labelPanel.add(teleponLabel);
        labelPanel.add(alamatLabel);
        isianPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 10));
        alamatArea.setLineWrap(true);
        alamatArea.setWrapStyleWord(true);
        isianPanel.add(nikField);
        isianPanel.add(namaField);
        isianPanel.add(teleponField);
        isianPanel.add(alamatScroll);
        formPanel.add(labelPanel, java.awt.BorderLayout.WEST);
        formPanel.add(isianPanel, java.awt.BorderLayout.CENTER);
        getContentPane().add(formPanel, java.awt.BorderLayout.CENTER);
        bawahPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 14, 12, 14));
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));
        bawahPanel.add(pesanLabel, java.awt.BorderLayout.NORTH);
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        batalButton.addActionListener(this::batalButtonActionPerformed);
        simpanButton.addActionListener(this::simpanButtonActionPerformed);
        tombolPanel.add(batalButton);
        tombolPanel.add(simpanButton);
        bawahPanel.add(tombolPanel, java.awt.BorderLayout.CENTER);
        getContentPane().add(bawahPanel, java.awt.BorderLayout.SOUTH);
    }
    //GEN-END:initComponents

    //GEN-BEGIN:variables
    private javax.swing.JPanel formPanel, labelPanel, isianPanel, bawahPanel, tombolPanel;
    private javax.swing.JLabel nikLabel, namaLabel, teleponLabel, alamatLabel, pesanLabel;
    private javax.swing.JTextField nikField, namaField, teleponField;
    private javax.swing.JTextArea alamatArea;
    private javax.swing.JScrollPane alamatScroll;
    private javax.swing.JButton batalButton, simpanButton;
    //GEN-END:variables
}
