package JOBSHEET13;

import java.util.Scanner;

public class TugasMandiri04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 10 responden (baris) dan 6 pertanyaan (kolom)
        int[][] survei = new int[10][6];
        double totalKeseluruhan = 0;

        // a. Menyimpan hasil survei & b. Menampilkan rata-rata setiap responden
        System.out.println("=== INPUT DATA SURVEI KEPUASAN PELANGGAN ===");
        for (int i = 0; i < survei.length; i++) {
            System.out.println("\nResponden ke-" + (i + 1) + ":");
            double totalPerResponden = 0;

            for (int j = 0; j < survei[i].length; j++) {
                System.out.print("  Pertanyaan " + (j + 1) + " (nilai 1-5): ");
                survei[i][j] = sc.nextInt();

                // Validasi  jika input di luar 1-5
                while (survei[i][j] < 1 || survei[i][j] > 5) {
                    System.out.print("  Input tidak valid! Masukkan nilai 1-5: ");
                    survei[i][j] = sc.nextInt();
                }

                totalPerResponden += survei[i][j];
                totalKeseluruhan += survei[i][j];
            }

            double rataResponden = totalPerResponden / survei[i].length;
            System.out.printf("-> Rata-rata Responden ke-%d: %.2f\n", (i + 1), rataResponden);
        }

        // c. Menampilkan nilai rata-rata untuk setiap pertanyaan
        System.out.println("\n============================================");
        System.out.println("RATA-RATA NILAI PER PERTANYAAN");
        System.out.println("============================================");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPerPertanyaan = 0;

            for (int i = 0; i < survei.length; i++) {
                totalPerPertanyaan += survei[i][j];
            }

            double rataPertanyaan = totalPerPertanyaan / survei.length;
            System.out.printf("Pertanyaan ke-%d : %.2f\n", (j + 1), rataPertanyaan);
        }

        // d. Menampilkan nilai rata-rata secara keseluruhan
        System.out.println("============================================");
        int totalElemen = survei.length * survei[0].length; // 10 * 6 = 60 data
        double rataKeseluruhan = totalKeseluruhan / totalElemen;
        System.out.printf("RATA-RATA KESELURUHAN : %.2f\n", rataKeseluruhan);
        System.out.println("============================================");
      }
    }