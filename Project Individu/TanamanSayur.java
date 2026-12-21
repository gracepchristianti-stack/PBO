
package Live_Code;

public class TanamanSayur extends Tanaman {

    public TanamanSayur(String nama, double tinggi, double kelembaban) {
        super(nama, tinggi, kelembaban);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Jenis        : Tanaman Sayur");
        System.out.println("Batas Lembab : " + getBatasKelembaban() + "%");
        super.tampilkanInfo();
    }

    @Override
    public double getBatasKelembaban() {
        return 60;
    }
}