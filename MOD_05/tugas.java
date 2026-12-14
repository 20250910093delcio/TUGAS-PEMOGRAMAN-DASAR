import java.util.Scanner;

public class tugas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah data mahasiswa : ");
        int jumlah = Integer.parseInt(input.nextLine());

        String[] nim = new String[jumlah];
        String[] nama = new String[jumlah];
        String[] jurusan = new String[jumlah];
        String[] kelas = new String[jumlah];
        String[] mataKuliah = new String[jumlah];
         int[] nilaiAkhir = new int[jumlah];

      
        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData mahasiswa ke-" + (i + 1));
            System.out.print("NIM  : ");
            nim[i] = input.nextLine();
            System.out.print("Nama      : ");
             nama[i] = input.nextLine();
            System.out.print("Jurusan : ");
            jurusan[i] = input.nextLine();
            System.out.print("Kelas  : ");
             kelas[i] = input.nextLine();
            System.out.print("Mata Kuliah : ");
             mataKuliah[i] = input.nextLine();
            System.out.print("Nilai Akhir  : ");
             nilaiAkhir[i] = Integer.parseInt(input.nextLine());
        }

       
        System.out.println("\n== DATA NILAI TUGAS MAHASISWA ==");
        System.out.printf("%-3s %-12s %-15s %-18s %-7s %-15s %-5s%n",
                "No", "NIM", "Nama", "Jurusan", "Kelas", "Mata Kuliah", "Nilai");
        System.out.println("---------------------------------------------------------");
        for (int i = 0; i < jumlah; i++) {
            System.out.printf("%-3d %-12s %-15s %-18s %-7s %-15s %-5d%n",
                    (i + 1), nim[i], nama[i], jurusan[i], kelas[i], mataKuliah[i], nilaiAkhir[i]);
        }
    }
}