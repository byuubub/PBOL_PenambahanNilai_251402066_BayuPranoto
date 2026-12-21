# PBOL_PenambahanNilai_251402066_BayuPranoto

Repositori tugas **Praktikum Pemrograman Berorientasi Objek Lanjutan (PBOL) — Pertemuan Penambahan Nilai**.

## Identitas Mahasiswa
- **Nama**: Bayu Pranoto
- **NIM**: 251402066
- **Repository**: `PBOL_PenambahanNilai_251402066_BayuPranoto`

## Daftar Program & Fitur Tambahan (Improvisasi)

### 1. `Soal1.java` — Warung Kopi Bu Sari
**Objektif Utama:**
- Input jumlah kopi (`Rp5.000`) dan teh (`Rp3.000`) menggunakan `Scanner`.
- Perhitungan total harga, diskon 10% untuk belanja minimal `Rp50.000` (`if-else`), serta total bayar.

**Improvisasi / Nilai Tambah:**
- Header daftar harga menu dan info promo.
- Validasi input anti-crash (menolak huruf, simbol, dan angka negatif).
- Format mata uang Rupiah yang rapi (`Rp52.000`, `Rp5.200`, `Rp46.800`).
- Rincian struk per item + tips kekurangan belanja untuk mencapai promo diskon 10%.
- Simulasi pembayaran tunai & perhitungan uang kembalian (dengan validasi uang kurang).
- Transaksi berulang (`y/n`) beserta **Rekap Penjualan Harian** (total transaksi, gelas terjual, total diskon, dan omzet bersih).

### 2. `Soal2.java` — Nilai Kuis Andi
**Objektif Utama:**
- Menyimpan nilai kuis Andi (`70, 85, 90, 60, 75`) dalam array.
- Perulangan `for` untuk menjumlahkan nilai, mencari rata-rata, nilai tertinggi, dan nilai terendah.
- Penentuan status kelulusan (`Lulus` jika rata-rata minimal `70`, selain itu `Remedial`).

**Improvisasi / Nilai Tambah:**
- Tabel rincian tiap kuis lengkap dengan predikat huruf (`A`–`E`), status ketuntasan per kuis, dan **grafik batang ASCII**.
- Identifikasi nomor kuis untuk nilai tertinggi dan terendah, rentang nilai, total nilai, serta rekomendasi tindak lanjut belajar (termasuk hitung kekurangan poin jika remedial).
- Menu interaktif lanjutan: input analisis nilai mahasiswa baru secara manual (tervalidasi `0–100`) dan **simulasi perbaikan nilai kuis terendah Andi** tanpa mengubah data asli.

### 3. `Soal3.java` — Parkir Kampus
**Objektif Utama:**
- Method `hitungBiaya(int jam)` dengan aturan tarif jam pertama `Rp3.000`, jam berikutnya `Rp2.000`, dan batas maksimal `Rp15.000`/hari.
- Pemanggilan method berulang di `main` untuk 3 motor (1 jam, 4 jam, dan 10 jam) serta perhitungan total pendapatan.

**Improvisasi / Nilai Tambah:**
- Format mata uang Rupiah rapi + indikator penghematan ketika kendaraan menyentuh batas tarif maksimal harian.
- Menu interaktif sistem parkir Pak Joko:
  1. Catat transaksi parkir motor baru (input plat nomor & durasi tervalidasi `1–24` jam) lengkap dengan **cetak karcis parkir**.
  2. Rekap seluruh motor tercatat, total pendapatan terkini, total durasi, dan rata-rata biaya.
  3. Tabel simulasi tarif parkir (`1–12` jam) yang memanggil ulang `hitungBiaya(int jam)`.

## Cara Menjalankan Program

Pastikan JDK (Java 11 atau lebih baru) sudah terpasang, lalu jalankan perintah berikut dari direktori utama repositori:

```bash
# Soal 1 - Warung Kopi Bu Sari
javac Soal1.java
java Soal1

# Soal 2 - Nilai Kuis Andi
javac Soal2.java
java Soal2

# Soal 3 - Parkir Kampus
javac Soal3.java
java Soal3
```

## Catatan Kepatuhan Aturan
- Seluruh program berada dalam file terpisah (`Soal1.java`, `Soal2.java`, `Soal3.java`) di dalam satu repositori.
- Setiap baris kode telah dilengkapi komentar logika di atasnya yang menjelaskan alasan/tujuan baris tersebut ditulis.
