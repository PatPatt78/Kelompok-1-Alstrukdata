import java.util.Scanner;

// Mengatur tumpukan barang/kontainer vertikal di ruang simpan gudang utama.
// Implementasi manual struktur data Stack (LIFO - Last-In, First-Out).
// JANGAN ubah nama class `WarehouseStack` dan signature `public static void run(Scanner scanner)`.
public class WarehouseStack {

    // Node/Kontainer pada stack (linked list)
    private static class Kontainer {
        String kodeKontainer;
        String namaBarang;
        double beratKg;
        Kontainer next; // kontainer di bawahnya

        Kontainer(String kodeKontainer, String namaBarang, double beratKg) {
            this.kodeKontainer = kodeKontainer;
            this.namaBarang = namaBarang;
            this.beratKg = beratKg;
            this.next = null;
        }

        @Override
        public String toString() {
            return String.format("Kode: %s | Barang: %s | Berat: %s kg",
                    kodeKontainer, namaBarang, formatBerat(beratKg));
        }
    }

    // Puncak tumpukan dan jumlah elemen
    private static Kontainer top = null;
    private static int size = 0;

    // Data awal: dimasukkan urut K-001 sampai K-004, sehingga K-004 berada di puncak
    static {
        push("K-001", "Karton Packing Sedang", 120);
        push("K-002", "Keyboard Mekanikal", 85);
        push("K-003", "Monitor LED 24\"", 310);
        push("K-004", "Laptop Bisnis 14\"", 260);
    }

    // Push: letakkan kontainer baru di puncak tumpukan - O(1)
    private static void push(String kode, String nama, double berat) {
        Kontainer baru = new Kontainer(kode, nama, berat);
        baru.next = top;
        top = baru;
        size++;
    }

    // Pop: ambil kontainer teratas, mengembalikan null jika kosong - O(1)
    private static Kontainer pop() {
        if (isEmpty()) {
            return null;
        }
        Kontainer diambil = top;
        top = top.next;
        diambil.next = null;
        size--;
        return diambil;
    }

    // Peek: lihat kontainer teratas tanpa mengambilnya - O(1)
    private static Kontainer peek() {
        return top;
    }

    private static boolean isEmpty() {
        return top == null;
    }

    // Format berat: tanpa desimal jika bulat, selain itu tampilkan apa adanya (koma sebagai pemisah)
    private static String formatBerat(double berat) {
        if (berat == Math.floor(berat)) {
            return String.format("%.0f", berat);
        }
        return java.math.BigDecimal.valueOf(berat).stripTrailingZeros()
                .toPlainString().replace('.', ',');
    }

    // Tampilkan seluruh isi stack dari atas ke bawah
    private static void tampilkanSemua() {
        if (isEmpty()) {
            System.out.println("Tumpukan kosong.");
            return;
        }
        System.out.println("Isi tumpukan (atas -> bawah), total " + size + " kontainer:");
        Kontainer current = top;
        int posisi = 1;
        double totalBerat = 0;
        while (current != null) {
            String label = (current == top) ? " <- TOP" : "";
            System.out.println(posisi + ". " + current + label);
            totalBerat += current.beratKg;
            current = current.next;
            posisi++;
        }
        System.out.println("Total berat tumpukan: " + formatBerat(totalBerat) + " kg");
    }

    // Membaca string tidak kosong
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

    // Membaca berat (angka > 0), menerima koma atau titik sebagai pemisah desimal
    private static double bacaBerat(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = scanner.nextLine().trim().replace(',', '.');
            try {
                double berat = Double.parseDouble(teks);
                if (berat > 0 && !Double.isInfinite(berat)) {
                    return berat;
                }
                System.out.println("[!] Berat harus lebih besar dari 0.");
            } catch (NumberFormatException e) {
                System.out.println("[!] Berat harus berupa angka (contoh: 25.5).");
            }
        }
    }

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
                case "1": {
                    String kode = bacaTeks(scanner, "Kode kontainer : ");
                    String nama = bacaTeks(scanner, "Nama barang    : ");
                    double berat = bacaBerat(scanner, "Berat (kg)     : ");
                    push(kode, nama, berat);
                    System.out.println("[OK] Kontainer " + kode + " ditambahkan ke puncak tumpukan.");
                    break;
                }
                case "2": {
                    Kontainer diambil = pop();
                    if (diambil == null) {
                        System.out.println("[!] Tumpukan kosong, tidak ada kontainer yang bisa diambil.");
                    } else {
                        System.out.println("[OK] Kontainer diambil:");
                        System.out.println(diambil);
                    }
                    break;
                }
                case "3": {
                    Kontainer teratas = peek();
                    if (teratas == null) {
                        System.out.println("[!] Tumpukan kosong.");
                    } else {
                        System.out.println("Kontainer teratas:");
                        System.out.println(teratas);
                    }
                    break;
                }
                case "4":
                    tampilkanSemua();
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
