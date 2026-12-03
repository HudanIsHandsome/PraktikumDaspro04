//P ; 4
//B = 20 +(P mod 60) ; 24
 // B ; 24
 // B+15 ; 39 
 // B−8 ; 18
 // B+30 ; 54
 // B−20 ; 4
 // B+5 ; 29
package JOBSHEET12;

import java.util.Scanner;
import java.util.Arrays;

public class SearchNilaiParameter04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         System.out.print("Masukkan banyaknya nilai yang akan diinput: ");
        int jumlah = sc.nextInt();
        int[] nilai = new int[jumlah];

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();
        }

        System.out.print("Masukkan nilai yang ingin dicari: ");
        int key = sc.nextInt();

        boolean ditemukan = false;
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ketemu, merupakan nilai mahasiswa ke-" + (i + 1) + " (indeks ke-" + i + ")");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Nilai yang dicari (" + key + ") tidak ditemukan di dalam daftar nilai mahasiswa.");
        }
    }
}