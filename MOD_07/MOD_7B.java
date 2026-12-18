public class MOD_7B {
    String nama;
    String jk;
    void setNilai(String nama) {
        this.nama = nama;
    }
    void setNilai(String nama, String jk) {
        this.nama = nama;
        this.jk = jk;
    }
    void cetak() {
        System.out.println(this.nama + ", adalah " + this.jk);
    }
} 
class ShowMahasiswa {
    public static void main(String[] args) {
        MOD_7B m1 = new MOD_7B();
        MOD_7B m2 = new MOD_7B();
        m1.setNilai("VIOREEN");
        m2.setNilai("AQSA", "laki-laki");
        m1.cetak();
        m2.cetak();
    }
} 