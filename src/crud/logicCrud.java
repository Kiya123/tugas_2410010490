package crud;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class logicCrud {

    private Connection koneksi;
    private String user = "root";
    private String pass = "";
    private String Urldb = "jdbc:mysql://localhost/hukum_2410010490";

// =========================== KONEKSI ==============================
// ==================================================================

    public logicCrud() {
        bukaKoneksi();
    }

    public logicCrud(String Urldb, String user, String pass) {
        this.Urldb = Urldb;
        this.user = user;
        this.pass = pass;
        bukaKoneksi();
    }

    private void bukaKoneksi() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksi = DriverManager.getConnection(Urldb, user, pass);
            System.out.println("Berhasil dikoneksikan...");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("gagal dikoneksikan pastikan nama database (hukum_2410010490)");
        }
    }

    public Connection getKoneksi() {
        return this.koneksi;
    }

    public void tutupKoneksi() {
        try {
            if (this.koneksi != null) {
                this.koneksi.close();
                System.out.println("Koneksi ditutup");
            }
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }

// ========================= DUPLICATE KEY ==========================
// ==================================================================
// Mengembalikan true kalau nilai sudah ada di kolom tersebut.
// Dipakai untuk cek kunci ganda (kitab_id, bab_id)
// dan untuk cek kunci induk sebelum menyimpan data anak.

    public boolean duplicateKey(String tabel, String kolom, String nilai) {
        boolean hasil = false;
        try {
            String sqlcek = "select * from " + tabel + " where " + kolom + "=?";
            PreparedStatement cek = this.koneksi.prepareStatement(sqlcek);
            cek.setString(1, nilai);
            ResultSet rs = cek.executeQuery();

            hasil = rs.next();

            rs.close();
            cek.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return hasil;
    }

// ============================ ID OTOMATIS =========================
// ==================================================================
// Hanya tabel kamus yang id-nya dihitung otomatis di sini (id terbesar
// + 1). Tabel isi_bab TIDAK otomatis: id-nya diketik sendiri di form.

    private int idBerikutnya(String tabel) {
        int id = 1;
        try {
            String sqlid = "select coalesce(max(id),0)+1 from " + tabel;
            PreparedStatement cek = this.koneksi.prepareStatement(sqlid);
            ResultSet rs = cek.executeQuery();
            if (rs.next()) {
                id = rs.getInt(1);
            }
            rs.close();
            cek.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return id;
    }

// ============================= CREATE =============================
// ==================================================================

// ------------------------------ KITAB -----------------------------

    public boolean simpanKitab(String kid, String nk) {
        try {
            if (duplicateKey("kitab", "kitab_id", kid)) {
                JOptionPane.showMessageDialog(null, "Kitab ID sudah terdaftar");
                return false;
            }
            String sqlsimpan = "insert into kitab (kitab_id,nama_kitab)" +
                    "value(?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, kid);
            simpan.setString(2, nk);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- ISI KITAB ---------------------------

    public boolean simpanIsiKitab(String bid, String nb, String kp, String kid) {
        try {
            if (duplicateKey("isi_kitab", "bab_id", bid)) {
                JOptionPane.showMessageDialog(null, "Bab ID sudah terdaftar");
                return false;
            }
            if (!duplicateKey("kitab", "kitab_id", kid)) {
                JOptionPane.showMessageDialog(null, "Kitab ID belum ada, simpan dulu di data Kitab");
                return false;
            }
            String sqlsimpan = "insert into isi_kitab (bab_id,nama_bab,ket_pasal,kitab_id)" +
                    "value(?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, bid);
            simpan.setString(2, nb);
            simpan.setString(3, kp);
            simpan.setString(4, kid);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ----------------------------- ISI BAB ----------------------------

    public boolean simpanIsiBab(int id, String ps, String ips, String bid) {
        try {
            if (duplicateKey("isi_bab", "id", String.valueOf(id))) {
                JOptionPane.showMessageDialog(null, "ID sudah terdaftar");
                return false;
            }
            if (!duplicateKey("isi_kitab", "bab_id", bid)) {
                JOptionPane.showMessageDialog(null, "Bab ID belum ada, simpan dulu di data Isi Kitab");
                return false;
            }
            String sqlsimpan = "insert into isi_bab (id,pasal,isi_pasal,bab_id)" +
                    "value(?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id);
            simpan.setString(2, ps);
            simpan.setString(3, ips);
            simpan.setString(4, bid);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ KAMUS -----------------------------

    public boolean simpanKamus(String kt, String def) {
        try {
            String sqlsimpan = "insert into kamus (id,kata,definisi)" +
                    "value(?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, idBerikutnya("kamus"));
            simpan.setString(2, kt);
            simpan.setString(3, def);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ============================== READ ==============================
// ==================================================================
// Setiap method mengembalikan DefaultTableModel yang siap dipasang
// ke JTable:  tabel.setModel(crud.tampilKitab());

// ------------------------------ KITAB -----------------------------

    public DefaultTableModel tampilKitab() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Kitab ID");
        model.addColumn("Nama Kitab");
        try {
            String sqltampil = "select * from kitab";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getString("kitab_id"),
                    hasil.getString("nama_kitab")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ---------------------------- ISI KITAB ---------------------------

    public DefaultTableModel tampilIsiKitab() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Bab ID");
        model.addColumn("Nama Bab");
        model.addColumn("Keterangan Pasal");
        model.addColumn("Kitab ID");
        try {
            String sqltampil = "select * from isi_kitab";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getString("bab_id"),
                    hasil.getString("nama_bab"),
                    hasil.getString("ket_pasal"),
                    hasil.getString("kitab_id")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ----------------------------- ISI BAB ----------------------------

    public DefaultTableModel tampilIsiBab() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Pasal");
        model.addColumn("Isi Pasal");
        model.addColumn("Bab ID");
        try {
            String sqltampil = "select * from isi_bab";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("pasal"),
                    hasil.getString("isi_pasal"),
                    hasil.getString("bab_id")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ KAMUS -----------------------------

    public DefaultTableModel tampilKamus() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Kata");
        model.addColumn("Definisi");
        try {
            String sqltampil = "select * from kamus";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("kata"),
                    hasil.getString("definisi")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ============================= SEARCH =============================
// ==================================================================
// Mencari kata di semua kolom tabel memakai LIKE (dipakai tombol Cari
// di Dashboard). Kalau kata kosong, semua data ikut tampil.
// Hasilnya DefaultTableModel yang sama bentuknya dengan tampilX().

// ------------------------------ KITAB -----------------------------

    public DefaultTableModel cariKitab(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Kitab ID");
        model.addColumn("Nama Kitab");
        try {
            String sqlcari = "select * from kitab where kitab_id like ? or nama_kitab like ?";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 2; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getString("kitab_id"),
                    hasil.getString("nama_kitab")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ---------------------------- ISI KITAB ---------------------------

    public DefaultTableModel cariIsiKitab(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Bab ID");
        model.addColumn("Nama Bab");
        model.addColumn("Keterangan Pasal");
        model.addColumn("Kitab ID");
        try {
            String sqlcari = "select * from isi_kitab where bab_id like ? or nama_bab like ? or ket_pasal like ? or kitab_id like ?";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 4; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getString("bab_id"),
                    hasil.getString("nama_bab"),
                    hasil.getString("ket_pasal"),
                    hasil.getString("kitab_id")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ----------------------------- ISI BAB ----------------------------

    public DefaultTableModel cariIsiBab(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Pasal");
        model.addColumn("Isi Pasal");
        model.addColumn("Bab ID");
        try {
            String sqlcari = "select * from isi_bab where cast(id as char) like ? or pasal like ? or isi_pasal like ? or bab_id like ?";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 4; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("pasal"),
                    hasil.getString("isi_pasal"),
                    hasil.getString("bab_id")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ KAMUS -----------------------------

    public DefaultTableModel cariKamus(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Kata");
        model.addColumn("Definisi");
        try {
            String sqlcari = "select * from kamus where cast(id as char) like ? or kata like ? or definisi like ?";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 3; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("kata"),
                    hasil.getString("definisi")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ============================= UPDATE =============================
// ==================================================================

// ------------------------------ KITAB -----------------------------

    public boolean ubahKitab(String kid, String nk) {
        try {
            String sqlubah = "update kitab set nama_kitab=? where kitab_id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nk);
            ubah.setString(2, kid);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- ISI KITAB ---------------------------

    public boolean ubahIsiKitab(String bid, String nb, String kp, String kid) {
        try {
            if (!duplicateKey("kitab", "kitab_id", kid)) {
                JOptionPane.showMessageDialog(null, "Kitab ID belum ada, simpan dulu di data Kitab");
                return false;
            }
            String sqlubah = "update isi_kitab set nama_bab=?, ket_pasal=?, kitab_id=? where bab_id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nb);
            ubah.setString(2, kp);
            ubah.setString(3, kid);
            ubah.setString(4, bid);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ----------------------------- ISI BAB ----------------------------

    public boolean ubahIsiBab(int id, String ps, String ips, String bid) {
        try {
            if (!duplicateKey("isi_kitab", "bab_id", bid)) {
                JOptionPane.showMessageDialog(null, "Bab ID belum ada, simpan dulu di data Isi Kitab");
                return false;
            }
            String sqlubah = "update isi_bab set pasal=?, isi_pasal=?, bab_id=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, ps);
            ubah.setString(2, ips);
            ubah.setString(3, bid);
            ubah.setInt(4, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ KAMUS -----------------------------

    public boolean ubahKamus(int id, String kt, String def) {
        try {
            String sqlubah = "update kamus set kata=?, definisi=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, kt);
            ubah.setString(2, def);
            ubah.setInt(3, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ============================= DELETE =============================
// ==================================================================
// Hapus data induk selalu menghapus data anaknya dulu:
// kitab -> isi_kitab -> isi_bab

// ------------------------------ KITAB -----------------------------

    public boolean hapusKitab(String kid) {
        try {
            String sqlhapusPasal = "delete from isi_bab where bab_id in "
                    + "(select bab_id from isi_kitab where kitab_id=?)";
            PreparedStatement hapusPasal = this.koneksi.prepareStatement(sqlhapusPasal);
            hapusPasal.setString(1, kid);
            hapusPasal.executeUpdate();
            hapusPasal.close();

            String sqlhapusBab = "delete from isi_kitab where kitab_id=?";
            PreparedStatement hapusBab = this.koneksi.prepareStatement(sqlhapusBab);
            hapusBab.setString(1, kid);
            hapusBab.executeUpdate();
            hapusBab.close();

            String sqlhapus = "delete from kitab where kitab_id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setString(1, kid);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- ISI KITAB ---------------------------

    public boolean hapusIsiKitab(String bid) {
        try {
            String sqlhapusPasal = "delete from isi_bab where bab_id=?";
            PreparedStatement hapusPasal = this.koneksi.prepareStatement(sqlhapusPasal);
            hapusPasal.setString(1, bid);
            hapusPasal.executeUpdate();
            hapusPasal.close();

            String sqlhapus = "delete from isi_kitab where bab_id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setString(1, bid);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ----------------------------- ISI BAB ----------------------------

    public boolean hapusIsiBab(int id) {
        try {
            String sqlhapus = "delete from isi_bab where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ KAMUS -----------------------------

    public boolean hapusKamus(int id) {
        try {
            String sqlhapus = "delete from kamus where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }
}
