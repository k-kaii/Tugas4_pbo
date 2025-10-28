package Tugas4;

import java.util.Scanner;

public class Gaji {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data
        System.out.print("Masukkan NIK: ");
        String nik = input.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Golongan (1-4): ");
        int gol = input.nextInt();

        // Tentukan gaji pokok
        double gajiPokok = 0;
        switch (gol) {
            case 1: gajiPokok = 1200000; break;
            case 2: gajiPokok = 1500000; break;
            case 3: gajiPokok = 1750000; break;
            case 4: gajiPokok = 2000000; break;
            default:
                System.out.println("Golongan tidak valid.");
                return;
        }

        System.out.println("Pilih Status Pernikahan:");
        System.out.println("1. Menikah");
        System.out.println("2. Belum menikah");
        System.out.println("3. Cerai");
        System.out.println("4. Menikah dan punya anak");
        System.out.print("Masukkan pilihan (1-4): ");
        int status = input.nextInt();

        double tunjanganMenikah = 0;
        double tunjanganAnak = 0;
        int jumlahAnak = 0;

        if (status == 1) {
            tunjanganMenikah = 0.10 * gajiPokok;
        } else if (status == 4) {
            tunjanganMenikah = 0.10 * gajiPokok;
            System.out.print("Masukkan jumlah anak: ");
            jumlahAnak = input.nextInt();
            if (jumlahAnak > 3) jumlahAnak = 3; // maksimal 3 anak
            tunjanganAnak = jumlahAnak * (0.05 * gajiPokok);
        }

        // Potongan 2%
        double potongan = 0.02 * gajiPokok;

        // Hitung gaji bersih
        double gajiBersih = gajiPokok + tunjanganMenikah + tunjanganAnak - potongan;

        // Output detail
        System.out.println("\n===== HASIL PERHITUNGAN GAJI =====");
        System.out.println("NIK              : " + nik);
        System.out.println("Nama             : " + nama);
        System.out.println("Golongan         : " + gol);
        System.out.println("Status           : " + getStatusText(status));
        if (status == 4) {
            System.out.println("Jumlah Anak      : " + jumlahAnak);
        }
        System.out.println("Gaji Pokok       : " + (int)gajiPokok);
        System.out.println("Tunjangan Menikah: " + (int)tunjanganMenikah);
        System.out.println("Tunjangan Anak   : " + (int)tunjanganAnak);
        System.out.println("Potongan         : " + (int)potongan);
        System.out.println("Gaji Bersih      : " + (int)gajiBersih);
    }

    private static String getStatusText(int s) {
        switch (s) {
            case 1: return "Menikah";
            case 2: return "Belum menikah";
            case 3: return "Cerai";
            case 4: return "Menikah dan punya anak";
            default: return "Tidak diketahui";
        }
    }
}

