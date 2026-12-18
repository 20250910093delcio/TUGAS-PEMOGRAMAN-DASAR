public class Mahasiswa {
     String nama, nim, prodi;

    public Mahasiswa() {
        nama = "Andi";
        nim = "202101001";
        prodi = "Teknik Informatika";
    }
    public Mahasiswa(String nama) {
        this.nama = nama;
        nim = "Belum Diisi";
        prodi = "Belum Diisi";
    }
    public Mahasiswa(String nama, String nim, String prodi) {
        this.nama = nama;
        this.nim = nim;
        this.prodi = prodi;
    }
    void cetak() {
        System.out.println("NAMA : " + nama);
        System.out.println("NIM : " + nim);
        System.out.println("PRODI : " + prodi);
        System.out.println("--------------------");
    }
}
class TampilMahasiswa {
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa();
        Mahasiswa m2 = new Mahasiswa("Andi");
        Mahasiswa m3 = new Mahasiswa("Andi", "202101001", "Teknik Informatika");
        m1.cetak();
        m2.cetak();
        m3.cetak();
    }
}
