package bagian3.kontak;

public class MainKontak {
    public static void main(String[] args) {
        // Membuat objek pengelola
        BukuKontak buku = new BukuKontak("kontak.txt");

        // 1. Menambahkan kontak (sekarang dengan 3 parameter: nama, nomor, email)
        buku.tambahKontak(new Kontak("Andi", "0811111", "andi@email.com"));
        buku.tambahKontak(new Kontak("Budi", "0822222", "budi@email.com"));
        buku.tambahKontak(new Kontak("Citra", "0833333", "citra@email.com"));
        
        buku.tampilkanSemua();
        buku.simpanKeBerkas();
        
        System.out.println("\n--- Pengujian Fitur Baru ---");
        
        // 2. Menguji cariKontak
        buku.cariKontak("Budi");
        buku.cariKontak("Dedi"); // Mencoba cari yang tidak ada
        
        System.out.println();
        
        // 3. Menguji hapusKontak
        buku.hapusKontak("Andi");
        
        System.out.println("\n--- Daftar Setelah Penghapusan ---");
        buku.tampilkanSemua();
        
        System.out.println("\n--- Memuat Ulang dari Berkas ---");
        BukuKontak bukuLain = new BukuKontak("kontak.txt");
        bukuLain.muatDariBerkas();
        bukuLain.tampilkanSemua();
    }
}