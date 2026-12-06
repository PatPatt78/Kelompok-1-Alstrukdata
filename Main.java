import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        clearScreen();

        while (running) {
            printMainMenu();
            int choice = readInt(scanner, "Pilih menu: ");

            if (choice >= 1 && choice <= 6) {
                clearScreen();
            }

            switch (choice) {
                case 1:
                    CargoDockQueue.run(scanner);
                    clearScreen();
                    break;
                case 2:
                    WarehouseStack.run(scanner);
                    clearScreen();
                    break;
                case 3:
                    InventoryHashTable.run(scanner);
                    clearScreen();
                    break;
                case 4:
                    CatalogBST.run(scanner);
                    clearScreen();
                    break;
                case 5:
                    ManifestQuickSort.run(scanner);
                    clearScreen();
                    break;
                case 6:
                    TrackingBinarySearch.run(scanner);
                    clearScreen();
                    break;
                case 0:
                    System.out.println("\nTerima kasih telah menggunakan Sistem Logistik & Gudang Pintar.");
                    running = false;
                    break;
                default:
                    System.out.println("\n[!] Pilihan tidak valid. Silakan masukkan angka 0 sampai 6.");
            }
        }

        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\nSISTEM MANAJEMEN LOGISTIK & GUDANG PINTAR");
        System.out.println("1. Antrian Truk Loading Dock");
        System.out.println("2. Tumpukan Kontainer Gudang");
        System.out.println("3. Database Stok SKU / Barcode");
        System.out.println("4. Hirarki Katalog Barang");
        System.out.println("5. Urutkan Manifest Pengiriman");
        System.out.println("6. Lacak Nomor Resi / ID Paket");
        System.out.println("0. Keluar");
    }

    private static void clearScreen() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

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
