import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ManifestQuickSort {

    // Class untuk menyimpan data paket
    static class Paket {
        String nomorResi;
        String namaBarang;
        String layanan;
        LocalDate deadline;

        Paket(String nomorResi, String namaBarang,
              String layanan, LocalDate deadline) {
            this.nomorResi = nomorResi;
            this.namaBarang = namaBarang;
            this.layanan = layanan;
            this.deadline = deadline;
        }
    }

    // Menyimpan seluruh data manifest
    private static ArrayList<Paket> manifest = new ArrayList<>();

    private static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Data dummy bersama dari kelompok
    static {
        manifest.add(new Paket(
            "RS001",
            "Laptop Bisnis 14\"",
            "Reguler",
            LocalDate.of(2026, 12, 10)
        ));

        manifest.add(new Paket(
            "RS002",
            "Karton Packing Sedang",
            "Express",
            LocalDate.of(2026, 12, 7)
        ));

        manifest.add(new Paket(
            "RS003",
            "Keyboard Mekanikal",
            "Reguler",
            LocalDate.of(2026, 12, 8)
        ));

        manifest.add(new Paket(
            "RS004",
            "Monitor LED 24\"",
            "Express",
            LocalDate.of(2026, 12, 6)
        ));
    }

    // Menentukan prioritas layanan
    private static int prioritasLayanan(String layanan) {
        if (layanan.equalsIgnoreCase("Express")) {
            return 0;
        } else {
            return 1;
        }
    }

    // Membandingkan paket berdasarkan layanan dan deadline
    private static int bandingkanPaket(Paket a, Paket b) {

        // Express didahulukan daripada Reguler
        int hasilLayanan = Integer.compare(
            prioritasLayanan(a.layanan),
            prioritasLayanan(b.layanan)
        );

        if (hasilLayanan != 0) {
            return hasilLayanan;
        }

        // Jika layanan sama, deadline terdekat didahulukan
        return a.deadline.compareTo(b.deadline);
    }

    // Proses partition Quick Sort
    private static int partition(int low, int high) {

        // Mengambil elemen terakhir sebagai pivot
        Paket pivot = manifest.get(high);

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (bandingkanPaket(manifest.get(j), pivot) <= 0) {
                i++;

                // Menukar posisi elemen
                Paket temp = manifest.get(i);
                manifest.set(i, manifest.get(j));
                manifest.set(j, temp);
            }
        }

        // Menempatkan pivot pada posisi yang benar
        Paket temp = manifest.get(i + 1);
        manifest.set(i + 1, manifest.get(high));
        manifest.set(high, temp);

        return i + 1;
    }

    // Algoritma Quick Sort secara rekursif
    private static void quickSort(int low, int high) {

        if (low < high) {

            // Menentukan posisi pivot
            int pi = partition(low, high);

            // Mengurutkan bagian kiri pivot
            quickSort(low, pi - 1);

            // Mengurutkan bagian kanan pivot
            quickSort(pi + 1, high);
        }
    }

    // Mengurutkan seluruh manifest
    public static void urutkanManifest() {

        if (!manifest.isEmpty()) {
            quickSort(0, manifest.size() - 1);
        }
    }

    // Menampilkan data manifest
    private static void tampilkanManifest() {

        System.out.println("\n========== DATA MANIFEST ==========");

        if (manifest.isEmpty()) {
            System.out.println("Belum ada data paket.");
            return;
        }

        System.out.printf(
            "%-10s %-25s %-12s %-15s%n",
            "Resi", "Nama Barang", "Layanan", "Deadline"
        );

        System.out.println(
            "---------------------------------------------------------------"
        );

        for (Paket p : manifest) {

            System.out.printf(
                "%-10s %-25s %-12s %-15s%n",
                p.nomorResi,
                p.namaBarang,
                p.layanan,
                p.deadline.format(FORMAT_TANGGAL)
            );
        }
    }

    // Membaca input teks
    private static String bacaTeks(
            Scanner scanner, String pesan) {

        System.out.print(pesan);
        return scanner.nextLine().trim();
    }

    // Memeriksa apakah nomor resi sudah digunakan
    private static boolean resiSudahAda(String resi) {

        for (Paket p : manifest) {

            if (p.nomorResi.equalsIgnoreCase(resi)) {
                return true;
            }
        }

        return false;
    }

    // Input dan validasi layanan paket
    private static String bacaLayanan(Scanner scanner) {

        while (true) {

            String layanan = bacaTeks(
                scanner, "Layanan (Express/Reguler): "
            );

            if (layanan.equalsIgnoreCase("Express")) {
                return "Express";

            } else if (layanan.equalsIgnoreCase("Reguler")) {
                return "Reguler";
            }

            System.out.println(
                "Layanan tidak valid! Pilih Express atau Reguler."
            );
        }
    }

    // Input dan validasi deadline
    private static LocalDate bacaDeadline(Scanner scanner) {

        while (true) {

            String tanggal = bacaTeks(
                scanner, "Deadline (dd-MM-yyyy): "
            );

            try {
                return LocalDate.parse(
                    tanggal, FORMAT_TANGGAL
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                    "Format tanggal salah! Contoh: 08-12-2026"
                );
            }
        }
    }

    // Menambahkan paket baru
    private static void tambahPaket(Scanner scanner) {

        System.out.println("\n========== TAMBAH PAKET ==========");

        String resi;

        while (true) {

            resi = bacaTeks(scanner, "Nomor Resi: ");

            if (resi.isEmpty()) {

                System.out.println(
                    "Nomor resi tidak boleh kosong!"
                );

            } else if (resiSudahAda(resi)) {

                System.out.println(
                    "Nomor resi sudah digunakan!"
                );

            } else {
                break;
            }
        }

        String namaBarang;

        while (true) {

            namaBarang = bacaTeks(
                scanner, "Nama Barang: "
            );

            if (!namaBarang.isEmpty()) {
                break;
            }

            System.out.println(
                "Nama barang tidak boleh kosong!"
            );
        }

        String layanan = bacaLayanan(scanner);

        LocalDate deadline = bacaDeadline(scanner);

        manifest.add(new Paket(
            resi,
            namaBarang,
            layanan,
            deadline
        ));

        System.out.println(
            "\nPaket berhasil ditambahkan!"
        );
    }

    // Menu utama Quick Sort
    public static void run(Scanner scanner) {

        int pilihan;

        do {

            System.out.println("\n================================");
            System.out.println("     MENU MANIFEST QUICK SORT");
            System.out.println("================================");
            System.out.println("1. Tampilkan Manifest");
            System.out.println("2. Tambah Paket");
            System.out.println("3. Urutkan Manifest");
            System.out.println("0. Kembali");
            System.out.println("================================");

            System.out.print("Pilih menu: ");

            String input = scanner.nextLine();

            try {

                pilihan = Integer.parseInt(input);

            } catch (NumberFormatException e) {

                pilihan = -1;
            }

            switch (pilihan) {

                case 1:
                    tampilkanManifest();
                    break;

                case 2:
                    tambahPaket(scanner);
                    break;

                case 3:
                    urutkanManifest();

                    System.out.println(
                        "\nManifest berhasil diurutkan menggunakan Quick Sort!"
                    );

                    tampilkanManifest();
                    break;

                case 0:
                    System.out.println(
                        "Kembali ke menu utama."
                    );
                    break;

                default:
                    System.out.println(
                        "Pilihan tidak valid!"
                    );
            }

        } while (pilihan != 0);
    }

    // Main untuk menjalankan program secara mandiri
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        run(scanner);
    }
}
