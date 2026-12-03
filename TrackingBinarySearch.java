import java.util.Scanner;

// Melakukan pencarian nomor resi / ID paket pada manifest pengiriman yang telah terurut
// dalam kompleksitas logaritmis O(log n).
// Implementasi manual Binary Search (jangan gunakan Arrays.binarySearch).
// JANGAN ubah nama class `TrackingBinarySearch` dan signature `public static void run(Scanner scanner)`.
public class TrackingBinarySearch {

    // TODO: Definisikan array/list paket terurut berdasarkan nomorResi dan method binarySearch()

    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nLACAK NOMOR RESI / ID PAKET");
            System.out.println("1. Tampilkan Daftar Resi Terurut");
            System.out.println("2. Cari Nomor Resi / ID Paket");
            System.out.println("3. Tambah Data Resi Baru");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Tampilkan semua nomor resi/ID paket yang sudah terurut
                    System.out.println("[TODO] Fitur tampilkan daftar resi belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Input nomor resi lalu jalankan Binary Search dan tampilkan status paket + jumlah langkah
                    System.out.println("[TODO] Fitur Binary Search resi belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Tambahkan data resi baru ke posisi yang menjaga urutan
                    System.out.println("[TODO] Fitur tambah resi belum diimplementasikan.");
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
