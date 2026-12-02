package frame;

import crud.logicCrud;
import javax.swing.JOptionPane;

/**
 * Form untuk mengelola data (Data Kitab): tambah, ubah, dan hapus.
 * Klik satu baris di tabel, maka semua isiannya muncul di kolom isian
 * di atas sehingga bisa langsung diubah (tombol Ubah) atau dihapus (tombol Hapus).
 * Dipakai sebagai satu tab di TambahData.
 */
public class FormKitab extends javax.swing.JPanel {

    private logicCrud crud;
    private javax.swing.Timer timerStatus;

    // true kalau ada baris tabel yang sedang dipilih (isiannya sedang ditampilkan di form)
    private boolean adaDipilih = false;

    public FormKitab(logicCrud crud) {
        this.crud = crud;
        initComponents();

        // pesan status hilang sendiri setelah 3 detik
        timerStatus = new javax.swing.Timer(3000, e -> lblStatus.setText(""));
        timerStatus.setRepeats(false);
        tampilData();
    }

    // dipanggil TambahData saat tab ini dibuka, supaya tabel selalu terbaru
    public void muatUlang() {
        tampilData();
    }

    private void tampilData() {
        TabelUtil.tampil(tblKitab, crud.tampilKitab(), 1, 3);
    }

    private void bersihForm() {
        txtKitabId.setText("");
        txtNamaKitab.setText("");
        txtKitabId.setEditable(true);
        adaDipilih = false;
        tblKitab.clearSelection();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    // true kalau ada isian wajib yang masih kosong (atau ID bukan angka)
    private boolean isianKosong() {
        if (txtKitabId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kitab ID wajib diisi");
            txtKitabId.requestFocus();
            return true;
        }
        if (txtNamaKitab.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kitab wajib diisi");
            txtNamaKitab.requestFocus();
            return true;
        }
        return false;
    }

    // true kalau belum ada baris yang diklik (dipakai tombol Ubah dan Hapus)
    private boolean belumPilihData() {
        if (!adaDipilih) {
            JOptionPane.showMessageDialog(this, "Klik dulu data di tabel");
            return true;
        }
        return false;
    }

    // isi sel pada baris yang diklik, dicari lewat nama kolomnya
    private String ambil(int baris, String kolom) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblKitab.getModel();
        int k = model.findColumn(kolom);
        if (k == -1) {
            return "";
        }
        Object isi = model.getValueAt(tblKitab.convertRowIndexToModel(baris), k);
        return isi == null ? "" : isi.toString();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        jLabelInfo = new javax.swing.JLabel();
        lblKitabId = new javax.swing.JLabel();
        txtKitabId = new javax.swing.JTextField();
        lblNamaKitab = new javax.swing.JLabel();
        txtNamaKitab = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKitab = new javax.swing.JTable();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelJudul.setText("Data Kitab");

        jLabelInfo.setText("Isi form lalu tekan Simpan untuk data baru. Klik baris tabel untuk mengubah atau menghapus.");

        lblKitabId.setText("Kitab ID");

        lblNamaKitab.setText("Nama Kitab");

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnBersih.setText("Bersih");
        btnBersih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihActionPerformed(evt);
            }
        });

        lblStatus.setForeground(new java.awt.Color(46, 125, 50));

        tblKitab.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKitabMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblKitab);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelJudul)
                    .addComponent(jLabelInfo)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKitabId)
                            .addComponent(lblNamaKitab))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtKitabId, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNamaKitab, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSimpan)
                        .addGap(8, 8, 8)
                        .addComponent(btnUbah)
                        .addGap(8, 8, 8)
                        .addComponent(btnHapus)
                        .addGap(8, 8, 8)
                        .addComponent(btnBersih)
                        .addGap(16, 16, 16)
                        .addComponent(lblStatus))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabelJudul)
                .addGap(4, 4, 4)
                .addComponent(jLabelInfo)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKitabId)
                    .addComponent(txtKitabId))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNamaKitab)
                    .addComponent(txtNamaKitab))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBersih)
                    .addComponent(lblStatus))
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (adaDipilih) {
            JOptionPane.showMessageDialog(this, "Data ini sudah ada di tabel. Tekan Bersih dulu untuk menambah data baru, atau Ubah untuk mengubahnya");
            return;
        }
        if (isianKosong()) {
            return;
        }
        String nama = txtNamaKitab.getText().trim();
        if (crud.simpanKitab(txtKitabId.getText().trim(), txtNamaKitab.getText().trim())) {
            tampilData();
            bersihForm();
            tampilStatus("Data \"" + nama + "\" tersimpan");
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (belumPilihData() || isianKosong()) {
            return;
        }
        String nama = txtNamaKitab.getText().trim();
        if (crud.ubahKitab(txtKitabId.getText().trim(), txtNamaKitab.getText().trim())) {
            tampilData();
            bersihForm();
            tampilStatus("Data \"" + nama + "\" diubah");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (belumPilihData()) {
            return;
        }
        String nama = txtNamaKitab.getText().trim();
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin hapus \"" + nama + "\"?\nBab dan pasal di dalamnya juga ikut terhapus.",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            if (crud.hapusKitab(txtKitabId.getText().trim())) {
                tampilData();
                bersihForm();
                tampilStatus("Data \"" + nama + "\" dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
        txtKitabId.requestFocus();
    }//GEN-LAST:event_btnBersihActionPerformed

    // Klik satu baris tabel: semua isiannya dipindahkan ke kolom isian di atas.
    private void tblKitabMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKitabMouseClicked
        int baris = tblKitab.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtKitabId.setText(ambil(baris, "Kitab ID"));
        txtNamaKitab.setText(ambil(baris, "Nama Kitab"));
        txtKitabId.setEditable(false);
        adaDipilih = true;
    }//GEN-LAST:event_tblKitabMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblKitabId;
    private javax.swing.JLabel lblNamaKitab;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblKitab;
    private javax.swing.JTextField txtKitabId;
    private javax.swing.JTextField txtNamaKitab;
    // End of variables declaration//GEN-END:variables
}
