package Tugas4;

import java.util.Scanner;

public class Komisi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan total penjualan hari ini (dalam Rupiah, mis. 2500000): ");
        double penjualan = scanner.nextDouble();

        if (penjualan < 0) {
            System.out.println("Nilai penjualan tidak boleh negatif.");
            return;
        }

        double uangJasa = 0;
        double persenKomisi = 0;

        if (penjualan <= 2000000) {
            uangJasa = 100000;
            persenKomisi = 0.10; // 10%
        } else if (penjualan <= 5000000) { // >2.000.000 dan <=5.000.000
            uangJasa = 200000;
            persenKomisi = 0.15; // 15%
        } else { // >5.000.000
            uangJasa = 300000;
            persenKomisi = 0.20; // 20%
        }

        double komisi = penjualan * persenKomisi;
        double totalPendapatan = uangJasa + komisi;

        // Format angka tanpa desimal dengan pemisah ribuan
        String sPenjualan = String.format("%,.0f", penjualan);
        String sUangJasa = String.format("%,.0f", uangJasa);
        String sKomisi = String.format("%,.0f", komisi);
        String sTotal = String.format("%,.0f", totalPendapatan);
        String sPersen = String.format("%.0f", persenKomisi * 100);

        System.out.println("\n==== HASIL PERHITUNGAN PENDAPATAN SALESMAN ====");
        System.out.println("Total Penjualan      : Rp " + sPenjualan);
        System.out.println("Uang Jasa            : Rp " + sUangJasa);
        System.out.println("Persentase Komisi    : " + sPersen + " %");
        System.out.println("Jumlah Komisi        : Rp " + sKomisi);
        System.out.println("---------------------------------------------");
        System.out.println("Total Pendapatan     : Rp " + sTotal);
    }
}
