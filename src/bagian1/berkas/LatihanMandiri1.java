package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiri1 {
    public static void main(String[] args) {
        // 1. Cek keberadaan dan ukuran file
        File berkasLaporan = new File("laporan.txt");
        if (berkasLaporan.exists()) {
            System.out.println("Berkas laporan.txt ada.");
            System.out.println("Ukuran: " + berkasLaporan.length() + " byte");
        } else {
            System.out.println("Berkas laporan.txt tidak ditemukan.");
        }

        // 2. Membuat folder baru
        File folder = new File("arsip");
        if (folder.mkdir()) {
            System.out.println("Folder 'arsip' berhasil dibuat.");
        } else {
            System.out.println("Folder 'arsip' gagal dibuat atau sudah ada.");
        }

        // 3. Membuat dan menghapus file sementara
        File fileTemp = new File("sementara.txt");
        try {
            if (fileTemp.createNewFile()) {
                System.out.println("Sebelum dihapus, ada? " + fileTemp.exists());
                
                fileTemp.delete(); // Menghapus file
                System.out.println("Sesudah dihapus, ada? " + fileTemp.exists());
            }
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}