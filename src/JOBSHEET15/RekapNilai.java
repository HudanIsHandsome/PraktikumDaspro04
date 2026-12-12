package JOBSHEET15;

import java.util.Locale;
import java.util.Scanner;

public class RekapNilai {
     // Menghitung nilai akhir: NA = 35% kuis + 15% uts + 30% uas + 20% rata-rata tugas
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    // Menentukan status kelulusan berdasarkan nilai akhir
    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // agar angka desimal memakai titik
        Scanner sc = new Scanner(System.in);

        int jmlMahasiswa = 0;
        int jmlLulus = 0;
        int jmlTidakLulus = 0;
        String pilihan;

        do {
            System.out.println("\n=== Data Mahasiswa ke-" + (jmlMahasiswa + 1) + " ===");

            // Input nama
            System.out.print("Nama  : ");
            String nama = sc.nextLine();

            // Input dan validasi nilai kuis (0-100)
            double kuis;
            do {
                System.out.print("Kuis  : ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            // Input dan validasi nilai UTS (0-100)
            double uts;
            do {
                System.out.print("UTS   : ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            // Input dan validasi nilai UAS (0-100)
            double uas;
            do {
                System.out.print("UAS   : ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            // Input dan validasi 5 nilai tugas (0-100)
            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                do {
                    System.out.print("Tugas " + (i + 1) + ": ");
                    tugas[i] = sc.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas = totalTugas + tugas[i];
            }
            sc.nextLine(); // buang sisa enter

            // Hitung rata-rata tugas
            double rataTugas = totalTugas / 5;

            // Panggil kedua function
            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            // Tampilkan hasil mahasiswa
            System.out.printf("Hasil -> Nama: %s | NA: %.2f | Status: %s%n", nama, na, status);

            // Update penghitung
            jmlMahasiswa++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            // Tanya apakah mau tambah mahasiswa
            System.out.print("Tambah mahasiswa? (y/t): ");
            pilihan = sc.nextLine().trim();

        } while (pilihan.equalsIgnoreCase("y"));

        // Rekap akhir
        System.out.println("\n=== Rekap Akhir ===");
        System.out.println("Jumlah mahasiswa : " + jmlMahasiswa);
        System.out.println("Jumlah lulus     : " + jmlLulus);
        System.out.println("Jumlah tidak lulus: " + jmlTidakLulus);

        sc.close();
    }
}
