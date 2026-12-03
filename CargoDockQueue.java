import java.util.Scanner;

// Mengelola antrian truk kargo yang tiba di loading dock gudang secara adil.
// Implementasi manual menggunakan Singly Linked List (front & rear pointer).
public class CargoDockQueue {

    // Node yang merepresentasikan satu truk kargo dalam antrian.
    private static class TruckNode {
        int queueNumber;
        String plateNumber;
        String cargoType;
        String driverName;
        TruckNode next;

        TruckNode(int queueNumber, String plateNumber, String cargoType, String driverName) {
            this.queueNumber = queueNumber;
            this.plateNumber = plateNumber;
            this.cargoType = cargoType;
            this.driverName = driverName;
        }
    }

    private static TruckNode front = null;
    private static TruckNode rear = null;
    private static int size = 0;
    private static int nextQueueNumber = 1;

    static {
        // Data awal contoh agar antrian bisa langsung dilihat saat demo
        enqueue("B 9012 TX", "Elektronik", "Budi");
        enqueue("D 4421 KRG", "Bahan Pangan", "Andi");
    }

    // Menambahkan truk baru ke belakang antrian
    public static void enqueue(String plateNumber, String cargoType, String driverName) {
        TruckNode newNode = new TruckNode(nextQueueNumber++, plateNumber, cargoType, driverName);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // Memproses & mengeluarkan truk paling depan dari antrian
    public static TruckNode dequeue() {
        if (isEmpty()) {
            return null;
        }
        TruckNode served = front;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        served.next = null;
        size--;
        return served;
    }

    // Melihat truk paling depan tanpa mengeluarkannya dari antrian
    public static TruckNode peek() {
        return front;
    }

    public static boolean isEmpty() {
        return front == null;
    }

    public static int getSize() {
        return size;
    }

    private static void displayQueue() {
        if (isEmpty()) {
            System.out.println("\n[Info] Loading dock kosong. Belum ada truk yang mengantri.");
            return;
        }
        System.out.println("\n--- Daftar Antrian Truk Loading Dock (" + size + " truk) ---");
        TruckNode current = front;
        int pos = 1;
        while (current != null) {
            System.out.printf("%d. [Antrian #%03d] Plat: %-12s | Muatan: %-15s | Supir: %s%n",
                    pos++, current.queueNumber, current.plateNumber, current.cargoType, current.driverName);
            current = current.next;
        }
    }

    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nANTRIAN TRUK LOADING DOCK");
            System.out.println("1. Tambah Truk Masuk Antrian");
            System.out.println("2. Proses Bongkar Truk Terdepan");
            System.out.println("3. Lihat Truk Terdepan");
            System.out.println("4. Tampilkan Semua Antrian");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    System.out.print("Nomor Plat Truk : ");
                    String plate = scanner.nextLine().trim();
                    System.out.print("Jenis Muatan    : ");
                    String cargo = scanner.nextLine().trim();
                    System.out.print("Nama Supir      : ");
                    String driver = scanner.nextLine().trim();

                    if (plate.isEmpty() || cargo.isEmpty() || driver.isEmpty()) {
                        System.out.println("[!] Semua data truk wajib diisi.");
                    } else {
                        enqueue(plate, cargo, driver);
                        System.out.println("[OK] Truk " + plate + " masuk antrian (#" + (nextQueueNumber - 1) + ").");
                    }
                    break;
                case "2":
                    TruckNode served = dequeue();
                    if (served == null) {
                        System.out.println("[!] Antrian kosong, tidak ada truk untuk diproses.");
                    } else {
                        System.out.printf("[OK] Memproses bongkar muat Truk #%03d (%s - %s, Supir: %s).%n",
                                served.queueNumber, served.plateNumber, served.cargoType, served.driverName);
                    }
                    break;
                case "3":
                    TruckNode nextTruck = peek();
                    if (nextTruck == null) {
                        System.out.println("[Info] Antrian kosong.");
                    } else {
                        System.out.printf("[Info] Truk berikutnya: #%03d | Plat: %s | Muatan: %s | Supir: %s%n",
                                nextTruck.queueNumber, nextTruck.plateNumber, nextTruck.cargoType, nextTruck.driverName);
                    }
                    break;
                case "4":
                    displayQueue();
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
