package Tugas4;

import java.util.Scanner;

public class Kasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();

        System.out.print("Apakah memiliki member? (Y/N): ");
        char member = input.next().toUpperCase().charAt(0);

        System.out.print("Masukkan total belanja: ");
        double totalBelanja = input.nextDouble();

        double potongan = 0;

        if (member == 'Y') {
            if (totalBelanja > 500000) {
                potongan = 50000;
            } else if (totalBelanja > 100000) {
                potongan = 15000;
            }
        } else { // tidak memiliki member
            if (totalBelanja > 100000) {
                potongan = 10000;
            }
        }

        double totalBayar = totalBelanja - potongan;

        System.out.println("\n===== STRUK PEMBAYARAN =====");
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("Member         : " + (member == 'Y' ? "Ya" : "Tidak"));
        System.out.println("Total Belanja  : Rp " + (int)totalBelanja);
        System.out.println("Potongan       : Rp " + (int)potongan);
        System.out.println("Total Bayar    : Rp " + (int)totalBayar);
    }
}
