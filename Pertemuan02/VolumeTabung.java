package Pertemuan02;

import java.util.Scanner;

public class VolumeTabung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Jari-jari: ");
        double r = input.nextDouble();

        System.out.print("Masukkan Tinggi: ");
        double t = input.nextDouble();

        double volume = Math.PI * r * r * t;

        System.out.println("Volume Tabung: " + volume);

        input.close();
    }
}
