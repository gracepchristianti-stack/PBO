package QuizDua;

public class Bus extends Kendaraan {
    public Bus() {
        super("Bus", 10000);
    }

    @Override 
    public int hitungBiaya(int jam) {
        return tarif = jam;
    }
}
