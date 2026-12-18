public class OverloadMK {
    public static void main(String[] args) {
        MataKuliah mk1 = new MataKuliah("Pemrograman Dasar");
        System.out.println("pada konstruktor 1 : ");
        mk1.cetak();
        System.out.println("--------------------");
        MataKuliah mk2 = new MataKuliah("Pemrograman 2", 80);
        System.out.println("pada konstruktor 2 : ");
        mk2.cetak();
        System.out.println("--------------------");
        MataKuliah mk3 = new MataKuliah("Pemrograman 3", 90, 80);
        System.out.println("pada konstruktor 3 : ");
        mk3.cetak();
    }
}