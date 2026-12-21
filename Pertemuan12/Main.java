package QuizSatu;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
     public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Hewan hewan;

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {
            System.out.print("Masukkan pilihan: ");
            int pilihan = input.nextInt();

            if (pilihan == 1) {
                hewan = new Kucing();
                System.out.println("Hewan yang dipilih: Kucing");
                System.out.print("Suara hewan: ");
                hewan.suara();

            } else if (pilihan == 2) {
                hewan = new Anjing();
                System.out.println("Hewan yang dipilih: Anjing");
                System.out.print("Suara hewan: ");
                hewan.suara();

            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Upss terjadi kesalahan");
            System.out.println("Input harus berupa angka yaa");

        }

        input.close();

    }
}