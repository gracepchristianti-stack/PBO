package Live_Code;

public class TanamanSayur extends Tanaman {

    public TanamanSayur(String nama, double tinggi, double kelembaban) {
        super(nama, tinggi, kelembaban);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Jenis        : Tanaman Sayur");
        super.tampilkanInfo();
    }
}