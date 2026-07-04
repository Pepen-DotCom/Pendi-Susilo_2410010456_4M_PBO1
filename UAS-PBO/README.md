# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi pengolahan data peminjaman buku perpustakaan menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini menerima input berupa judul buku, jumlah halaman, genre, dan jumlah hari telat dari peminjaman buku, dan memberikan output berupa informasi detail seperti kategori buku, genre lengkap, dan jumlah denda keterlambatan.


## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Buku`, `BukuPinjam`, dan `PerpustakaanApp` adalah contoh dari class.

```bash
public class Buku {
    ...
}

public class BukuPinjam extends Buku {
    ...
}

public class PerpustakaanApp {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `daftarBuku[i] = new BukuPinjam(judul, halaman, genre, telat);` adalah contoh pembuatan object.

```bash
daftarBuku[i] = new BukuPinjam(judul, halaman, genre, telat);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `judul` dan `jumlahHalaman` adalah contoh atribut di class `Buku`, sedangkan `genre` dan `hariTelat` adalah atribut tambahan di class `BukuPinjam`.

```bash
String judul;
int jumlahHalaman;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Buku` dan `BukuPinjam`.

```bash
public Buku(String judul, int jumlahHalaman) {
    this.judul = judul;
    this.jumlahHalaman = jumlahHalaman;
}

public BukuPinjam(String judul, int jumlahHalaman, char genre, int hariTelat) {
    super(judul, jumlahHalaman);
    this.genre = genre;
    this.hariTelat = hariTelat;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setJudul` dan `setJumlahHalaman` adalah contoh method mutator.

```bash
public void setJudul(String judul) {
    this.judul = judul;
}

public void setJumlahHalaman(int jumlahHalaman) {
    this.jumlahHalaman = jumlahHalaman;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getJudul`, `getJumlahHalaman`, `getKategori`, dan `getGenreLengkap` adalah contoh method accessor.

```bash
public String getJudul() {
    return judul;
}

public int getJumlahHalaman() {
    return jumlahHalaman;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, atribut `judul` dan `jumlahHalaman` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private String judul;
private int jumlahHalaman;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `BukuPinjam` mewarisi `Buku` dengan sintaks `extends`.

```bash
public class BukuPinjam extends Buku {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi, polymorphism bisa berbentuk Overloading ataupun Overriding. Pada kode ini, method `displayInfo(String)` di `Buku` merupakan overloading method `displayInfo` dan `displayInfo` di `BukuPinjam` merupakan override dari method `displayInfo` di `Buku`.

```bash
public String displayInfo(String catatan) {
    return displayInfo() + "\nCatatan: " + catatan;
}

@Override
public String displayInfo() {
    ...
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method `getKategori` dan seleksi `switch` dalam method `getGenreLengkap`.

```bash
public String getKategori() {
    if (getJumlahHalaman() > 200) {
        return "Tebal";
    } else {
        return "Tipis";
    }
}

public String getGenreLengkap() {
    switch (genre) {
        case 'F':
            return "Fiksi";
        case 'N':
            return "Non-Fiksi";
        default:
            return "Genre Lain";
    }
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk meminta input dan `for-each` untuk menampilkan data.

```bash
for (int i = 0; i < daftarBuku.length; i++) {
    ...
}

for (BukuPinjam buku : daftarBuku) {
    ...
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output.

```bash
Scanner scanner = new Scanner(System.in);
System.out.print("Judul Buku ke-" + (i + 1) + ": ");
String judul = scanner.nextLine();

System.out.println("\n=== Data Buku ===");
System.out.println(buku.displayInfo("Perpustakaan Kampus"));
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `BukuPinjam[] daftarBuku = new BukuPinjam[1];` adalah contoh penggunaan array.

```bash
BukuPinjam[] daftarBuku = new BukuPinjam[1];
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani error, misalnya saat user salah memasukkan huruf padahal seharusnya angka.

```bash
try {
    // code that might throw an exception
} catch (Exception e) {
    System.out.println("Input salah, coba lagi.");
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: [Pendi Susilo]
NPM: [2410010456]
