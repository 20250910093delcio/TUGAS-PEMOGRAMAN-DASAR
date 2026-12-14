import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TugasNilai {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("NIM \t\t\t: ");
        String nim = br.readLine();
        System.out.print("NAMA MATA KULIAH \t: ");
        String matkul = br.readLine();
        System.out.print("NILAI UTS \t\t: ");
        double uts = Double.parseDouble(br.readLine());
        System.out.print("NILAI UAS \t\t: ");
        double uas = Double.parseDouble(br.readLine());

        NilaiMahasiswa mhs = new NilaiMahasiswa(nim, matkul, uts, uas);

        mhs.tampilData();
    }
}