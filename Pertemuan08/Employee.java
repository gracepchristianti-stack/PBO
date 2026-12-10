
package Pertemuan08;

import java.util.Scanner;

class Karyawan {
    String nama;
    void kerja() {
        System.out.println(nama + " sedang bekerja");
    }
}

class Manager extends Karyawan {
    void mengatur() {
        System.out.println(nama + " mengatur karyawan");
    }
}

class Director extends Manager {
    void memimpin() {
        System.out.println(nama + " memimpin perusahaan");
    }
}

public class Employee {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        Director d = new Director();
        d.nama = nama;

        d.kerja();
        d.mengatur();
        d.memimpin();

        input.close();
    }
}
