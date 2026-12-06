# Kelompok 1 — Sistem Logistik & Gudang Pintar (Smart Warehouse & Logistics Management)

Aplikasi console berbasis Java untuk mengelola alur distribusi logistik, antrian truk di loading dock, penyimpanan kontainer gudang, pencarian stok inventaris, katalog barang, pengurutan & pelacakan manifest pengiriman, serta optimasi rute antar-cabang.

## Daftar Fitur & Pembagian Tugas (7 Modul)

| No | Algoritma / Struktur Data | Nama File | Deskripsi Singkat | Penanggung Jawab |
|----|---------------------------|-----------|-------------------|------------------|
| 1 | **Queue (FIFO)** | `CargoDockQueue.java` | Antrian truk kargo di loading dock | Akhdan |
| 2 | **Stack (LIFO)** | `WarehouseStack.java` | Tumpukan kontainer/barang di gudang utama | Halim |
| 3 | **Hash Table** | `InventoryHashTable.java` | Database stok barang | Yonan |
| 4 | **Binary Search Tree (BST)** | `CatalogBST.java` | Hirarki katalog barang (harga/bobot) & in-order traversal | Indah |
| 5 | **Quick Sort** | `ManifestQuickSort.java` | Pengurutan manifest pengiriman (deadline / Express-Reguler) | Intan |
| 6 | **Binary Search** | `TrackingBinarySearch.java` | Pencarian nomor resi / ID paket pada manifest terurut | Fathur |
| 7 | **Graph (MST & BFS/DFS)** | `BranchRouteGraph.java` | Rute distribusi antar-cabang (MST Prim/Kruskal) & cek jalur (BFS/DFS) | Damar |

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