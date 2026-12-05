import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

// Mengurutkan manifest pengiriman menggunakan algoritma Quick Sort.
// Urutan: Express lebih dahulu, kemudian Reguler.
// Jika layanan sama, deadline yang paling dekat didahulukan.
public class ManifestQuickSort {

    private static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("dd-MM-uuuu");

    // Data paket dalam manifest pengiriman.
    private static class Paket {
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

    // Penyimpanan data manifest.
    private static ArrayList<Paket> manifest = new ArrayList<>();

    // Data awal untuk percobaan program.
    static {
        manifest.add(new Paket("RS001", "Laptop", "Reguler",
                LocalDate.of(2026, 12, 10)));

        manifest.add(new Paket("RS002", "Smartphone", "Express",
                LocalDate.of(2026, 12, 7)));

        manifest.add(new Paket("RS003", "Keyboard", "Reguler",
                LocalDate.of(2026, 12, 8)));

        manifest.add(new Paket("RS004", "Monitor", "Express",
                LocalDate.of(2026, 12, 6)));
    }

    // Menentukan prioritas layanan.
    // Express = 0, Reguler = 1.
    private static int prioritasLayanan(String layanan) {
        return layanan.equalsIgnoreCase("Express") ? 0 : 1;
    }

    // Membandingkan paket berdasarkan layanan dan deadline.
    private static int bandingkanPaket(Paket a, Paket b) {

        int hasilPrioritas = Integer.compare(
                prioritasLayanan(a.layanan),
                prioritasLayanan(b.layanan)
        );

        if (hasilPrioritas != 0) {
            return hasilPrioritas;
        }

        return a.deadline.compareTo(b.deadline);
    }

    // Proses partisi menggunakan elemen terakhir sebagai pivot.
    private static int partition(int low, int high) {

        Paket pivot = manifest.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (bandingkanPaket(manifest.get(j), pivot) <= 0) {

                i++;

                Paket sementara = manifest.get(i);
                manifest.set(i, manifest.get(j));
                manifest.set(j, sementara);
            }
        }

        Paket sementara = manifest.get(i + 1);
        manifest.set(i + 1, manifest.get(high));
        manifest.set(high, sementara);

        return i + 1;
    }

    // Implementasi algoritma Quick Sort secara rekursif.
    private static void quickSort(int low, int high) {

        if (low < high) {

            int posisiPivot = partition(low, high);

            quickSort(low, posisiPivot - 1);
            quickSort(posisiPivot + 1, high);
        }
    }

    // Menjalankan pengurutan manifest.
    private static void urutkanManifest() {

        if (manifest.size() > 1) {
            quickSort(0, manifest.size() - 1);
        }
    }

    // Menampilkan seluruh data manifest.
    private static void tampilkanManifest() {

        System.out.println("\n========== DAFTAR MANIFEST PENGIRIMAN ==========");

        if (manifest.isEmpty()) {
            System.out.println("Manifest pengiriman masih kosong.");
            return;
        }

        System.out.printf("%-5s %-12s %-20s %-12s %-12s%n",
                "No.", "Nomor Resi", "Nama Barang",
                "Layanan", "Deadline");

        System.out.println("---------------------------------------------------------------");

        for (int i = 0; i < manifest.size(); i++) {

            Paket p = manifest.get(i);

            System.out.printf("%-5d %-12s %-20s %-12s %-12s%n",
                    i + 1,
                    p.nomorResi,
                    p.namaBarang,
                    p.layanan,
                    p.deadline.format(FORMAT_TANGGAL));
        }

        System.out.println("Total paket: " + manifest.size());
    }

    // Membaca input teks dan memastikan tidak kosong.
    private static String bacaTeks(Scanner scanner, String prompt) {

        while (true) {

            System.out.print(prompt);
            String teks = scanner.nextLine().trim();

            if (!teks.isEmpty()) {
                return teks;
            }

            System.out.println("[!] Input tidak boleh kosong.");
        }
    }

    // Memeriksa nomor resi agar tidak duplikat.
    private static boolean resiSudahAda(String nomorResi) {

        for (Paket p : manifest) {

            if (p.nomorResi.equalsIgnoreCase(nomorResi)) {
                return true;
            }
        }

        return false;
    }

    // Membaca jenis layanan.
    private static String bacaLayanan(Scanner scanner) {

        while (true) {

            System.out.print("Jenis Layanan (Express/Reguler): ");
            String layanan = scanner.nextLine().trim();

            if (layanan.equalsIgnoreCase("Express")) {
                return "Express";
            }

            if (layanan.equalsIgnoreCase("Reguler")) {
                return "Reguler";
            }

            System.out.println("[!] Pilihan hanya Express atau Reguler.");
        }
    }

    // Membaca tanggal deadline.
    private static LocalDate bacaDeadline(Scanner scanner) {

        while (true) {

            System.out.print("Deadline (dd-MM-yyyy): ");
            String tanggal = scanner.nextLine().trim();

            try {
                return LocalDate.parse(tanggal, FORMAT_TANGGAL);

            } catch (DateTimeParseException e) {

                System.out.println(
                        "[!] Format tanggal salah. Contoh: 10-12-2026."
                );
            }
        }
    }

    // Menambahkan paket baru ke manifest.
    private static void tambahPaket(Scanner scanner) {

        System.out.println("\n--- TAMBAH PAKET ---");

        String nomorResi = bacaTeks(
                scanner, "Nomor Resi    : "
        );

        if (resiSudahAda(nomorResi)) {
            System.out.println("[!] Nomor resi sudah terdaftar.");
            return;
        }

        String namaBarang = bacaTeks(
                scanner, "Nama Barang   : "
        );

        String layanan = bacaLayanan(scanner);

        LocalDate deadline = bacaDeadline(scanner);

        manifest.add(new Paket(
                nomorResi.toUpperCase(),
                namaBarang,
                layanan,
                deadline
        ));

        System.out.println("[OK] Paket berhasil ditambahkan.");
    }

    // Menu utama modul Quick Sort.
    public static void run(Scanner scanner) {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== PENGURUTAN MANIFEST ==========");
            System.out.println("1. Tampilkan Manifest");
            System.out.println("2. Tambah Paket");
            System.out.println("3. Urutkan Manifest dengan Quick Sort");
            System.out.println("0. Kembali ke Menu Utama");

            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();

            switch (input) {

                case "1":
                    tampilkanManifest();
                    break;

                case "2":
                    tambahPaket(scanner);
                    break;

                case "3":

                    if (manifest.isEmpty()) {

                        System.out.println(
                                "[!] Manifest kosong, tidak ada data untuk diurutkan."
                        );

                    } else {

                        urutkanManifest();

                        System.out.println(
                                "[OK] Manifest berhasil diurutkan menggunakan Quick Sort."
                        );

                        System.out.println(
                                "[Info] Express didahulukan, kemudian deadline terdekat."
                        );

                        tampilkanManifest();
                    }

                    break;

                case "0":
                    back = true;
                    break;

                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }
        }
    }

    // Untuk pengujian modul secara terpisah.
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
