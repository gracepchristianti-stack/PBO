package Pertemuan10;

public class Unggas extends Hewan {

    public Unggas(String nama, String habitat, int umur) {
        super(nama, habitat, umur);
    }

    @Override
    public void bergerak() {
        System.out.println("Cara bergerak: Berjalan dan terbang");
    }
}