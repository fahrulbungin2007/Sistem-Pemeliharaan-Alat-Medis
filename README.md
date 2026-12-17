# Sistem Pengelolaan Riwayat Pemeliharaan Peralatan Medis

Aplikasi berbasis Java Swing untuk mengelola antrean permintaan pemeliharaan dan mencatat riwayat pemeliharaan peralatan medis.

## Deskripsi Proyek

Proyek ini dibuat untuk memenuhi tugas akhir mata kuliah Struktur Data. Aplikasi membantu pengguna mencatat data kerusakan alat medis, memasukkannya ke dalam antrean, memproses permintaan berdasarkan urutan masuk, serta menyimpan riwayat pemeliharaan.

## Teknologi yang Digunakan

- Java
- Java Swing
- NetBeans IDE

## Struktur Data

Aplikasi ini menerapkan dua struktur data utama:

1. **Queue (FIFO)**  
   Digunakan untuk mengelola antrean permintaan pemeliharaan. Data yang pertama masuk akan diproses terlebih dahulu.

2. **Singly Linked List**  
   Digunakan untuk menyimpan dan mengelola riwayat pemeliharaan alat medis.

## Fitur Aplikasi

- Menambahkan permintaan pemeliharaan alat medis.
- Menampilkan daftar antrean.
- Memproses antrean berdasarkan prinsip FIFO.
- Membuat ID pemeliharaan secara otomatis.
- Mengisi tanggal pemeliharaan secara otomatis.
- Menampilkan seluruh riwayat pemeliharaan.
- Mencari data berdasarkan kode atau nama alat.
- Mengubah data riwayat pemeliharaan.
- Menghapus data riwayat pemeliharaan.

## Struktur File

- `MainFrame.java` - Tampilan utama dan pengelolaan interaksi aplikasi.
- `MainFrame.form` - Form desain GUI NetBeans.
- `MaintenanceRecord.java` - Class untuk menyimpan data pemeliharaan.
- `Node.java` - Node untuk struktur data linked list dan queue.
- `QueueFIFO.java` - Implementasi struktur data Queue.
- `SinglyLinkedList.java` - Implementasi struktur data Singly Linked List.

## Cara Menjalankan

1. Buka proyek menggunakan NetBeans IDE.
2. Pastikan Java Development Kit (JDK) sudah terpasang.
3. Buka file proyek melalui NetBeans.
4. Jalankan aplikasi melalui class `MainFrame`.

## Batasan Sistem

- Data disimpan sementara di memori selama aplikasi berjalan.
- Data akan hilang ketika aplikasi ditutup.
- Belum menggunakan database.
- ID pemeliharaan dibuat otomatis ketika antrean diproses.

## Pengembang

Proyek ini dikembangkan secara individu untuk memenuhi tugas akhir mata kuliah Struktur Data.
