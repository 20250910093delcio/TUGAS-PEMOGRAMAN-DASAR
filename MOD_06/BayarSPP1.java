import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BayarSPP1 {
    public static void main(String[] args) throws IOException {
        String nama, nim;
        int sks, biaya;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("NAMA \t: "); nama = br.readLine();
        System.out.print("NIM \t: "); nim = br.readLine();
        System.out.print("JML SKS \t: "); sks = Integer.parseInt(br.readLine());
        System.out.print("BIAYA PER SKS \t: "); biaya = Integer.parseInt(br.readLine());

        SPP bayar = new SPP(nama, nim, sks, biaya);
        System.out.println("\n------------ PROGRAM PERHITUNGAN BIAYA SKS ------------");
        System.out.println("NAMA \t: " + bayar.nama);
        System.out.println("NIM \t: " + bayar.nim);
        System.out.println("SKS \t: " + bayar.sks);
        System.out.println("BIAYA PER SKS \t: " + bayar.biaya_1sks);
        System.out.println("TOTAL BIAYA SKS \t: " + bayar.hitung());
        System.out.println("\n------------ TERIMAKASIH ------------");
    }
}