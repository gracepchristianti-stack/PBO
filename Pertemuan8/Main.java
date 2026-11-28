
package Live_Code;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        TanamanHias hias = null;
        TanamanBuah buah = null;
        TanamanSayur sayur = null;
        Jadwal jadwal = null;

        int jenisTanaman = 0;

        System.out.println("=== MONITORING TANAMAN ===");
        System.out.print("Nama pengguna: ");
        String pengguna = input.nextLine();

        int menu;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Tambah Tanaman");
            System.out.println("2. Lihat Monitoring");
            System.out.println("3. Lihat Jadwal Perawatan");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    System.out.println("\n--- TAMBAH TANAMAN ---");
                    System.out.println("1. Tanaman Hias");
                    System.out.println("2. Tanaman Buah");
                    System.out.println("3. Tanaman Sayur");
                    System.out.print("Pilih tanaman: ");

                    int pilihan = input.nextInt();
                    input.nextLine();

                    if (pilihan < 1 || pilihan > 3) {
                        System.out.println("Pilihan tidak tersedia!");
                    break;
                    }

                    System.out.print("Nama tanaman: ");
                    String nama = input.nextLine();

                    System.out.print("Tinggi tanaman (cm): ");
                    double tinggi = input.nextDouble();

                    System.out.print("Kelembaban (%): ");
                    double kelembaban = input.nextDouble();

                    if (pilihan == 1) {
                        hias = new TanamanHias(nama, tinggi, kelembaban);
                    } else if (pilihan == 2) {
                        buah = new TanamanBuah(nama, tinggi, kelembaban);
                    } else {
                        sayur = new TanamanSayur(nama, tinggi, kelembaban);
                    }

                    jenisTanaman = pilihan;

                    System.out.println("\n--- INPUT JADWAL ---");

                    System.out.print("Siram setiap berapa hari: ");
                    int siram = input.nextInt();

                    System.out.print("Pupuk setiap berapa hari: ");
                    int pupuk = input.nextInt();

                    System.out.print("Pangkas setiap berapa hari: ");
                    int pangkas = input.nextInt();

                    jadwal = new Jadwal(siram, pupuk, pangkas);

                    System.out.println("\nTanaman berhasil ditambahkan!");
                    break;

                case 2:
                    if (jenisTanaman == 0) {
                        System.out.println("Tambahkan tanaman terlebih dahulu!");
                    } else {
                        System.out.println("\n--- HASIL MONITORING ---");

                    if (jenisTanaman == 1) {
                        hias.tampilkanInfo();
                    } else if (jenisTanaman == 2) {
                        buah.tampilkanInfo();
                    } else {
                        sayur.tampilkanInfo();
                }
            }
                    break;

                case 3:
                    if (jadwal == null) {
                        System.out.println("Jadwal belum tersedia!");
                    } else {
                        System.out.println("\n--- JADWAL PERAWATAN ---");
                        jadwal.tampilkanJadwal();
                    }
                    break;

                case 4:
                    System.out.println("\nTerima kasih, " + pengguna + "!");
                    System.out.println("Program monitoring selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (menu != 4);

        input.close();
    }
}