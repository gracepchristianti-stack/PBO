package Live_Code;

public class TanamanBuah extends Tanaman {

    public TanamanBuah(String nama, double tinggi, double kelembaban) {
        super(nama, tinggi, kelembaban);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Jenis        : Tanaman Buah");
        super.tampilkanInfo();
    }
}