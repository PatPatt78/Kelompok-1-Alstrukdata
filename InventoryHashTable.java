import java.util.Scanner;

// Program untuk mengelola stok barang di gudang menggunakan Hash Table.
// Pencarian barang menggunakan SKU atau Barcode sebagai key.
public class InventoryHashTable {

    // Node untuk menyimpan data barang dalam Linked List
    private static class Entry {
        String sku;
        String namaBarang;
        int kuantitas;
        String lokasiRak;
        Entry next;

        Entry(String sku, String namaBarang, int kuantitas, String lokasiRak) {
            this.sku = sku;
            this.namaBarang = namaBarang;
            this.kuantitas = kuantitas;
            this.lokasiRak = lokasiRak;
            this.next = null;
        }

        @Override
        public String toString() {
            return String.format("[%s | %s | Stok: %d | Rak: %s]",
                    sku, namaBarang, kuantitas, lokasiRak);
        }
    }

    private static final int INITIAL_CAPACITY = 11;
    private static final double LOAD_FACTOR_THRESHOLD = 0.75;

    private static Entry[] buckets = new Entry[INITIAL_CAPACITY];
    private static int capacity = INITIAL_CAPACITY;
    private static int size = 0;

    // Data awal untuk percobaan program
    static {
        put("SKU-101", "Laptop Bisnis 14\"", 25, "Rak A-01");
        put("SKU-204", "Monitor LED 24\"", 40, "Rak A-03");
        put("SKU-305", "Keyboard Mekanikal", 75, "Rak B-02");
        put("8992761110012", "Karton Packing Sedang", 320, "Rak C-05");
    }

    // Menyamakan format SKU agar tidak terpengaruh huruf besar atau kecil
    private static String normalizeSku(String sku) {
        return sku.trim().toUpperCase();
    }

    // Menghitung indeks untuk menyimpan data barang
    private static int hash(String key) {
        long hashVal = 0;

        for (int i = 0; i < key.length(); i++) {
            hashVal = (hashVal * 31 + key.charAt(i)) & 0x7fffffffL;
        }

        return (int) (hashVal % capacity);
    }

    // Memeriksa apakah suatu angka termasuk bilangan prima
    private static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

        if (n <= 3) {
            return true;
        }

        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }

    // Mencari bilangan prima berikutnya untuk kapasitas baru
    private static int nextPrime(int min) {
        int candidate = (min % 2 == 0) ? min + 1 : min;

        while (!isPrime(candidate)) {
            candidate += 2;
        }

        return candidate;
    }

    // Memperbesar ukuran Hash Table ketika data sudah cukup banyak
    private static void rehash() {
        Entry[] oldBuckets = buckets;
        int newCapacity = nextPrime(capacity * 2);

        buckets = new Entry[newCapacity];
        capacity = newCapacity;

        for (Entry head : oldBuckets) {
            Entry current = head;

            while (current != null) {
                Entry nextNode = current.next;
                int newIndex = hash(current.sku);

                current.next = buckets[newIndex];
                buckets[newIndex] = current;

                current = nextNode;
            }
        }
    }

    // Menambah barang atau memperbarui data jika SKU sudah ada
    public static boolean put(String sku, String namaBarang, int kuantitas, String lokasiRak) {
        String key = normalizeSku(sku);
        int index = hash(key);

        Entry current = buckets[index];

        while (current != null) {
            if (current.sku.equals(key)) {
                current.namaBarang = namaBarang;
                current.kuantitas = kuantitas;
                current.lokasiRak = lokasiRak;
                return false;
            }

            current = current.next;
        }

        Entry newEntry = new Entry(key, namaBarang, kuantitas, lokasiRak);
        newEntry.next = buckets[index];
        buckets[index] = newEntry;

        size++;

        if ((double) size / capacity > LOAD_FACTOR_THRESHOLD) {
            rehash();
        }

        return true;
    }

    // Mencari barang berdasarkan SKU atau Barcode
    public static Entry get(String sku) {
        String key = normalizeSku(sku);
        int index = hash(key);

        Entry current = buckets[index];

        while (current != null) {
            if (current.sku.equals(key)) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    // Menghapus barang dari Hash Table
    public static Entry remove(String sku) {
        String key = normalizeSku(sku);
        int index = hash(key);

        Entry current = buckets[index];
        Entry prev = null;

        while (current != null) {
            if (current.sku.equals(key)) {

                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }

                current.next = null;
                size--;

                return current;
            }

            prev = current;
            current = current.next;
        }

        return null;
    }

    // Mengambil jumlah data yang tersimpan
    public static int getSize() {
        return size;
    }

    // Mengambil kapasitas Hash Table
    public static int getCapacity() {
        return capacity;
    }

    // Menampilkan isi Hash Table beserta informasi collision
    private static void displayTable() {
        double loadFactor = (double) size / capacity;
        int usedBuckets = 0;
        int collisions = 0;

        for (int i = 0; i < capacity; i++) {
            if (buckets[i] != null) {
                usedBuckets++;

                int chainLen = 0;
                Entry current = buckets[i];

                while (current != null) {
                    chainLen++;
                    current = current.next;
                }

                if (chainLen > 1) {
                    collisions += (chainLen - 1);
                }
            }
        }

        System.out.println("\n--- Data Hash Table Inventaris Gudang ---");
        System.out.printf(
                "Total Barang: %d | Kapasitas: %d | Bucket Terisi: %d | Collision: %d | Load Factor: %.2f%n",
                size, capacity, usedBuckets, collisions, loadFactor);

        for (int i = 0; i < capacity; i++) {
            System.out.printf("Bucket [%02d]: ", i);

            if (buckets[i] == null) {
                System.out.println("(kosong)");
            } else {
                Entry current = buckets[i];

                while (current != null) {
                    System.out.print(current);

                    if (current.next != null) {
                        System.out.print(" -> ");
                    }

                    current = current.next;
                }

                System.out.println(" -> null");
            }
        }
    }

    // Membaca input teks dan memastikan tidak kosong
    private static String bacaTeks(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = scanner.nextLine().trim();

            if (!teks.isEmpty()) {
                return teks;
            }

            System.out.println("Input tidak boleh kosong!");
        }
    }

    // Membaca jumlah stok dan memastikan nilainya tidak negatif
    private static int bacaKuantitas(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = scanner.nextLine().trim();

            try {
                int nilai = Integer.parseInt(teks);

                if (nilai >= 0) {
                    return nilai;
                }

                System.out.println("Jumlah stok tidak boleh negatif!");

            } catch (NumberFormatException e) {
                System.out.println("Masukkan jumlah stok berupa angka!");
            }
        }
    }

    // Menu untuk mengelola data barang
    public static void run(Scanner scanner) {
        boolean back = false;

        while (!back) {
            System.out.println("\nDATABASE STOK BARANG GUDANG");
            System.out.println("1. Tambah / Update Stok Barang");
            System.out.println("2. Cari Barang");
            System.out.println("3. Hapus Data Barang");
            System.out.println("4. Tampilkan Seluruh Hash Table");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();

            switch (input) {

                case "1": {
                    String sku = bacaTeks(scanner, "SKU / Barcode  : ");

                    Entry existing = get(sku);

                    if (existing != null) {
                        System.out.println("SKU sudah ada. Data barang akan diperbarui.");
                    }

                    String nama = bacaTeks(scanner, "Nama Barang    : ");
                    int kuantitas = bacaKuantitas(scanner, "Kuantitas Stok : ");
                    String rak = bacaTeks(scanner, "Lokasi Rak     : ");

                    boolean isNew = put(sku, nama, kuantitas, rak);

                    String normalizedKey = normalizeSku(sku);
                    int bucketIdx = hash(normalizedKey);

                    if (isNew) {
                        System.out.printf("Barang %s berhasil ditambahkan ke Bucket [%02d].%n",
                                normalizedKey, bucketIdx);
                    } else {
                        System.out.printf("Data barang %s berhasil diperbarui di Bucket [%02d].%n",
                                normalizedKey, bucketIdx);
                    }

                    break;
                }

                case "2": {
                    String sku = bacaTeks(scanner, "Masukkan SKU / Barcode: ");
                    String normalizedKey = normalizeSku(sku);

                    Entry found = get(normalizedKey);

                    if (found == null) {
                        System.out.println("Barang dengan SKU " + normalizedKey + " tidak ditemukan.");
                    } else {
                        int bucketIdx = hash(normalizedKey);

                        System.out.println("Barang ditemukan pada Bucket [" +
                                String.format("%02d", bucketIdx) + "]:");
                        System.out.println("SKU / Barcode : " + found.sku);
                        System.out.println("Nama Barang   : " + found.namaBarang);
                        System.out.println("Kuantitas     : " + found.kuantitas + " unit");
                        System.out.println("Lokasi Rak    : " + found.lokasiRak);
                    }

                    break;
                }

                case "3": {
                    String sku = bacaTeks(scanner, "Masukkan SKU / Barcode yang akan dihapus: ");
                    String normalizedKey = normalizeSku(sku);

                    Entry removed = remove(normalizedKey);

                    if (removed == null) {
                        System.out.println("Data SKU " + normalizedKey + " tidak ditemukan.");
                    } else {
                        System.out.println("Barang berhasil dihapus: " + removed);
                    }

                    break;
                }

                case "4":
                    displayTable();
                    break;

                case "0":
                    back = true;
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
