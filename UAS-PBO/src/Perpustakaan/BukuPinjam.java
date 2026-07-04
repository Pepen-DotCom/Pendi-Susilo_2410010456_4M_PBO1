package Perpustakaan;

public class BukuPinjam extends Buku {

    private char genre;
    private int hariTelat;

    public BukuPinjam(String judul, int jumlahHalaman, char genre, int hariTelat) {
        super(judul, jumlahHalaman);
        this.genre = genre;
        this.hariTelat = hariTelat;
    }

    // Seleksi if-else: kategori berdasarkan jumlah halaman
    public String getKategori() {
        if (getJumlahHalaman() > 200) {
            return "Tebal";
        } else {
            return "Tipis";
        }
    }

    // Seleksi switch: genre berdasarkan karakter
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

    // Perhitungan denda: hari telat x 2000
    public int hitungDenda() {
        return hariTelat * 2000;
    }

    // Overriding
    @Override
    public String displayInfo() {
        return "Judul    : " + getJudul() +
                "\nKategori : " + getKategori() +
                "\nGenre    : " + getGenreLengkap() +
                "\nDenda    : Rp" + hitungDenda();
    }
}