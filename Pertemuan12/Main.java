package QuizDua;

import java.util.Scanner;
import java.util.InputMismatchException;;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean berhasil = false;

        while(berhasil) {
            try {
                System.out.println("Program Parkir");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3.Bus");

                System.out.print("Pilih jenis kendaran: ");
                int pilihan = input.nextInt();

                Kendaraan kendaraan;

                if(pilihan == 1) {
                    kendaraan = new Motor();
                } else if (pilihan == 2) {
                    kendaraan = new Mobil();
                } else if (pilihan == 3) {
                    kendaraan = new Bus();
                } else {
                    throw new IllegalArgumentException(" Pilihan kendaraan tidak tersedia")
            }

            System.out.print("Masukkan lama parkir: ");
            int jam = input.nextInt();

            if (jam <= 0) {
                throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
            }

            int total = kendaraan.hitungBiaya(jam);

            System.out.println("Struk Parkir");
            System.out.println("Jenis kendaraan: " + kendaraan.JenisKendaraan);
            System.out.println("Tarif per jam: Rp " + kendaraan.tarif);
            System.out.println("Lama parkir: " + jam + "jam");
            System.out.println("Total biaya: Rp" + total);

            berhasil = true;

        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Proses parkir selesai");
        }
    }
}
