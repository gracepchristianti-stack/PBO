
package Pertemuan08;

import java.util.Scanner;

class Manusia {
    String nama;

    void nama() {
        System.out.println("Nama: " + nama);
    }
}

class Mahasiswa extends Manusia {
    void belajar() {
        System.out.println("Sedang belajar");
    }
}

class MahasiswaKuliah extends Mahasiswa {
    void kuliah() {
        System.out.println("Sedang kuliah");
    }
}

public class Person {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        MahasiswaKuliah m = new MahasiswaKuliah();

        System.out.print("Masukkan nama: ");
        m.nama = input.nextLine();

        m.nama();
        m.belajar();
        m.kuliah();

        input.close();
    }
}
