# Tugas Individu 1 - Java (Minggu 3 Sesi 4)

Repositori ini berisi jawaban untuk 6 pertanyaan tugas Java. Setiap pertanyaan dibuat dalam file Java terpisah agar mudah dicek dan dijalankan.

## Struktur File

- `src/pertanyaan1/Question1PrimitiveVsNonPrimitive.java`
- `src/pertanyaan2/Question2StaticVsNonStatic.java`
- `src/pertanyaan3/Question3IfElseVsSwitch.java`
- `src/pertanyaan4/Question4ArrayVsArrayList.java`
- `src/pertanyaan5/Question5TwoSum.java`
- `src/pertanyaan6/Question6Palindrome.java`

## Cara Menjalankan

### 1) Kompilasi semua file

```bash
javac $(find src -name "*.java")
```

### 2) Jalankan per pertanyaan

```bash
java -cp src pertanyaan1.Question1PrimitiveVsNonPrimitive
java -cp src pertanyaan2.Question2StaticVsNonStatic
java -cp src pertanyaan3.Question3IfElseVsSwitch
java -cp src pertanyaan4.Question4ArrayVsArrayList
java -cp src pertanyaan5.Question5TwoSum
java -cp src pertanyaan6.Question6Palindrome
```

### 3) Jalankan cepat dengan script launcher

```bash
chmod +x run_soal.sh
./run_soal.sh
```

Atau langsung pilih nomor soal lewat argumen:

```bash
./run_soal.sh 1
./run_soal.sh 2
./run_soal.sh 3
./run_soal.sh 4
./run_soal.sh 5
./run_soal.sh 6
```

Catatan: Pertanyaan 3, 5, dan 6 meminta input dari keyboard.

## Ringkasan Jawaban Tiap Pertanyaan

### Pertanyaan 1

Perbedaan tipe data primitif dan non-primitif:

- Primitif menyimpan nilai langsung (contoh: `int`, `double`, `boolean`).
- Non-primitif menyimpan referensi objek (contoh: `String`, array).

Di file `src/pertanyaan1/Question1PrimitiveVsNonPrimitive.java` ditampilkan contoh deklarasi dan penggunaan keduanya.

### Pertanyaan 2

Perbedaan metode statis dan non-statis:

- Metode statis milik class, dipanggil tanpa objek.
- Metode non-statis milik objek, dipanggil melalui instance.

Alasan `main` harus statis:

- JVM membutuhkan entry point yang bisa dipanggil langsung tanpa membuat objek.

Apakah `main` non-statis bisa jadi entry point standar?

- Tidak bisa, karena signature entry point Java yang dikenali JVM adalah `public static void main(String[] args)`.

Tentang akses statis/non-statis:

- Metode statis tidak dapat langsung mengakses anggota non-statis karena tidak punya konteks objek.
- Metode non-statis bisa mengakses anggota statis maupun non-statis.

### Pertanyaan 3

`if-else` vs `switch-case`:

- `if-else` cocok untuk kondisi kompleks.
- `switch-case` cocok untuk banyak pilihan nilai diskrit yang jelas.

File `src/pertanyaan3/Question3IfElseVsSwitch.java` memberi contoh klasifikasi jenis kendaraan (`motor`, `mobil`, atau lainnya) berdasarkan input string.

### Pertanyaan 4

Perbandingan Array dan ArrayList:

- Array: ukuran tetap, performa baik, sederhana.
- ArrayList: ukuran dinamis, mudah tambah/hapus elemen, method lebih kaya.

File `src/pertanyaan4/Question4ArrayVsArrayList.java` menunjukkan contoh `add` dan `remove` pada `ArrayList`.

### Pertanyaan 5

Program Two Sum:

- Menerima array integer `nums` dan integer `target`.
- Mengembalikan indeks dua angka yang jumlahnya sama dengan target.
- Menggunakan `HashMap` untuk efisiensi pencarian.
- Menangani eksepsi jika input kosong/invalid.

Contoh:

- Input: nums = [2, 7, 11, 15], target = 9
- Output: [0, 1]

### Pertanyaan 6

Program cek palindrom:

- Menentukan apakah bilangan bulat palindrom.
- Menggunakan `if-else` dan `while`.
- Logika dibuat di metode `isPalindrome(int x)` agar reusable.

Contoh:

- Input: 121 -> `true`
- Input: -121 -> `false`

## Catatan Tambahan

- Seluruh penjelasan dan output dibuat dalam Bahasa Indonesia.
- Kode dapat langsung dipindah ke repositori GitHub Anda.
