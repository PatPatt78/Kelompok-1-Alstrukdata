import java.util.Scanner;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class CatalogBST {

    // Format angka agar harga besar tidak tampil dalam notasi ilmiah.
    static final DecimalFormat FORMAT_HARGA = new DecimalFormat(
            "#,##0.##", DecimalFormatSymbols.getInstance(Locale.forLanguageTag("id-ID")));

    static String formatHarga(double harga) {
        return FORMAT_HARGA.format(harga);
    }

    // Struktur Node BST
    static class BSTNode {
        String namaBarang;
        double harga;
        BSTNode left, right;

        BSTNode(String namaBarang, double harga) {
            this.namaBarang = namaBarang;
            this.harga = harga;
            left = right = null;
        }
    }

    static BSTNode root = null;

    // Membaca angka dan menolak nilai nol atau negatif.
    static double inputAngka(Scanner scanner, String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                double angka = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(angka) && angka > 0) {
                    return angka;
                }
                System.out.println("Harga/bobot harus lebih besar dari 0.");
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka yang valid!");
            }
        }
    }

    // Insert BST. Harga kembar tetap diterima dan ditempatkan di kanan.
    static BSTNode insert(BSTNode node, String nama, double harga) {
        if (node == null) {
            return new BSTNode(nama, harga);
        }

        if (harga < node.harga) {
            node.left = insert(node.left, nama, harga);
        } else { // harga >= node.harga, termasuk harga yang sama
            node.right = insert(node.right, nama, harga);
        }

        return node;
    }

    // In-Order Traversal
    static void inOrder(BSTNode node) {
        if (node != null) {
            inOrder(node.left);
            System.out.println("Barang: " + node.namaBarang
                    + " | Harga/Bobot: " + formatHarga(node.harga));
            inOrder(node.right);
        }
    }

    // Search barang berdasarkan nilai
    static BSTNode search(BSTNode node, double harga) {
        if (node == null || node.harga == harga) {
            return node;
        }

        if (harga < node.harga) {
            return search(node.left, harga);
        } else {
            return search(node.right, harga);
        }
    }

    // Filter rentang harga/bobot
    static void filterRange(BSTNode node, double min, double max) {
        if (node == null) return;

        if (node.harga >= min) {
            filterRange(node.left, min, max);
        }

        if (node.harga >= min && node.harga <= max) {
            System.out.println("Barang: " + node.namaBarang
                    + " | Harga/Bobot: " + formatHarga(node.harga));
        }

        if (node.harga <= max) {
            filterRange(node.right, min, max);
        }
    }

    // Mencari node terkecil
    static BSTNode minValue(BSTNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // Delete BST: menghapus satu barang dengan harga yang dicari.
    static BSTNode delete(BSTNode node, double harga) {
        if (node == null) return null;

        if (harga < node.harga) {
            node.left = delete(node.left, harga);
        } else if (harga > node.harga) {
            node.right = delete(node.right, harga);
        } else {
            // Kasus 0 anak atau 1 anak
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            // Kasus 2 anak
            BSTNode pengganti = minValue(node.right);
            node.namaBarang = pengganti.namaBarang;
            node.harga = pengganti.harga;
            node.right = delete(node.right, pengganti.harga);
        }

        return node;
    }

    public static void run(Scanner scanner) {
        boolean back = false;

        while (!back) {
            System.out.println("\nHIERARKI KATALOG BARANG");
            System.out.println("1. Tambah Barang ke Katalog");
            System.out.println("2. Tampilkan Katalog Terurut");
            System.out.println("3. Cari Barang / Filter Rentang Harga atau Bobot");
            System.out.println("4. Hapus Barang dari Katalog");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    String nama;
                    do {
                        System.out.print("Masukkan nama barang: ");
                        nama = scanner.nextLine().trim();
                        if (nama.isEmpty()) {
                            System.out.println("Nama barang tidak boleh kosong.");
                        }
                    } while (nama.isEmpty());

                    double harga = inputAngka(scanner, "Masukkan harga/bobot: ");
                    root = insert(root, nama, harga);
                    System.out.println("Barang berhasil ditambahkan.");
                    break;

                case "2":
                    if (root == null) {
                        System.out.println("Katalog masih kosong.");
                    } else {
                        System.out.println("\nKATALOG TERURUT:");
                        inOrder(root);
                    }
                    break;

                case "3":
                    System.out.println("1. Cari nilai spesifik");
                    System.out.println("2. Filter rentang nilai");
                    System.out.print("Pilih: ");
                    String pilihan = scanner.nextLine().trim();

                    if (pilihan.equals("1")) {
                        double cari = inputAngka(scanner,
                                "Masukkan harga/bobot yang dicari: ");
                        BSTNode hasil = search(root, cari);

                        if (hasil != null) {
                            System.out.println("Barang ditemukan: "
                                    + hasil.namaBarang + " | "
                                    + formatHarga(hasil.harga));
                        } else {
                            System.out.println("Barang tidak ditemukan.");
                        }

                    } else if (pilihan.equals("2")) {
                        double min = inputAngka(scanner, "Nilai minimum: ");
                        double max = inputAngka(scanner, "Nilai maksimum: ");

                        if (min > max) {
                            System.out.println("Rentang tidak valid.");
                        } else {
                            System.out.println("Hasil filter:");
                            filterRange(root, min, max);
                        }
                    } else {
                        System.out.println("Pilihan tidak valid.");
                    }
                    break;

                case "4":
                    double hapus = inputAngka(scanner,
                            "Masukkan harga/bobot barang yang dihapus: ");

                    if (search(root, hapus) == null) {
                        System.out.println("Barang tidak ditemukan.");
                    } else {
                        root = delete(root, hapus);
                        System.out.println("Barang berhasil dihapus.");
                    }
                    break;

                case "0":
                    back = true;
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Untuk test run
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
