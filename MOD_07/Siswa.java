
public class Siswa {
    String nama, nim;
    Siswa() {
        this.nama = "AQSA VWP";
        this.nim = "202101001";
    }
    Siswa(String set_nama, String set_nim) {
        this.nama = set_nama;
        this.nim = set_nim;
    }
    void cetakKelayar() {
        if (nama == null && nim == null) {
            return;
        }
        System.out.println("NAMA :" + nama + ",NIM :" + nim);
    }
}
