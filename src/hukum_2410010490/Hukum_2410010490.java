package hukum_2410010490;

import crud.logicCrud;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Kelas ini untuk uji coba koneksi dan CRUD lewat konsol.
// Untuk menjalankan aplikasi dengan tampilan, jalankan frame.Dashboard.
public class Hukum_2410010490 {

    public static void main(String[] args) throws SQLException {
        logicCrud crud = new logicCrud();

        // Data contoh. Dicek dulu dengan duplicateKey supaya
        // program boleh dijalankan berulang kali tanpa data ganda.
        if (!crud.duplicateKey("kitab", "kitab_id", "UUD45")) {
            crud.simpanKitab("UUD45", "UUD 1945");
        }
        if (!crud.duplicateKey("isi_kitab", "bab_id", "BAB7_45")) {
            crud.simpanIsiKitab("BAB7_45", "BAB VII DEWAN PERWAKILAN RAKYAT",
                    "Berisikan Pasal tentang DPR", "UUD45");
        }
        if (!crud.duplicateKey("isi_bab", "id", "1")) {
            crud.simpanIsiBab(1, "Pasal 22",
                    "(1) Dalam hal ihwal kegentingan yang memaksa, Presiden berhak menetapkan peraturan pemerintah pengganti undang-undang.\n"
                    + "(2) Peraturan pemerintah itu harus mendapat persetujuan Dewan Perwakilan Rakyat dalam persidangan yang berikut.\n"
                    + "(3) Jika tidak mendapat persetujuan, maka peraturan pemerintah itu harus dicabut",
                    "BAB7_45");
        }
        if (!crud.duplicateKey("kamus", "kata", "Advokat")) {
            crud.simpanKamus("Advokat",
                    "Orang yang berprofesi memberi jasa hukum di dalam maupun di luar pengadilan.");
        }

        System.out.println(crud.duplicateKey("kitab", "kitab_id", "UUD45"));
        System.out.println(crud.duplicateKey("kitab", "kitab_id", "ngasal"));

        Statement stmt = crud.getKoneksi().createStatement();
        ResultSet hasil = stmt.executeQuery("select * from kitab");
        while (hasil.next()) {
            System.out.println(hasil.getString("kitab_id") + "  "
                    + hasil.getString("nama_kitab"));
        }
        hasil.close();
        stmt.close();

        crud.tutupKoneksi();
    }

}
