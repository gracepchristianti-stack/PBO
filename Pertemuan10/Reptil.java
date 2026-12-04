package Pertemuan10;

public class Reptil extends Hewan {

    public Reptil(String nama, String habitat, int umur) {
        super(nama, habitat, umur);
    }

    @Override
    public void bergerak() {
        System.out.println("Cara bergerak: Melata");
    }
}