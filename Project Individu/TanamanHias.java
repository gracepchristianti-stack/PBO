
package Live_Code;

public class TanamanHias extends Tanaman {

    public TanamanHias(String nama, double tinggi, double kelembaban) {
        super(nama, tinggi, kelembaban);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Jenis        : Tanaman Hias");
        System.out.println("Batas Lembab : " + getBatasKelembaban() + "%");
        super.tampilkanInfo();
    }

    @Override
    public double getBatasKelembaban() {
        return 40;
    }
}