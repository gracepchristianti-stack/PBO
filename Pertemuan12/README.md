# Penjelasan Codingan 

## Program Suara Hewan (QuizSat

Program ini digunakan untuk menampilkan suara hewan berdasarkan pilihan pengguna.

** File	Penjelasan ** 

• Hewan.java	Class induk yang memiliki method suara() untuk menampilkan suara hewan secara umum.

• Kucing.java	Class turunan dari Hewan yang mengubah method suara() menjadi suara kucing.

• Anjing.java	Class turunan dari Hewan yang mengubah method suara() menjadi suara anjing.

• Main.java	Program utama yang menampilkan pilihan hewan, menerima input pengguna, dan menampilkan suara sesuai pilihan.

**Konsep OOP yang digunakan:**

- Inheritance: Kucing dan Anjing mewarisi class Hewan.
  
- Polymorphism: Variabel Hewan dapat digunakan untuk menyimpan objek Kucing atau Anjing.

- Overriding: Method suara() diubah sesuai karakteristik masing-masing hewan.

- Exception Handling: try-catch digunakan untuk menangani input yang bukan angka.

## Program Parkir Kendaraan (QuizDua) 

Program ini digunakan untuk memilih jenis kendaraan dan menghitung biaya parkir berdasarkan lama waktu parkir.

** File	Penjelasan **

• Kendaraan.java	Class induk yang menyimpan jenis kendaraan, tarif, dan method hitungBiaya().

• Motor.java	Class turunan untuk kendaraan motor dengan tarif Rp2.000.

• Mobil.java	Class turunan untuk kendaraan mobil dengan tarif Rp5.000.

• Bus.java	Class turunan untuk kendaraan bus dengan tarif Rp10.000.

• Main.java	Program utama untuk menerima pilihan kendaraan, lama parkir, dan menampilkan struk pembayaran.

**Konsep OOP yang digunakan:**

- Inheritance: Motor, Mobil, dan Bus mewarisi class Kendaraan.
  
- Encapsulation sederhana: Data kendaraan disimpan dalam atribut class.

- Polymorphism: Objek kendaraan dapat menggunakan referensi class induk Kendaraan.

- Overriding: Setiap kendaraan memiliki implementasi method hitungBiaya().

- Exception Handling: try-catch-finally digunakan untuk menangani kesalahan input dan menjalankan proses akhir.
