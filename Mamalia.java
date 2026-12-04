package Pertemuan10;

public class Mamalia extends Hewan {

    public Mamalia(String nama, String habitat, int umur) {
        super(nama, habitat, umur);
    }

    @Override
    public void bergerak() {
        System.out.println("Cara bergerak: Berjalan");
    }
}