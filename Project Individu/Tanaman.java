
package Live_Code;

public class Tanaman {
    private String nama;
    private double tinggi;
    private double kelembaban;

    public Tanaman(String nama, double tinggi, double kelembaban) {
        this.nama = nama;
        this.tinggi = tinggi;
        this.kelembaban = kelembaban;
    }

    public String getNama() {
        return nama;
    }

    public double getTinggi() {
        return tinggi;
    }

    public double getKelembaban() {
        return kelembaban;
    }

    public void tampilkanInfo() {
        System.out.println("Nama Tanaman : " + nama);
        System.out.println("Tinggi       : " + tinggi + " cm");
        System.out.println("Kelembaban   : " + kelembaban + "%");

        if (kelembaban < getBatasKelembaban()) {
            System.out.println("Status       : Perlu disiram!");
        } else {
            System.out.println("Status       : Kelembaban cukup");
        }
    }

    // Seperti AnimalSound() pada slide: di-override berbeda oleh tiap subclass
    public double getBatasKelembaban() {
        return 40;
    }
}