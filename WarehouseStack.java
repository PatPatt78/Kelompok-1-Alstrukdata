import java.util.Scanner;

// Mengatur tumpukan barang/kontainer vertikal di ruang simpan gudang utama.
// Implementasi manual struktur data Stack (LIFO - Last-In, First-Out).
// JANGAN ubah nama class `WarehouseStack` dan signature `public static void run(Scanner scanner)`.
public class WarehouseStack {

    // TODO: Definisikan Node/Class Kontainer (mis. kodeKontainer, namaBarang, beratKg) dan top stack

    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nTUMPUKAN KONTAINER GUDANG");
            System.out.println("1. Tambah Kontainer ke Tumpukan");
            System.out.println("2. Ambil Kontainer Teratas");
            System.out.println("3. Lihat Kontainer Teratas");
            System.out.println("4. Tampilkan Semua Tumpukan");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    // TODO: Minta input data kontainer lalu panggil method push()
                    System.out.println("[TODO] Fitur Push kontainer belum diimplementasikan.");
                    break;
                case "2":
                    // TODO: Panggil method pop() dan tampilkan kontainer yang diambil
                    System.out.println("[TODO] Fitur Pop kontainer belum diimplementasikan.");
                    break;
                case "3":
                    // TODO: Panggil method peek() dan tampilkan kontainer teratas
                    System.out.println("[TODO] Fitur Peek kontainer belum diimplementasikan.");
                    break;
                case "4":
                    // TODO: Tampilkan seluruh isi stack dari atas ke bawah
                    System.out.println("[TODO] Fitur tampilkan stack belum diimplementasikan.");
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
