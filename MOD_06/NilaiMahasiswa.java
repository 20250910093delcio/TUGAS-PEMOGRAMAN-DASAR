public class NilaiMahasiswa {
    
    String nim;
    String namaMataKuliah;
    double nilaiUTS;
    double nilaiUAS;

    public NilaiMahasiswa(String nim, String namaMataKuliah, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.namaMataKuliah = namaMataKuliah;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }

   
    public double hitungNilaiAkhir() {
        return (nilaiUTS + nilaiUAS) / 2;
    }

    
    public void tampilData() {
        System.out.println("\n-- DATA NILAI TUGAS MAHASISWA --");
        System.out.println("NIM \t\t: " + nim);
        System.out.println("MATA KULIAH \t: " + namaMataKuliah);
        System.out.println("NILAI UTS \t: " + nilaiUTS);
        System.out.println("NILAI UAS \t: " + nilaiUAS);
        System.out.println("NILAI AKHIR \t: " + hitungNilaiAkhir());
      
    }
}