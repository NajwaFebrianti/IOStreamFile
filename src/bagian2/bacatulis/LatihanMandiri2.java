package bagian2.bacatulis;

import java.io.*;

public class LatihanMandiri2 {
    public static void main(String[] args) {
        // 1. Tulis 5 nama hari dan baca kembali
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};
        
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt"))) {
            for (String h : hari) {
                penulis.println(h); // [cite: 14, 180]
            }
            System.out.println("5 nama hari berhasil ditulis.");
        } catch (IOException e) {
            System.out.println("Gagal menulis: " + e.getMessage()); // [cite: 135, 159]
        }

        // 2. Tambahkan (append) 2 nama hari lagi
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt", true))) {
            penulis.println("Sabtu");
            penulis.println("Minggu");
            System.out.println("Dua hari tambahan berhasil ditambahkan.");
        } catch (IOException e) {
            System.out.println("Gagal menambah data: " + e.getMessage()); // [cite: 182]
        }

        // 3. Baca seluruh isi berkas dan hitung jumlah baris
        int jumlahBaris = 0;
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            String baris;
            System.out.println("\n== Daftar Seluruh Hari ==");
            while ((baris = pembaca.readLine()) != null) { // [cite: 143, 165]
                System.out.println(baris);
                jumlahBaris++; // [cite: 156]
            }
            System.out.println("Total jumlah baris: " + jumlahBaris);
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage()); // [cite: 159]
        }
    }
}