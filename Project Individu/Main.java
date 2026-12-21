package Live_Code;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Tanaman tanaman = null; 
        Jadwal jadwal = null;

        System.out.println("=== MONITORING TANAMAN ===");
        System.out.print("Nama pengguna: ");
        String pengguna = input.nextLine();

        try {
            int menu;

            do {
                System.out.println("\n=== MENU UTAMA ===");
                System.out.println("1. Tambah Tanaman");
                System.out.println("2. Lihat Monitoring");
                System.out.println("3. Lihat Jadwal Perawatan");
                System.out.println("4. Keluar");

                menu = bacaInt(input, "Pilih menu: ");

                switch (menu) {
                    case 1:
                        System.out.println("\n--- TAMBAH TANAMAN ---");
                        System.out.println("1. Tanaman Hias");
                        System.out.println("2. Tanaman Buah");
                        System.out.println("3. Tanaman Sayur");
                        int pilihan = bacaInt(input, "Pilih tanaman: ");

                        if (pilihan < 1 || pilihan > 3) {
                            System.out.println("Pilihan tidak tersedia!");
                            break;
                        }

                        System.out.print("Nama tanaman: ");
                        String nama = input.nextLine();

                        double tinggi = bacaDouble(input, "Tinggi tanaman (cm): ");

                        double kelembaban = bacaKelembaban(input);

                        if (pilihan == 1) {
                            tanaman = new TanamanHias(nama, tinggi, kelembaban);
                        } else if (pilihan == 2) {
                            tanaman = new TanamanBuah(nama, tinggi, kelembaban);
                        } else {
                            tanaman = new TanamanSayur(nama, tinggi, kelembaban);
                        }

                        System.out.println("\n--- INPUT JADWAL ---");

                        int siram = bacaInt(input, "Siram setiap berapa hari: ");

                        int pupuk = bacaInt(input, "Pupuk setiap berapa hari: ");

                        int pangkas = bacaInt(input, "Pangkas setiap berapa hari: ");

                        jadwal = new Jadwal(siram, pupuk, pangkas);

                        System.out.println("\nTanaman berhasil ditambahkan!");
                        break;

                    case 2:
                        if (tanaman == null) {
                            System.out.println("Tambahkan tanaman terlebih dahulu!");
                        } else {
                            System.out.println("\n--- HASIL MONITORING ---");
                            tanaman.tampilkanInfo(); // polymorphism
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
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        } finally {
            input.close();
            System.out.println("Program berakhir. Sampai jumpa!");
        }
    }

    public static int bacaInt(Scanner input, String pesan) {
        int angka = 0;
        while (true) {
            try {
                System.out.print(pesan);
                angka = input.nextInt();
                input.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Input harus berupa angka bulat! Silakan ulangi.");
                input.nextLine();
            }
        }
        return angka;
    }

    public static double bacaDouble(Scanner input, String pesan) {
        double angka = 0;
        while (true) {
            try {
                System.out.print(pesan);
                angka = input.nextDouble();
                input.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Input harus berupa angka! Silakan ulangi.");
                input.nextLine();
            }
        }
        return angka;
    }

    public static double bacaKelembaban(Scanner input) {
        double kelembaban = 0;
        while (true) {
            try {
                System.out.print("Kelembaban (%): ");
                kelembaban = input.nextDouble();
                input.nextLine();
                if (kelembaban < 0 || kelembaban > 100) {
                    throw new IllegalArgumentException("Kelembaban harus antara 0 sampai 100!");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Input harus berupa angka! Silakan ulangi.");
                input.nextLine();
            }
        }
        return kelembaban;
    }
}