# Tugas Lab PBO - Pertemuan 8: Overloading & Polimorfisme

Repository ini berisi implementasi kode Java untuk menjawab tugas praktikum mata kuliah **Pemrograman Berorientasi Objek (PBO)** Modul ke-8 mengenai konsep *Overloading* dan *Polimorfisme*.

## Identitas Mahasiswa
* **Nama:** Danendra Nawfal Radhitya
* **NIM:** A11.2024.15999
* **Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)

---

## Struktur Direktori

Kodingan dibagi menjadi dua package utama di dalam folder `src/` untuk merepresentasikan masing-masing poin soal:

```text
src/
├── soal1_overloading/
│   ├── Demo.java       # Implementasi class untuk analisa widening (Pertanyaan 1.1)
│   ├── DemoMain.java   # Driver class eksekusi pembuktian argumen char (Pertanyaan 1.1)
│   ├── Sum.java        # Demonstrasi dasar overloading (Code 1.1)
│   └── Test.java       # Bukti implementasi overloading method main (Pertanyaan 1.3)
│
└── soal2_polimorfisme/
    ├── App.java        # Driver class utama dengan input dinamis Scanner (Poin a & b)
    ├── BangunDatar.java # Superclass bangun datar (ditambahkan atribut jari-jari 'r')
    ├── Lingkaran.java  # Subclass kreasi baru untuk Poin c
    ├── SegiEmpat.java  # Subclass persegi & persegi panjang
    └── Segitiga.java   # Subclass segitiga
```

---

## Cara Kompilasi dan Menjalankan Program

Pastikan terminal Anda berada di root direktori project ini.

### 1. Bagian Overloading (`soal1_overloading`)
* **Kompilasi:**
  ```zsh
  javac -d out src/soal1_overloading/*.java
  ```
* **Menjalankan Dasar Overloading (Sum):**
  ```zsh
  java -cp out soal1_overloading.Sum
  ```
* **Menjalankan Pembuktian Widening (DemoMain):**
  ```zsh
  java -cp out soal1_overloading.DemoMain
  ```
* **Menjalankan Bukti Overload Method Main (Test):**
  ```zsh
  java -cp out soal1_overloading.Test
  ```

### 2. Bagian Polimorfisme (`soal2_polimorfisme`)
* **Kompilasi:**
  ```zsh
  javac -d out src/soal2_polimorfisme/*.java
  ```
* **Menjalankan Aplikasi Bangun Datar Lengkap (App):**
  ```zsh
  java -cp out soal2_polimorfisme.App
  ```
