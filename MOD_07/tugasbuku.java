public class tugasbuku {
    String judul, pengarang;
    int tahun, harga;
    public tugasbuku() {
        judul = "Pemrograman Java";
        pengarang = "Andi";
        tahun = 2024;
        harga = 0;
    }
    public tugasbuku(String judul) {
        this.judul = judul;
        pengarang = "Tidak Diketahui"; tahun = 0; harga = 0;
    }
    public tugasbuku(String judul, String pengarang) {
        this.judul = judul;
        this.pengarang = pengarang;
        tahun = 0;harga = 0;
    }
    public tugasbuku(String judul, String pengarang, int tahun, int harga) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahun = tahun;
        this.harga = harga;
    }
    void cetak() {
        System.out.println("Judul : " + judul);
        System.out.println("Pengarang : " + pengarang);
        System.out.println("Tahun : " + tahun);
        System.out.println("Harga : " + harga);
        System.out.println("--------------------");
    }
}
class TampilBuku {
    public static void main(String[] args) {
        tugasbuku b1 = new tugasbuku();
        tugasbuku b2 = new tugasbuku("Belajar Java");
        tugasbuku b3 = new tugasbuku("Belajar Java", "Andi");
        tugasbuku b4 = new tugasbuku("Belajar Java", "Andi", 2024, 75000);
        b1.cetak(); b2.cetak(); b3.cetak(); b4.cetak();
    }
}