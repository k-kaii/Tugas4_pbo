package Tugas4;

import java.util.Scanner;

public class Hari {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int kodeHari;

        // Loop sampai input valid (1-7)
        while (true) {
            System.out.print("Masukkan kode hari (1-7): ");
            kodeHari = input.nextInt();

            if (kodeHari >= 1 && kodeHari <= 7) {
                break; // keluar loop jika valid
            } else {
                System.out.println("Kode hari tidak valid. Silakan masukkan angka antara 1 sampai 7.\n");
            }
        }

        String namaHari = "";
        switch (kodeHari) {
            case 1: namaHari = "Senin"; break;
            case 2: namaHari = "Selasa"; break;
            case 3: namaHari = "Rabu"; break;
            case 4: namaHari = "Kamis"; break;
            case 5: namaHari = "Jumat"; break;
            case 6: namaHari = "Sabtu"; break;
            case 7: namaHari = "Minggu"; break;
        }

        System.out.println("Hari ke-" + kodeHari + " adalah \"" + namaHari + "\".");
    }
}
