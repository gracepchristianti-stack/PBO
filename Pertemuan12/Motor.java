package QuizDua;

public class Motor extends Kendaraan {
    public Motor() {
        super("Motor", 2000);
    }

    @Override 
    public int hitungBiaya(int jam) {
        return tarif = jam;
    }
}