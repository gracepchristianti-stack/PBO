package Pertemuan10;

public class Hewan {
    protected String nama;
    private String habitat;
    private int umur;

    public Hewan(String nama, String habitat, int umur) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
    }

    public String getHabitat() {
        return habitat;
    }

    public int getUmur() {
        return umur;
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Habitat: " + habitat);
        System.out.println("Umur: " + umur + " tahun");
    }

    public void bergerak() {
        System.out.println("Hewan bergerak");
    }
}