package Perpustakaan;

public class Buku {

    // Atribut
    private String judul;
    private int jumlahHalaman;

    // Constructor
    public Buku(String judul, int jumlahHalaman) {
        this.judul = judul;
        this.jumlahHalaman = jumlahHalaman;
    }

    // Setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }

    // Getter
    public String getJudul() {
        return judul;
    }

    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    // Method displayInfo tanpa parameter
    public String displayInfo() {
        return "Judul: " + getJudul() + "\nJumlah Halaman: " + getJumlahHalaman();
    }

    // Overloading: displayInfo dengan tambahan parameter catatan
    public String displayInfo(String catatan) {
        return displayInfo() + "\nCatatan: " + catatan;
    }
}