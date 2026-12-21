package QuizDua;

public class Mobil extends Kendaraan {
    public Mobil() {
        super("Mobil", 5000);
    }

    @Override 
    public int hitungBiaya(int jam) {
        return tarif = jam;
    }
}