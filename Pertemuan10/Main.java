package Pertemuan10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== DATA MAMALIA ===");
        System.out.print("Nama: ");
        String nama1 = input.nextLine();
        System.out.print("Habitat: ");
        String habitat1 = input.nextLine();
        System.out.print("Umur: ");
        int umur1 = input.nextInt();
        input.nextLine();

        System.out.println("\n=== DATA REPTIL ===");
        System.out.print("Nama: ");
        String nama2 = input.nextLine();
        System.out.print("Habitat: ");
        String habitat2 = input.nextLine();
        System.out.print("Umur: ");
        int umur2 = input.nextInt();
        input.nextLine();

        System.out.println("\n=== DATA UNGGAS ===");
        System.out.print("Nama: ");
        String nama3 = input.nextLine();
        System.out.print("Habitat: ");
        String habitat3 = input.nextLine();
        System.out.print("Umur: ");
        int umur3 = input.nextInt();

        Hewan h1 = new Mamalia(nama1, habitat1, umur1);
        Hewan h2 = new Reptil(nama2, habitat2, umur2);
        Hewan h3 = new Unggas(nama3, habitat3, umur3);

        System.out.println("\n=== INFORMASI HEWAN ===");

        System.out.println("\nMamalia");
        h1.tampilkanInfo();
        h1.bergerak();

        System.out.println("\nReptil");
        h2.tampilkanInfo();
        h2.bergerak();

        System.out.println("\nUnggas");
        h3.tampilkanInfo();
        h3.bergerak();

        input.close();
    }
}