//P ; 4
//(30 + (P mod 71)) ; 34
package JOBSHEET12;

import java.util.Scanner;

public class ArrayRataNilaiParameter04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

      
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jmlMhs = sc.nextInt();

        int[] nilaiMhs = new int[jmlMhs];
        int total = 0;
        int jmlLulus = 0;
        double rata2;

        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMhs[i] = sc.nextInt();
            total += nilaiMhs[i];

            
            if (nilaiMhs[i] > 70) {
                jmlLulus++;
            }
        }

        rata2 = (double) total / nilaiMhs.length;
        System.out.println("Total nilai: " + total);
        System.out.println("Rata-rata: " + rata2);
        System.out.println("Banyaknya mahasiswa yang lulus: " + jmlLulus);

        int tertinggi = nilaiMhs[0];
        int terendah = nilaiMhs[0];

        for (int i = 1; i < nilaiMhs.length; i++) {
            if (nilaiMhs[i] > tertinggi) tertinggi = nilaiMhs[i];
            if (nilaiMhs[i] < terendah) terendah = nilaiMhs[i];
        }
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);

        String statusPredikat;
        if (rata2 >= 85) {
            statusPredikat = "SANGAT BAIK";
        } else if (rata2 >= 70) {
            statusPredikat = "BAIK";
        } else {
            statusPredikat = "PERLU PENDAMPINGAN";
        }
        System.out.println("Status predikat: " + statusPredikat);
    }
}