# KELOMPOK 1 — SISTEM LOGISTIK & GUDANG PINTAR
### *Smart Warehouse & Logistics Management Engine (Java CLI)*

> **Dari gerbang loading dock hingga pelacakan resi berkecepatan logaritmis — setiap truk, setiap kontainer, setiap SKU, dan setiap pengiriman dikendalikan oleh struktur data yang dibangun dari nol.**

Aplikasi console berbasis Java  yang menyatukan **6 struktur data & algoritma fundamental** dalam satu pusat kendali operasional gudang dan distribusi logistik.

---

## Tim & Pembagian Modul

| No | File | Struktur Data / Algoritma | Peran dalam Sistem | Penanggung Jawab |
|----|------|---------------------------|--------------------|------------------|
| 1 | [`CargoDockQueue.java`](CargoDockQueue.java) | **Queue (FIFO)** | Mengatur antrian truk kargo yang tiba di loading dock secara adil | **Damar** |
| 2 | [`WarehouseStack.java`](WarehouseStack.java) | **Stack (LIFO)** | Mengelola tumpukan kontainer & barang vertikal di gudang utama | **Halim** |
| 3 | [`InventoryHashTable.java`](InventoryHashTable.java) | **Hash Table** | Database stok barang berbasis SKU / barcode dengan akses instan *O(1)* | **Yonan** |
| 4 | [`CatalogBST.java`](CatalogBST.java) | **Binary Search Tree** | Menata hirarki katalog barang berdasarkan harga/bobot & traversal terurut | **Indah** |
| 5 | [`ManifestQuickSort.java`](ManifestQuickSort.java) | **Quick Sort** | Mengurutkan manifest pengiriman berdasarkan prioritas Express/Reguler & deadline | **Intan** |
| 6 | [`TrackingBinarySearch.java`](TrackingBinarySearch.java) | **Binary Search** | Melacak nomor resi / ID paket pada manifest terurut dalam *O(log n)* | **Fathur** |
| 7 | [`Main.java`](Main.java) | **Main Controller** | Pusat kendali terpadu & antarmuka utama yang menghubungkan seluruh modul | **Akhdan** |

---

## Cara Menjalankan Program

Pastikan **Java Development Kit (JDK)** sudah terpasang di sistem Anda, lalu kompilasi dan jalankan seluruh modul melalui terminal:

```bash
javac *.java
java Main
```

Ingin menguji satu modul secara terpisah? Setiap file fitur juga dilengkapi `main` sendiri untuk pengujian mandiri:

```bash
javac NamaFile.java
java NamaFile
```
