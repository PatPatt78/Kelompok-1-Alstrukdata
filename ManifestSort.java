import java.util.Scanner;

// Mengurutkan manifest pengiriman barang berdasarkan batas waktu deadline
// atau prioritas layanan (mis. Express vs Reguler).
// Implementasi manual Quick Sort atau Shell Sort (jangan gunakan Arrays.sort).
// JANGAN ubah nama class `ManifestSort` dan signature `public static void run(Scanner scanner)`.
public class ManifestSort {

    // TODO: Definisikan struktur data ManifestItem dan implementasi quickSort() / shellSort()

    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nURUTKAN MANIFEST PENGIRIMAN");
            System.out.println("1. Tambah Data Manifest Pengiriman");
            System.out.println("2. Tampilkan Manifest Saat Ini");
            System.out.println("3. Urutkan Berdasarkan Prioritas");
            System.out.println("4. Urutkan Berdasarkan Deadline Terdekat");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Tambah item manifest pengiriman baru
                    System.out.println("[TODO] Fitur tambah manifest belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Tampilkan daftar manifest saat ini
                    System.out.println("[TODO] Fitur tampilkan manifest belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Panggil Quick Sort / Shell Sort berdasarkan prioritas layanan
                    System.out.println("[TODO] Fitur sorting prioritas belum diimplementasikan.");
                    break;
                case "4":
                    // TODO: Panggil Quick Sort / Shell Sort berdasarkan deadline
                    System.out.println("[TODO] Fitur sorting deadline belum diimplementasikan.");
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
