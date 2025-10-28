package Tugas4;

import java.util.Scanner;

public class Bangun {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        final double PHI = 3.14;
        double hasil = 0;

        System.out.println("=== MENU LUAS BANGUN DATAR ===");
        System.out.println("1. Persegi");
        System.out.println("2. Segitiga");
        System.out.println("3. Lingkaran");
        System.out.println("4. Trapesium");
        System.out.println("5. Layang-layang");
        System.out.print("Pilih (1-5): ");
        int pilih = in.nextInt();

        switch (pilih) {
            case 1: // Persegi
                System.out.print("Masukkan sisi: ");
                double s = in.nextDouble();
                hasil = s * s;
                break;

            case 2: // Segitiga
                System.out.print("Masukkan alas: ");
                double a = in.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = in.nextDouble();
                hasil = 0.5 * a * t;
                break;

            case 3: // Lingkaran
                System.out.print("Masukkan jari-jari: ");
                double r = in.nextDouble();
                hasil = PHI * r * r;
                break;

            case 4: // Trapesium
                System.out.print("Masukkan sisi atas: ");
                double atas = in.nextDouble();
                System.out.print("Masukkan sisi bawah: ");
                double bawah = in.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double tinggi = in.nextDouble();
                hasil = 0.5 * (atas + bawah) * tinggi;
                break;

            case 5: // Layang-layang
                System.out.print("Masukkan diagonal 1: ");
                double d1 = in.nextDouble();
                System.out.print("Masukkan diagonal 2: ");
                double d2 = in.nextDouble();
                hasil = 0.5 * d1 * d2;
                break;

            default:
                System.out.println("Menu tidak tersedia");
                System.exit(0);
        }

        System.out.println("Luas = " + hasil);
        in.close();
    }
}
