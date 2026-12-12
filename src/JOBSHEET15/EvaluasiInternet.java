package JOBSHEET15;

import java.util.Locale;
import java.util.Scanner;

public class EvaluasiInternet {
    // Menghitung rata-rata kecepatan dari uji yang berhasil saja (> 0)
    public static double hitungRataRata(double[] kecepatan, int ujiGagal) {
        // Jika semua uji gagal, rata-rata dianggap 0
        if (ujiGagal == 5) {
            return 0;
        }

        double jumlah = 0;
        for (int i = 0; i < kecepatan.length; i++) {
            if (kecepatan[i] > 0) {
                jumlah = jumlah + kecepatan[i];
            }
        }
        int ujiBerhasil = 5 - ujiGagal;
        return jumlah / ujiBerhasil;
    }

    // Menentukan status kelayakan berdasarkan rata-rata
    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // agar angka desimal memakai titik
        Scanner sc = new Scanner(System.in);

        double[] kecepatan = new double[5];
        int ujiGagal = 0;

        // Input 5 hasil uji kecepatan (Mbps), 0 = uji gagal
        for (int i = 0; i < 5; i++) {
            System.out.print("Hasil uji ke-" + (i + 1) + " (Mbps): ");
            kecepatan[i] = sc.nextDouble();

            // Hitung jumlah uji gagal
            if (kecepatan[i] == 0) {
                ujiGagal++;
            }
        }

        // Panggil kedua function
        double rataRata = hitungRataRata(kecepatan, ujiGagal);
        String status = tentukanStatus(rataRata);

        // Tampilkan hasil
        System.out.println();
        System.out.println("Jumlah uji gagal : " + ujiGagal);
        System.out.println("Rata-rata berhasil: " + rataRata + " Mbps");
        System.out.println("Status           : " + status);

        sc.close();
    }
}
