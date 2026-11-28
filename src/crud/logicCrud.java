
package crud;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class logicCrud {  
    private Connection koneksi;
    private String user = "root";
    private String pass = "";
    private String Urldb = "jdbc:mysql://localhost/hukum_2410010490";
    
    //===================== koneksi ke sql =========================
    public logicCrud (){
        try {
           Driver driverku = new com.mysql.jdbc.Driver();
           DriverManager.registerDriver(driverku);
           this.koneksi = DriverManager.getConnection(Urldb,user,pass);
           System.out.println("Berhasil Di Koneksikan...");
        } catch (Exception e) {
           JOptionPane.showMessageDialog(null, e.getMessage());          
        }
    }
    
    // ========================================== CRUD ===============================================================
    // ============== Fitur Simpan ===============================
    public void simpanisi_bab (int id, String ps, String ips, String bid){
        try {
            String sqlsimpan = "Insert into isi_bab (id, pasal, isi_pasal, bab_id)" + 
                    "value(?, ?, ?, ?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id);
            simpan.setString(2, ps);
            simpan.setString(3, ips);
            simpan.setString(4, bid);
            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanisi_kitab (String bid, String nb, String kp, String kid){
        try {
            String sqlsimpan = "Insert into isi_kitab (bab_id, nama_bab, ket_pasal, kitab_id)" + 
                    "value(?, ?, ?, ?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, bid);
            simpan.setString(2, nb);
            simpan.setString(3, kp);
            simpan.setString(4, kid);
            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpankamus (int id, String kt, String def){
        try {
            String sqlsimpan = "Insert into kamus (id, kata, definisi)" + 
                    "value(?, ?, ?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id);
            simpan.setString(2, kt);
            simpan.setString(3, def);
            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }  
    
    public void simpankitab (String kid, String nk){
        try {
            String sqlsimpan = "Insert into kitab (kitab_id, nama_kitab)" + 
                    "value(?, ?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, kid);
            simpan.setString(2, nk);
            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    //========================= Fitur Read =============================
    public void tampilisi_bab(DefaultTableModel model) {
        try {
            String sqlread = "SELECT * FROM isi_bab";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqlread);
            ResultSet hasil = tampil.executeQuery();
            model.setRowCount(0);
            while (hasil.next()) {
                Object[] data = {
                    hasil.getInt("id"),
                    hasil.getString("pasal"),
                    hasil.getString("isi_pasal"),
                    hasil.getString("bab_id")
                };
                model.addRow(data);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void tampilisi_kitab(DefaultTableModel model) {
        try {
            String sqlread = "SELECT * FROM isi_kitab";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqlread);
            ResultSet hasil = tampil.executeQuery();
            model.setRowCount(0);
            while (hasil.next()) {
                Object[] data = {
                    hasil.getString("bab_id"),
                    hasil.getString("nama_bab"),
                    hasil.getString("ket_pasal"),
                    hasil.getString("kitab_id")
                };
                model.addRow(data);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void tampilkamus(DefaultTableModel model) {
        try {
            String sqlread = "SELECT * FROM kamus";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqlread);
            ResultSet hasil = tampil.executeQuery();
            model.setRowCount(0);
            while (hasil.next()) {
                Object[] data = {
                    hasil.getInt("id"),
                    hasil.getString("kata"),
                    hasil.getString("definisi"),
                };
                model.addRow(data);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void tampilkitab(DefaultTableModel model) {
        try {
            String sqlread = "SELECT * FROM kitab";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqlread);
            ResultSet hasil = tampil.executeQuery();
            model.setRowCount(0);
            while (hasil.next()) {
                Object[] data = {
                    hasil.getString("kitab_id"),
                    hasil.getString("nama_kitab"),
                };
                model.addRow(data);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // ======================== Fitur Edit =============================
    public void editisi_bab(int id, String ps, String ips, String bid){
        try {
            String sqlupdate = "UPDATE isi_bab SET pasal = ?, isi_pasal = ?, bab_id = ? WHERE id = ?";
            PreparedStatement edit = this.koneksi.prepareStatement(sqlupdate);
            edit.setString(1, ps);
            edit.setString(2, ips);
            edit.setString(3, bid);
            edit.setInt(4, id);
            edit.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diedit");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void editisi_kitab (String bid, String nb, String kp, String kid){
        try {
            String sqlupdate = "UPDATE isi_kitab SET nama_bab = ?, ket_pasal = ?, kitab_id = ? WHERE bab_id = ?";
            PreparedStatement edit = this.koneksi.prepareStatement(sqlupdate);
            edit.setString(1, nb);
            edit.setString(2, kp);
            edit.setString(3, kid);
            edit.setString(4, bid);
            edit.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diedit");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    
    
    public void editkamus (int id, String kt, String def){
        try {
            String sqlupdate = "UPDATE kamus SET kata = ?, definisi = ? WHERE id = ?";
            PreparedStatement edit = this.koneksi.prepareStatement(sqlupdate);
            edit.setString(1, kt);
            edit.setString(2, def);
            edit.setInt(3, id);
            edit.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diedit");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    } 
    
    public void editkitab (String kid, String nk){
        try {
            String sqlupdate = "UPDATE kitab SET nama_kitab = ? WHERE kitab_id = ?";
            PreparedStatement edit = this.koneksi.prepareStatement(sqlupdate);
            edit.setString(1, nk);
            edit.setString(2, kid);
            edit.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diedit");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    //=================== Fitur Delete ======================================
    public void hapusisi_bab(int id){
        try {
            String sqlhapus = "DELETE FROM isi_bab WHERE id = ?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusisi_kitab(String bid){
        try {
            String sqlhapus = "DELETE FROM isi_kitab WHERE bid = ?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setString(1, bid);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapuskamus(int id){
        try {
            String sqlhapus = "DELETE FROM kamus WHERE id = ?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapuskitab(String kid){
        try {
            String sqlhapus = "DELETE FROM kitab WHERE kid = ?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setString(1, kid);
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}

