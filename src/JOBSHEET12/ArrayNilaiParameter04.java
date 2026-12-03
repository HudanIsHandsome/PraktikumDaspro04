//P ; 4
//(60 + (P mod 41)) = 64
package JOBSHEET12;

import java.util.Scanner;
import java.util.Arrays;

public class ArrayNilaiParameter04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       int jmlLulus = 0;
        int jmlTidakLulus = 0;

        int[] nilaiAkhir = new int[10];  
       
        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiAkhir[i] = sc.nextInt();
        }
        for (int i = 0; i < nilaiAkhir.length; i++) {
            String status = (nilaiAkhir[i] > 70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
            if (nilaiAkhir[i] > 70) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

        }
        System.out.println("Jumlah mahasiswa yang lulus: " + jmlLulus);
        System.out.println("Jumlah mahasiswa yang tidak lulus: " + jmlTidakLulus);
    }
}