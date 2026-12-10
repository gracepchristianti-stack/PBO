
package Pertemuan08;

import java.util.Scanner;

class Buah {
    String nama;

    void makan() {
        System.out.println(nama + " bisa dimakan");
    }
}

class Apple extends Buah {
    void warna() {
        System.out.println(nama + " berwarna merah");
    }
}

class Mango extends Buah {
    void warna() {
        System.out.println(nama + " berwarna orange");
    }
}

class Banana extends Buah {
    void warna() {
        System.out.println(nama + " berwarna kuning");
    }
}

public class Fruits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama buah: ");
        String nama = input.nextLine();

        Apple a = new Apple();
        Mango m = new Mango();
        Banana b = new Banana();

        a.nama = nama;
        a.makan();
        a.warna();

        m.nama = nama;
        m.makan();
        m.warna();

        b.nama = nama;
        b.makan();
        b.warna();

        input.close();
    }
}
