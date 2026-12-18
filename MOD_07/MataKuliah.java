public class MataKuliah {
    public String nama;
    public int uts = 0, uas = 0;
    public MataKuliah(String set_nama) {
        nama = set_nama;
    }
    public MataKuliah(String set_nama, int set_uts) {
        nama = set_nama;
         uts = set_uts;
    }
    public MataKuliah(String set_nama, int set_uts, int set_uas) {
        nama = set_nama; 
        uts = set_uts; 
        uas = set_uas;
    }
    public void cetak() {
        System.out.println("NAMA : " + nama);
        System.out.println("UTS : " + uts);
        System.out.println("UAS : " + uas);
    }
}