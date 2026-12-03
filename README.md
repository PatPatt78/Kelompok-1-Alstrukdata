# Kelompok 1 — Sistem Logistik & Gudang Pintar (Smart Warehouse & Logistics Management)

Aplikasi console berbasis Java untuk mengelola alur distribusi logistik, antrian truk di loading dock, penyimpanan kontainer gudang, pencarian stok inventaris, katalog barang, pengurutan & pelacakan manifest pengiriman, serta optimasi rute antar-cabang.

## Daftar Fitur & Pembagian Tugas (7 Modul)

| No | Algoritma / Struktur Data | Nama File | Deskripsi Singkat | Penanggung Jawab |
|----|---------------------------|-----------|-------------------|------------------|
| 1 | **Queue (FIFO)** | `CargoDockQueue.java` | Antrian truk kargo di loading dock | Ketua (Leader) |
| 2 | **Stack (LIFO)** | `WarehouseStack.java` | Tumpukan kontainer/barang di gudang utama | Anggota 2 |
| 3 | **Hash Table** | `InventoryHashTable.java` | Database stok barang (SKU/Barcode -> rak & jumlah) dalam O(1) | Anggota 3 |
| 4 | **Binary Search Tree (BST)** | `CatalogBST.java` | Hirarki katalog barang (harga/bobot) & in-order traversal | Anggota 4 |
| 5 | **Quick Sort / Shell Sort** | `ManifestSort.java` | Pengurutan manifest pengiriman (deadline / Express-Reguler) | Anggota 5 |
| 6 | **Binary Search** | `TrackingBinarySearch.java` | Pencarian nomor resi / ID paket pada manifest terurut | Anggota 6 |
| 7 | **Graph (MST & BFS/DFS)** | `BranchRouteGraph.java` | Rute distribusi antar-cabang (MST Prim/Kruskal) & cek jalur (BFS/DFS) | Anggota 7 |

## Cara Menjalankan Program

Pastikan JDK sudah terpasang, lalu jalankan di folder project:

```bash
javac *.java
java Main
```

Untuk menguji fitur masing-masing secara mandiri sebelum digabungkan, setiap file template juga menyediakan `main` sendiri:

```bash
javac NamaFile.java
java NamaFile
```

## Aturan Upload ke GitHub (Untuk Anggota Kelompok)

1. **Hanya edit dan upload file `.java` milik sendiri.** Jangan mengubah `Main.java` atau file milik anggota lain.
2. **Jangan ubah nama `class` dan signature method `public static void run(Scanner scanner)`** agar tetap bisa dipanggil oleh `Main.java`.
3. **Upload lewat GitHub Web:** Buka repo ini → klik **Add file** → **Upload files** → drag file `.java` milikmu → tulis pesan commit (contoh: `Add fitur Stack gudang`) → klik **Commit changes**.
4. Jangan upload file `.class` hasil kompilasi.
