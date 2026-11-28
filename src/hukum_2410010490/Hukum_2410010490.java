
package hukum_2410010490;
    import crud.logicCrud;

public class Hukum_2410010490 {

    public static void main(String[] args) {
        new logicCrud().simpankitab("UUD45", "UUD 1945");
        new logicCrud().simpanisi_kitab("BAB7_45", "BAB VII DEWAN PERWAKILAN RAKYAT", "Berisikan Pasal tentang DPR", "UUD45");        
        new logicCrud().simpanisi_bab(22, "Pasal 22", "(1) Dalam hal ihwal kegentingan yang memaksa, Presiden berhak menetapkan peraturan pemerintah pengganti undang-undang.\n" +
        "(2) Peraturan pemerintah itu harus mendapat persetujuan Dewan Perwakilan Rakyat dalam persidangan yang berikut.\n" +
        "(3) Jika tidak mendapat persetujuan, maka peraturan pemerintah itu harus dicabut", "BAB7_45");
        new logicCrud().simpankamus(1, "Advokat", "Orang yang berprofesi memberi jasa hukum di dalam maupun di luar pengadilan.");
    }
    
}
