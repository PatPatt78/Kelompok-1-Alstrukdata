import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt(scanner, "Pilih menu: ");

            switch (choice) {
                case 1:
                    CargoDockQueue.run(scanner);
                    break;
                case 2:
                    WarehouseStack.run(scanner);
                    break;
                case 3:
                    InventoryHashTable.run(scanner);
                    break;
                case 4:
                    CatalogBST.run(scanner);
                    break;
                case 5:
                    ManifestQuickSort.run(scanner);
                    break;
                case 6:
                    TrackingBinarySearch.run(scanner);
                    break;
                case 7:
                    BranchRouteGraph.run(scanner);
                    break;
                case 0:
                    System.out.println("\nTerima kasih telah menggunakan Sistem Logistik & Gudang Pintar.");
                    running = false;
                    break;
                default:
                    System.out.println("\n[!] Pilihan tidak valid. Silakan masukkan angka 0 sampai 7.");
            }
        }

        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\nSISTEM MANAJEMEN LOGISTIK & GUDANG PINTAR");
        System.out.println("1. Antrian Truk Loading Dock       ");
        System.out.println("2. Tumpukan Kontainer Gudang       ");
        System.out.println("3. Database Stok SKU / Barcode     ");
        System.out.println("4. Hirarki Katalog Barang          ");
        System.out.println("5. Urutkan Manifest Pengiriman     ");
        System.out.println("6. Lacak Nomor Resi / ID Paket     ");
        System.out.println("7. Rute Distribusi Antar-Cabang    ");
        System.out.println("0. Keluar");
    }

    // Membaca input bilangan bulat dengan validasi agar program tidak crash
    // jika pengguna memasukkan huruf atau karakter non-angka.
    static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("[!] Input harus berupa angka. Coba lagi.");
            }
        }
    }
}
