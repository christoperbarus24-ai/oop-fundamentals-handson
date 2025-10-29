import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara pemrograman prosedural dan object-oriented.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Latihan 1: Data mahasiswa dengan variabel terpisah (cara lama)
        // Buat variabel untuk menyimpan data 3 mahasiswa
        // Setiap mahasiswa memiliki: nama, nim, jurusan, ipk
        String namaMhs1 = "Fajril"; // Isi dengan data mahasiswa 1
        String nimMhs1 = "2652042";
        String jurusanMhs1 = "Akuntansi";
        double ipkMhs1 = 3.75;

        String namaMhs2 = "Kenzo"; // Isi dengan data mahasiswa 2
        String nimMhs2 = "2645090";
        String jurusanMhs2 = "Bisnis Digital";
        double ipkMhs2 = 3.78;

        String namaMhs3 = "Lukman"; // Isi dengan data mahasiswa 3
        String nimMhs3 = "2675078";
        String jurusanMhs3 = "Teknik Informatika";
        double ipkMhs3 = 3.60;

        // Print semua data mahasiswa menggunakan cara prosedural
        System.out.println("\n=== DATA MAHASISWA (CARA PROSEDURAL) ===");

        // Implementasikan printing untuk semua mahasiswa
        System.out.println("Nama: " + namaMhs1);
        System.out.println("NIM: " + nimMhs1);
        System.out.println("Jurusan: " + jurusanMhs1);
        System.out.println("IPK: " + ipkMhs1);
        System.out.println("----------------------------");

        System.out.println("Nama: " + namaMhs2);
        System.out.println("NIM: " + nimMhs2);
        System.out.println("Jurusan: " + jurusanMhs2);
        System.out.println("IPK: " + ipkMhs2);
        System.out.println("----------------------------");

        System.out.println("Nama: " + namaMhs3);
        System.out.println("NIM: " + nimMhs3);
        System.out.println("Jurusan: " + jurusanMhs3);
        System.out.println("IPK: " + ipkMhs3);

        System.out.println("\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        // Tuliskan dalam komentar 3 masalah yang Anda lihat dari cara di atas
        // 1. Data mahasiswa tidak terstruktur, susah dikembangkan
        // 2. Sulit menambahkan method/operasi pada mahasiswa
        // 3. Sulit memanage banyak mahasiswa, rawan duplikasi kode

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Latihan 2: Menggunakan class Mahasiswa (akan dibuat di bawah)
        // Buat 3 object Mahasiswa
        // Set data untuk setiap mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Fajril", "2652042", "Akuntansi", 3.75);
        Mahasiswa mhs2 = new Mahasiswa("Kenzo", "2645090", "Bisnis Digital", 3.78);
        Mahasiswa mhs3 = new Mahasiswa("Lukman", "2675078", "Teknik Informatika", 3.60);
        // Latihan 2: Menggunakan class Mahasiswa
        // Print menggunakan method dari class
        mhs1.tampilkanInfo();
        mhs2.tampilkanInfo();
        mhs3.tampilkanInfo();

        // Buat object mahasiswa dan isi datanya
        // (Sudah dilakukan di atas melalui constructor)

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\n=== ANALOGI DUNIA NYATA ===");

        // Latihan 3: Implementasi analogi perpustakaan
        // Buat beberapa object Buku
        Buku buku1 = new Buku("Pemrograman Java", "Wijaya Santoso", "9786020001", 2020);
        Buku buku2 = new Buku("Dasar-Dasar Akuntansi", "Siti Jamilah", "9786020002", 2019);
        Buku buku3 = new Buku("Bisnis Digital Modern", "Hartono Andre", "9786020003", 2021);

        // Buat object Mahasiswa yang meminjam buku
        Mahasiswa peminjam1 = new Mahasiswa("Kenzo", "2645090", "Bisnis Digital", 3.78);
        Mahasiswa peminjam2 = new Mahasiswa("Fajril", "2652042", "Akuntansi", 3.78);

// Simulasikan proses peminjaman
        System.out.println("\n=== PROSES PEMINJAMAN ===");
        buku1.pinjamBuku(peminjam1.nama);   // Kenzo meminjam buku Pemrograman Java
        buku2.pinjamBuku(peminjam2.nama);  // Fajril meminjam buku Dasar-Dasar Akuntansi

        // Implementasikan analogi perpustakaan
        // Tampilkan info buku setelah dipinjam
        System.out.println("\n=== STATUS BUKU SETELAH DIPINJAM ===");
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
        buku3.tampilkanInfo();

        // Kembalikan buku
        System.out.println("\n=== PROSES PENGEMBALIAN ===");
        buku1.kembalikanBuku();
        buku1.tampilkanInfo();

        // ===== KEUNTUNGAN OOP =====
        System.out.println("\n=== KEUNTUNGAN OOP ===");
        System.out.println("1. Kode lebih terstruktur dan mudah dikembangkan.");
        System.out.println("2. Reusable, class dapat digunakan di berbagai program lain.");
        System.out.println("3. Lebih mudah di-maintain karena terpisah berdasarkan objek.");
        System.out.println("4. Mengurangi duplikasi kode (kode DRY).");
        System.out.println("5. Dapat mensimulasikan dunia nyata dengan baik (abstraksi, pewarisan, dll).");
    }
}

// ===== DEFINISI CLASS =====

// Buat class Mahasiswa dengan struktur berikut:
class Mahasiswa {
    // Instance variables
    // Definisikan instance variables untuk nama, nim, jurusan, ipk
    String nama;
    String nim;
    String jurusan;
    double ipk;

    // Constructor
    // Buat constructor untuk inisialisasi data mahasiswa
    Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Methods
    // Buat method untuk menampilkan informasi mahasiswa
        void tampilkanInfo() {
            System.out.println("----------------------------");
            System.out.println("Nama     : " + nama);
            System.out.println("NIM      : " + nim);
            System.out.println("Jurusan  : " + jurusan);
            System.out.println("IPK      : " + ipk);
            System.out.println("Lulus    : " + (isLulus() ? "Ya" : "Tidak"));
            System.out.println("Predikat : " + getPredikat());
        }
    // Buat method untuk mengecek apakah mahasiswa lulus (IPK >= 2.75)
        boolean isLulus() {
            return ipk >= 2.75;
        }
    // Buat method untuk menghitung predikat berdasarkan IPK
        String getPredikat() {
            if (ipk >= 3.75) {
                return "Cumlaude";
            } else if (ipk >= 3.50) {
                return "Sangat Memuaskan";
            } else if (ipk >= 3.00) {
                return "Memuaskan";
            } else if (ipk >= 2.75) {
                return "Cukup";
            } else {
                return "Tidak Lulus";
            }
        }
}

// Buat class Buku dengan struktur berikut:
class Buku {
    // Instance variables
    // Definisikan variables untuk judul, penulis, isbn, tahunTerbit, tersedia
    String judul;
    String penulis;
    String isbn;
    int tahunTerbit;
    boolean tersedia;
    String dipinjamOleh; // nama mahasiswa yang meminjam

    // Constructor
    // Buat constructor
    Buku(String judul, String penulis, String isbn, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = true; // buku pada awalnya Tersedia di perpus
        this.dipinjamOleh = ""; // belum ada mahasiswa yang meminjam
    }

    // Methods
    // Buat method untuk menampilkan info buku
    void tampilkanInfo() {
        System.out.println("----------------------------");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("ISBN        : " + isbn);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("Status      : " + (tersedia ? "Tersedia" : "Dipinjam oleh " + dipinjamOleh));
    }

    // Buat method untuk meminjam buku
    void pinjamBuku(String namaPeminjam) {
        if (tersedia) {
            tersedia = false;
            dipinjamOleh = namaPeminjam;
            System.out.println(namaPeminjam + " berhasil meminjam buku \"" + judul + "\"");
        } else {
            System.out.println("Buku \"" + judul + "\" sedang dipinjam oleh " + dipinjamOleh);
        }
    }

    // Buat method untuk mengembalikan buku
    void kembalikanBuku() {
        if (!tersedia) {
            System.out.println(dipinjamOleh + " mengembalikan buku \"" + judul + "\"");
            tersedia = true;
            dipinjamOleh = "";
        } else {
            System.out.println("Buku \"" + judul + "\" sudah tersedia di perpustakaan.");
        }
    }
}

// Buat class Perpustakaan yang mengelola buku dan peminjaman
class Perpustakaan {
    // Implementasikan class perpustakaan
    // Instance variables
    List<Buku> daftarBuku;

    // Constructor
    Perpustakaan() {
        daftarBuku = new ArrayList<>();
    }

    // Method untuk menambahkan buku ke perpustakaan
    void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
        System.out.println("Buku \"" + buku.judul + "\" ditambahkan ke perpustakaan.");
    }

    // Method untuk menampilkan semua buku
    void tampilkanSemuaBuku() {
        System.out.println("\n=== DAFTAR BUKU DI PERPUSTAKAAN ===");
        for (Buku buku : daftarBuku) {
            buku.tampilkanInfo();
        }
    }

    // Method untuk meminjam buku berdasarkan judul
    void pinjamBuku(String judul, String namaPeminjam) {
        for (Buku buku : daftarBuku) {
            if (buku.judul.equalsIgnoreCase(judul)) {
                buku.pinjamBuku(namaPeminjam);
                return;
            }
        }
        System.out.println("Buku dengan judul \"" + judul + "\" tidak ditemukan.");
    }

    // Method untuk mengembalikan buku berdasarkan judul
    void kembalikanBuku(String judul) {
        for (Buku buku : daftarBuku) {
            if (buku.judul.equalsIgnoreCase(judul)) {
                buku.kembalikanBuku();
                return;
            }
        }
        System.out.println("Buku dengan judul \"" + judul + "\" tidak ditemukan.");
    }
}




