import java.util.Scanner;

public class TUGAS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double tugas, uts, uas, nilaiAkhir;
        String mutu;

        System.out.print("Masukkan NILAI TUGAS : ");
        tugas = Double.parseDouble(input.nextLine());
        System.out.print("Masukkan NILAI UTS : ");
        uts = Double.parseDouble(input.nextLine());
        System.out.print("Masukkan NILAI UAS : ");
        uas = Double.parseDouble(input.nextLine());

        nilaiAkhir = (tugas + uts + uas) / 3;

        if (nilaiAkhir >= 91) mutu = "A";
        else if (nilaiAkhir >= 71) mutu = "B";
        else if (nilaiAkhir >= 51) mutu = "C";
        else mutu = "D";

        System.out.println("Nilai Akhir : " + nilaiAkhir);
        System.out.println("Mutu : " + mutu);
    }
}