# Soal 1 - Tebak Output 
## Output

A

C

D

E

## Penjelasan

Baris "B" tidak tercetak. Program mencetak "A", lalu mengakses angka[3]. Array angka hanya punya indeks 0 sampai 2, jadi terlempar ArrayIndexOutOfBoundsException. Eksekusi di blok try langsung berhenti, sehingga println("B") dilewati. Program masuk ke catch dan mencetak "C". Blok finally selalu dijalankan dan mencetak "D". Karena exception sudah ditangani, program lanjut dan mencetak "E".

---

# Soal 2 - Identifikasi Jenis Exception
1. int hasil = 15 / 0; → ArithmeticException (pembagian bilangan bulat dengan nol)
2. String nama = null; nama.length(); → NullPointerException (memanggil method pada objek null)
3. Integer.parseInt("sepuluh"); → NumberFormatException (string tidak bisa dikonversi ke angka)
4. data[5] pada array berisi 2 elemen → ArrayIndexOutOfBoundsException (indeks di luar batas)

# Soal 3 - Cari dan Perbaiki Bug (Debugging)
## Kesalahan pada Kode

- Kesalahan 1: Urutan catch salah

catch (Exception e) diletakkan sebelum catch (InputMismatchException e). Karena InputMismatchException merupakan turunan dari Exception, maka error tersebut sudah ditangkap oleh catch pertama. Akibatnya, catch kedua tidak bisa dijalankan.

- Kesalahan 2: Import InputMismatchException belum ada

Class InputMismatchException perlu di import agar bisa digunakan dalam kode.

## Kode Perbaikan ada di file Soal3.java

## Penjelasan

Urutan catch diubah dengan menempatkan InputMismatchException terlebih dahulu, baru Exception. Selain itu, sc.nextLine() digunakan untuk menghapus input yang salah supaya program tidak terus mengalami error yang sama. Jadi, program akan meminta pengguna memasukkan umur lagi sampai input yang dimasukkan berupa angka.

# Soal 4 -  Penggunaan throw dan throws
## Output

Masukkan saldo: 50000

Masukkan jumlah penarikan: 100000

Error: Saldo tidak mencukupi

## Keterangan

Scanner digunakan untuk input saldo dan jumlah penarikan. throw dan throws digunakan untuk menangani exception, sedangkan try-catch digunakan untuk menangkap error dan menampilkan pesannya.

# Soal 5 - Praktik Ngoding (Multi-catch + Loop + finally)
## Output

Masukkan bilangan a: 10

Masukkan bilangan b: 0

Bilangan b tidak boleh 0!

Proses pengecekan selesai

Masukkan bilangan a: 

## Jika pengguna memasukkan b = 0, program akan mengulang input.
