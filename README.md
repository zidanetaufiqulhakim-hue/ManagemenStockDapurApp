# Aplikasi Daftar Belanja dan Stok Dapur

Proyek semester menggunakan Java (NetBeans).

## Tentang Aplikasi

Aplikasi ini dibuat untuk mencatat stok dapur, membuat daftar belanja dari stok yang habis, dan melihat pengeluaran. Tujuannya supaya belanja sesuai kebutuhan dan saldo.

## Fitur

- Login dan logout
- Home (saldo, pengeluaran, tambah saldo)
- Input stok dapur
- Tabel stok (bisa edit stok dan harga)
- To-do list belanja (barang yang belum dibeli)
- Peringatan jika saldo tidak cukup

## Flowchart

![Flowchart aplikasi](flowchart.png)

## Cara Kerja

1. User login, lalu masuk ke Home.
2. User mengisi data stok di menu Input Stok.
3. Data tampil di Tabel Stok dan bisa diedit.
4. Stok yang habis otomatis masuk ke To-do belanja.
5. User mencentang barang yang sudah dibeli.
6. Jika saldo cukup, stok, saldo, dan pengeluaran diperbarui.
7. Jika saldo tidak cukup, muncul pesan "Saldo tidak cukup, kurangi daftar belanja."

## Tools

- Java Swing
- NetBeans
