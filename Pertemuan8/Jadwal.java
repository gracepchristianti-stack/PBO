package Live_Code;

public class Jadwal {
    private int siram;
    private int pupuk;
    private int pangkas;

    public Jadwal(int siram, int pupuk, int pangkas) {
        this.siram = siram;
        this.pupuk = pupuk;
        this.pangkas = pangkas;
    }

    public void tampilkanJadwal() {
        System.out.println("Penyiraman  : Setiap " + siram + " hari");
        System.out.println("Pemupukan   : Setiap " + pupuk + " hari");
        System.out.println("Pemangkasan : Setiap " + pangkas + " hari");
    }
}

