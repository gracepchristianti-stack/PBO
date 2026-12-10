package Pertemuan07;

public class SimpleVariables {

    static int hitungLuas(int panjang, int lebar) {
        int luas;
        luas = panjang * lebar;
        return luas;
    }

    public static void main(String[] args) {
        int p = 12;
        int l = 5;
        int hasil;
        hasil = hitungLuas(p, l);
        System.out.println("Luas persegi panjang " + p + " x " + l + " = " + hasil);
    }
}