//P ; 4  
// (2 + (P mod 4)) ; 2
// (P mod 7) ; 4


package JOBSHEET12;

import java.util.Scanner;

public class KafeKampus04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {
            "Nasi Goreng", "Mie Goreng", "Roti Bakar",
            "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"
        };
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("=== DAFTAR MENU KAFE KAMPUS ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("[Indeks %d] %-16s : Rp%,d%n", i, menu[i], harga[i]);
        }
        System.out.println("===============================");

        // Fitur pencarian menu
        System.out.print("\nIngin mencari menu terlebih dahulu? (y/t): ");
        String cek = input.nextLine();
        while (cek.equalsIgnoreCase("y")) {
            System.out.print("Masukkan nama menu yang dicari: ");
            String keyword = input.nextLine();

            int indeksCari = -1;
            for (int j = 0; j < menu.length; j++) {
                if (menu[j].equalsIgnoreCase(keyword.trim())) {
                    indeksCari = j;
                    break;
                }
            }

            if (indeksCari != -1) {
                System.out.printf("-> Menu \"%s\" tersedia dengan harga Rp%,d%n", menu[indeksCari], harga[indeksCari]);
            } else {
                System.out.println("-> Maaf, menu \"" + keyword + "\" tidak tersedia.");
            }

            System.out.print("Ingin mencari menu lain? (y/t): ");
            cek = input.nextLine();
        }

        // Fitur pemesanan dengan validasi linear search
        System.out.print("\nMasukkan jumlah item yang ingin dipesan: ");
        int jumlahItem = input.nextInt();
        input.nextLine(); // Membersihkan buffer newline

        String[] pesanan = new String[jumlahItem];
        int[] hargaPesanan = new int[jumlahItem];
        int totalBiaya = 0;

        for (int i = 0; i < jumlahItem; i++) {
            boolean valid = false;
            while (!valid) {
                System.out.print("Masukkan nama menu pesanan ke-" + (i + 1) + ": ");
                String namaPesan = input.nextLine();

                // Linear search pada array menu
                int indeksDitemukan = -1;
                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(namaPesan.trim())) {
                        indeksDitemukan = j;
                        break;
                    }
                }

                if (indeksDitemukan != -1) {
                    pesanan[i] = menu[indeksDitemukan];
                    hargaPesanan[i] = harga[indeksDitemukan];
                    totalBiaya += harga[indeksDitemukan];
                    System.out.printf("   [Tersedia] %s - Harga: Rp%,d%n", menu[indeksDitemukan], harga[indeksDitemukan]);
                    valid = true;
                } else {
                    System.out.println("   [Tidak Tersedia] Menu \"" + namaPesan + "\" tidak ada dalam daftar. Silakan coba lagi.");
                }
            }
        }

        // Menampilkan daftar pesanan dan total biaya
        System.out.println("\n==========================================");
        System.out.println("          STRUK PEMESANAN KAFE            ");
        System.out.println("==========================================");
        for (int i = 0; i < pesanan.length; i++) {
            System.out.printf("%d. %-20s : Rp%,10d%n", (i + 1), pesanan[i], hargaPesanan[i]);
        }
        System.out.println("------------------------------------------");
        System.out.printf("TOTAL BIAYA             : Rp%,10d%n", totalBiaya);
        System.out.println("==========================================");
 }
}