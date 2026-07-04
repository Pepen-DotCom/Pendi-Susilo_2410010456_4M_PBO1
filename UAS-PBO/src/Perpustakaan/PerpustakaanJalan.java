package Perpustakaan;

import java.util.Scanner;

public class PerpustakaanJalan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BukuPinjam[] daftarBuku = new BukuPinjam[1];

        for (int i = 0; i < daftarBuku.length; i++) {
            try {
                System.out.print("Judul Buku ke-" + (i + 1) + ": ");
                String judul = scanner.nextLine();

                System.out.print("Jumlah Halaman: ");
                int halaman = Integer.parseInt(scanner.nextLine());

                System.out.print("Genre (F/N): ");
                char genre = scanner.nextLine().toUpperCase().charAt(0);

                System.out.print("Hari Telat: ");
                int telat = Integer.parseInt(scanner.nextLine());

                daftarBuku[i] = new BukuPinjam(judul, halaman, genre, telat);

            } catch (Exception e) {
                System.out.println("Input salah, coba lagi.");
                i--;
            }
        }

        System.out.println("\n=== Data Buku ===");
        for (BukuPinjam buku : daftarBuku) {
            System.out.println("\n" + buku.displayInfo("Perpustakaan Kampus"));
        }

        scanner.close();
    }
}
