package Tugas4;

import java.util.Scanner;

public class Kabisat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan tahun: ");
        int tahun = input.nextInt();

        boolean kabisat;

        if ((tahun % 400 == 0) || (tahun % 4 == 0 && tahun % 100 != 0)) {
            kabisat = true;
        } else {
            kabisat = false;
        }

        if (kabisat) {
            System.out.println(tahun + " merupakan tahun kabisat.");
        } else {
            System.out.println(tahun + " bukan merupakan tahun kabisat.");
        }
    }
}

