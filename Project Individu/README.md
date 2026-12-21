# Monitoring Tanaman 

Program Java berorientasi objek untuk memantau kelembaban tanaman dan mencatat jadwal perawatannya (siram, pupuk, dan pangkas). Status "perlu disiram" ditentukan oleh jenis tanaman: Hias (batas 40%), Buah (batas 50%), dan Sayur (batas 60%).

## Konsep PBO yang Diterapkan
- **Class dan Objek**: `Tanaman`, `TanamanHias`, `TanamanBuah`, `TanamanSayur`, dan `Jadwal` dibuat sebagai class. Data tanaman dan jadwal disimpan sebagai objek.
- **Encapsulation**: attribute bersifat `private` dan diakses melalui getter.
- **Inheritance**: tiga jenis tanaman mewarisi class `Tanaman`.
- **Polymorphism**: method `tampilkanInfo()` dan `getBatasKelembaban()` di-override oleh tiap jenis tanaman.
- **Exception Handling**: `try-catch`, `throw`, dan `finally` untuk menangani input yang tidak valid.
