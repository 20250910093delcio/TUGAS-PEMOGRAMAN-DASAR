import java.util.Scanner;

public class POST {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double nilaiAkhir;
        String mutu;

        System.out.print("Masukkan NILAI AKHIR : ");
        nilaiAkhir = Double.parseDouble(input.nextLine());

        if (nilaiAkhir >= 91) mutu = "A";
        else if (nilaiAkhir >= 71) mutu = "B";
        else if (nilaiAkhir >= 51) mutu = "C";
        else mutu = "D";

        System.out.println("Nilai Akhir : " + nilaiAkhir);
        System.out.println("Mutu : " + mutu);
    }
}