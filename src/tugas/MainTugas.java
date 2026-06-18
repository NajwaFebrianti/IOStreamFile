package tugas;

/* Nama: [Najwa Febrianti]
   NPM: [2410010335] */
public class MainTugas {
    public static void main(String[] args) {
        // 1. Kategori (Array String)
        String[] kategori = {"Alat Tulis", "Elektronik", "Sembako"};
        System.out.println("Kategori Barang:");
        for (String k : kategori) System.out.println("- " + k);

        // 2. Operasi Gudang
        Gudang gudang = new Gudang("barang.txt");
        gudang.tambahBarang(new Barang("Buku", 5000, 10));
        gudang.tambahBarang(new Barang("Pulpen", 2000, 20));
        gudang.tambahBarang(new Barang("Mouse", 50000, 5));
        gudang.tambahBarang(new Barang("Beras", 12000, 100));
        gudang.tambahBarang(new Barang("Gula", 15000, 50));

        gudang.simpanKeBerkas();

        // 3. Uji Muat Data
        Gudang gudangBaru = new Gudang("barang.txt");
        gudangBaru.muatDariBerkas();
        gudangBaru.tampilkanSemua();
        System.out.println("Total nilai persediaan: " + gudangBaru.totalNilai());
    }
}