package Pertemuan07;

public class CallingSequence {
    static void siapkanNasi() {
        System.out.println("Mulai Siapkan Nasi");
        System.out.println("Selesai Siapkan Nasi");
    }

    static void siapkanLauk() {
        System.out.println("Mulai Siapkan Lauk");
        System.out.println("Selesai Siapkan Lauk");
    }

    static void siapkanPesanan() {
        System.out.println("Mulai Siapkan Pesanan");
        siapkanNasi();
        siapkanLauk();
        System.out.println("Selesai Siapkan Pesanan");
    }

    public static void main(String[] args) {
        System.out.println("Mulai main");
        siapkanPesanan();
        System.out.println("Selesai main");
    }
}
