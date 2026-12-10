package Pertemuan07;

public class ReferenceVariables {
 
    static class Mahasiswa {
        String nama;
        int nim;
 
        Mahasiswa(String nama, int nim) {
            this.nama = nama;
            this.nim = nim;
        }
    }
 
    static void tampilkan(Mahasiswa a, Mahasiswa b) {
        System.out.println(a.nim + " - " + a.nama);
        System.out.println(b.nim + " - " + b.nama);
    }
 
    public static void main(String[] args) {
        Mahasiswa mhs1, mhs2;
        mhs1 = new Mahasiswa("Budi", 101);
        mhs2 = new Mahasiswa("Sari", 102);
 
        tampilkan(mhs1, mhs2);
    }
}
