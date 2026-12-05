import java.util.Scanner;
import java.util.ArrayList;

// Melakukan pencarian nomor resi / ID paket pada manifest pengiriman yang telah terurut
// dalam kompleksitas logaritmis O(log n).
// Implementasi manual Binary Search (jangan gunakan Arrays.binarySearch).
// JANGAN ubah nama class `TrackingBinarySearch` dan signature `public static void run(Scanner scanner)`.
public class TrackingBinarySearch {
    static class Paket {
        String nomorResi;
        String status;

        Paket (String nomorResi, String status) {
            this.nomorResi = nomorResi;
            this.status = status;
        }
    }
    private static ArrayList <Paket> manifestPaket = new ArrayList <> ();
    
    private static void cariResiBinarySearch (String targetResi) {
        int low = 0;
        int high = manifestPaket.size() - 1;
        int langkah = 0;

        while (low <= high) {
            langkah ++;
            int mid = low + (high - low) / 2;
            Paket paketTengah = manifestPaket.get (mid);

            int hasilBanding = paketTengah.nomorResi.compareToIgnoreCase (targetResi);

            if (hasilBanding == 0) {
                System.out.println ("------- Paket Ditemukan! -------");
                System.out.println ("   Nomor Resi      : " + paketTengah.nomorResi);
                System.out.println ("   Status Paket    : " + paketTengah.status);
                System.out.println ("   Jumlah Langkah  : " + langkah + " langkah");
                return;
            }else if (hasilBanding <  0) {
                low = mid + 1;
            }else {
                high = mid - 1;
            }
        }
        System.out.println ("   [-] NOMOR RESI '#" + targetResi + "' tidak ditemukan di dalam manifest.");
        System.out.println ("       Jumlah langkah  :   " + langkah + " langkah.");
    }
    private static void tambahPaketTerurut (String resiBaru, String statusBaru) {
        int indeksSisip = 0;

        while (indeksSisip < manifestPaket.size()) {
            int hasilBanding = manifestPaket.get (indeksSisip).nomorResi.compareToIgnoreCase (resiBaru);
            if (hasilBanding == 0){
                System.out.println ("   [!] Gagal !");
                System.out.println ("   Nomor Resi '#" + resiBaru + " sudah terdaftar!");
                return;
            }else if (hasilBanding > 0) {
                break;
            }
            indeksSisip++;  
        }
        manifestPaket.add (indeksSisip, new Paket (resiBaru.toUpperCase(), statusBaru));
        System.out.println ("   [+] Data resi berhasil ditambahkan dengan posisi terurut di indeks ke-" + indeksSisip +".");
    }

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
                    System.out.println ();
                    System.out.println ("============================================================");
                    System.out.println ("         Data Resi Terurut " + manifestPaket.size() + " paket.");
                    if (manifestPaket.isEmpty()) {
                        System.out.println ("------ Manifest pengiriman masih kosong ------");
                    }else {
                        for (int i = 0; i < manifestPaket.size(); i++){
                            Paket p = manifestPaket.get(i);
                            System.out.printf ("%d. [%s] - %s%n", (i + 1), p.nomorResi, p.status);
                        }
                   }
                   break;
                case "2":
                    System.out.println ();
                    System.out.println ("============================================================");
                    if (manifestPaket.isEmpty()) {
                        System.out.println ("   [!] Manifest kosong, tidak ada data yang bisa dicari.");
                        break;
                    }
                    System.out.print ("Masukkan Nomor Resi / ID Paket   : ");
                    String target = scanner.nextLine().trim();
                    if (target.isEmpty()) {
                        System.out.println ("   [!] Nomor Resi tidak boleh kosong.");
                    }else {
                        cariResiBinarySearch (target);
                    }
                    break;
                case "3":
                    System.out.println ();
                    System.out.println ("============================================================");
                    System.out.print ("Masukkan Nomor Resi Baru (Contoh : RESI009)  : ");
                    String resiBaru = scanner.nextLine().trim();
                    System.out.print ("Masukkan Status Paket                        : ");
                    String statusBaru = scanner.nextLine().trim();

                    if (resiBaru.isEmpty() || statusBaru.isEmpty()) {
                        System.out.println ("   [!] Nomor resi dan status paket wajib diisi!");
                    }else {
                        tambahPaketTerurut (resiBaru, statusBaru);
                    }
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println ();
                    System.out.println ("============================================================");
                    System.out.println ("[!] Pilihan tidak valid.");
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