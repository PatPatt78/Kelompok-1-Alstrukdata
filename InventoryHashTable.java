import java.util.Scanner;

// Menyimpan database stok barang berbasis SKU/Kode Barcode sebagai Key
// untuk pencarian kuantitas & lokasi rak dalam waktu rata-rata O(1).
// Implementasi manual Hash Table (array of buckets + Separate Chaining / Open Addressing).
// JANGAN ubah nama class `InventoryHashTable` dan signature `public static void run(Scanner scanner)`.
public class InventoryHashTable {

    // TODO: Definisikan Entry/Bucket (sku, namaBarang, kuantitas, lokasiRak), fungsi hash, dan array buckets

    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nDATABASE STOK SKU / BARCODE");
            System.out.println("1. Tambah / Update Stok Barang");
            System.out.println("2. Cari Barang via SKU / Barcode");
            System.out.println("3. Hapus Data SKU");
            System.out.println("4. Tampilkan Seluruh Tabel Hash");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Input SKU, nama barang, jumlah stok, dan kode rak lalu masukkan ke Hash Table
                    System.out.println("[TODO] Fitur Put Hash Table belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Input SKU lalu cari kuantitas dan lokasi rak dalam O(1)
                    System.out.println("[TODO] Fitur Search SKU belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Input SKU lalu hapus entry dari Hash Table
                    System.out.println("[TODO] Fitur Remove SKU belum diimplementasikan.");
                    break;
                case "4":
                    // TODO: Tampilkan semua bucket beserta item yang tersimpan
                    System.out.println("[TODO] Fitur tampilkan Hash Table belum diimplementasikan.");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }
        }
    }

    // Untuk keperluan test run
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
