package JOBSHEET15;

import java.util.Locale;
import java.util.Scanner;

public class RekapJamKerja {
    // Mencari jam kerja terbanyak dalam sehari untuk satu pegawai
    public static double cariJamTerbanyak(double[] jamPegawai) {
        double maxJam = jamPegawai[0];
        for (int j = 1; j < jamPegawai.length; j++) {
            if (jamPegawai[j] > maxJam) {
                maxJam = jamPegawai[j];
            }
        }
        return maxJam;
    }

    // Menentukan status lembur berdasarkan total jam kerja
    public static String tentukanStatusLembur(double totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // agar angka desimal memakai titik
        Scanner sc = new Scanner(System.in);

        // Input jumlah pegawai
        System.out.print("Jumlah pegawai: ");
        int jmlPegawai = sc.nextInt();
        sc.nextLine(); // buang sisa enter

        // Deklarasi array
        String[] nama = new String[jmlPegawai];
        double[][] jamKerja = new double[jmlPegawai][5];
        double[] totalHari = new double[5];

        // Input nama dan jam kerja tiap pegawai
        for (int i = 0; i < jmlPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                jamKerja[i][j] = sc.nextDouble();

                // Validasi: jam kerja harus 0 sampai 12
                while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextDouble();
                }
            }
            sc.nextLine(); // buang sisa enter sebelum input nama berikutnya
        }

        // Proses tiap pegawai
        System.out.println("\n=== Rekap Per Pegawai ===");
        for (int i = 0; i < jmlPegawai; i++) {
            double totalPegawai = 0;

            for (int j = 0; j < 5; j++) {
                totalPegawai = totalPegawai + jamKerja[i][j];
                totalHari[j] = totalHari[j] + jamKerja[i][j];
            }

            // Panggil kedua function
            double jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalPegawai);

            System.out.println("Nama: " + nama[i]
                    + " | Jam terbanyak: " + jamTerbanyak
                    + " | Total: " + totalPegawai
                    + " | Status: " + statusLembur);
        }

        // Rekap total jam kerja per hari dan cari hari tertinggi
        System.out.println("\n=== Total Jam Kerja Per Hari ===");
        double maxHari = totalHari[0];
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalHari[j] + " jam");
            if (totalHari[j] > maxHari) {
                maxHari = totalHari[j];
                hariTertinggi = j;
            }
        }

        System.out.println("\nHari dengan total tertinggi: hari ke-"
                 + (hariTertinggi + 1) + " (" + maxHari + " jam)");

        sc.close();
    }
}
