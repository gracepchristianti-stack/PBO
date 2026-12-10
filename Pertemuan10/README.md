# Pertemuan 10 - Polymorphism

## Rangkuman Materi

### Pengertian Polymorphism
Polymorphism adalah salah satu konsep OOP yang berarti banyak bentuk. Polymorphism memungkinkan method yang sama memiliki perilaku berbeda pada setiap objek.

### Method Overriding
Method Overriding adalah penulisan ulang method dari class induk ke class anak dengan implementasi yang berbeda.

### Keuntungan Polymorphism
- Memudahkan penggunaan kembali kode.
- Mengurangi penulisan kode yang berulang.
- Membuat program lebih mudah dikembangkan.

## Penjelasan Codingan

Program ini menggunakan contoh hewan, yaitu Mamalia, Reptil, dan Unggas.

- **Hewan.java**: Class induk yang menyimpan atribut nama, habitat, dan umur serta memiliki method `tampilkanInfo()` dan `bergerak()`.
- **Mamalia.java**: Class turunan dari Hewan yang memiliki cara bergerak dengan berjalan.
- **Reptil.java**: Class turunan dari Hewan yang memiliki cara bergerak dengan melata.
- **Unggas.java**: Class turunan dari Hewan yang memiliki cara bergerak dengan berjalan dan terbang.
- **Main.java**: Class utama yang digunakan untuk memasukkan data hewan dan menampilkan informasi serta cara bergeraknya.

## Penerapan Polymorphism
Polymorphism diterapkan melalui method `bergerak()` yang di-override pada class Mamalia, Reptil, dan Unggas.

Ketiga objek menggunakan tipe referensi `Hewan`, tetapi menghasilkan cara bergerak yang berbeda sesuai dengan jenis hewannya.

## Project Individu: Monitoring Tanaman

Polymorphism diterapkan melalui method `tampilkanInfo()` yang di-override pada class TanamanHias, TanamanBuah, dan TanamanSayur.

Ketiga objek menggunakan tipe referensi `Tanaman`, tetapi menampilkan jenis yang berbeda sesuai dengan objeknya.
