# Sistem Barbershop/Salon

Aplikasi konsol berbasis Java untuk mengelola **booking, pelayanan, dan pembayaran** di barbershop/salon. Proyek ini dibuat untuk memenuhi UAS Praktikum Pemrograman Berbasis Objek (PBO) dan dirancang agar setiap konsep OOP terlihat jelas di dalam kodenya.

| | |
|---|---|
| Nama | [Muhamad Ghaftan Arif Purnomo] |
| NIM | [3125600026] |
| Kelas | [D4 It A] |

---

## Latar Belakang

Pencatatan manual di barbershop rawan bentrok jadwal (dua pelanggan memesan kapster yang sama pada jam yang sama) dan salah hitung harga saat ada diskon. Aplikasi ini mengotomatiskan prosesnya dengan validasi di setiap langkah.

## Fitur dan Alur Bisnis

Ada **3 alur bisnis utama**:

1. **Booking**: pelanggan memilih kapster, layanan, dan slot jadwal. Sistem menolak booking bila slot sudah terisi atau data tidak valid.
2. **Pelayanan**: status booking berjalan berurutan `MENUNGGU → DIKERJAKAN → SELESAI → LUNAS`. Perubahan di luar urutan ditolak.
3. **Pembayaran**: hitung total (harga layanan − diskon + biaya admin), pilih metode bayar (Tunai/QRIS/Transfer), lalu cetak struk.

Fitur pendukung: daftar kapster dan jadwal, daftar booking, daftar orang, dan rekap total pendapatan.

### Layanan dan Tarif

| Layanan | Harga akhir | Durasi |
|---|---|---|
| Potong Rambut | Rp35.000 | 30 menit |
| Cukur Jenggot/Kumis | Rp20.000 | 15 menit |
| Creambath | Rp70.000 (Rp60.000 + Rp10.000 pijat) | 45 menit |
| Pewarnaan Rambut | Rp150.000 (Rp100.000 + Rp50.000 bahan) | 90 menit |

### Aturan Diskon dan Biaya Admin

| Aturan | Keterangan |
|---|---|
| Diskon member | 10% |
| Diskon promo | Persentase bebas (0–100) yang diinput kasir, didahulukan dibanding diskon member |
| Tunai | Biaya admin Rp0, uang kurang ditolak, kelebihan menjadi kembalian |
| QRIS | Biaya admin Rp1.000, nominal harus pas |
| Transfer | Biaya admin Rp2.500, nominal tidak boleh kurang |

---

## UML Class Diagram

![UML Class Diagram](docs/UML_Class_Diagram_Barbershop.png)

---

## Struktur Proyek

```
barbershop/
├── src/
│   ├── app/          Main (menu konsol)
│   ├── contract/     DapatDibayar, DapatDijadwalkan            (interface)
│   ├── model/        Orang (abstract), Pelanggan, Kapster, Admin,
│   │                 Booking, Jadwal, StatusBooking
│   ├── layanan/      Layanan (abstract), PotongRambut, Cukur,
│   │                 Creambath, Pewarnaan, LayananFactory
│   ├── diskon/       DiskonStrategy, TanpaDiskon,
│   │                 DiskonMember, DiskonPromo
│   ├── pembayaran/   Pembayaran (abstract), Tunai, QRIS, Transfer, Struk
│   └── service/      SalonService
└── docs/             UML Class Diagram dan laporan
```

---

## Penerapan Konsep OOP

| Konsep | Penerapan | Lokasi |
|---|---|---|
| **Encapsulation** | Semua atribut `private`, akses lewat getter/setter dengan validasi (harga tidak boleh negatif, nama tidak boleh kosong, persen diskon 0–100) | Seluruh class |
| **Inheritance** | `Orang` → `Pelanggan`, `Kapster`, `Admin`; `Layanan` → 4 jenis layanan; `Pembayaran` → `Tunai`, `QRIS`, `Transfer` | `model`, `layanan`, `pembayaran` |
| **Abstract class** | `Orang`, `Layanan`, `Pembayaran` | `model`, `layanan`, `pembayaran` |
| **Interface** | `DapatDibayar`, `DapatDijadwalkan`, `DiskonStrategy` | `contract`, `diskon` |
| **Polymorphism (dynamic dispatch)** | `Layanan.hitungHarga()`, `Pembayaran.bayar()`, `Orang.getPeran()` menghasilkan perilaku berbeda sesuai objek aslinya | `Main`, `SalonService` |
| **Collection** | `ArrayList` dan `HashMap` untuk kapster, booking, pelanggan, dan pembayaran | `SalonService` |

### Relasi Antarclass

| Relasi | Contoh |
|---|---|
| Inheritance | `Orang` → `Pelanggan` |
| Realization | `Pembayaran` mengimplementasikan `DapatDibayar` |
| Association | `Booking` menyimpan `Pelanggan`, `Kapster`, `Layanan`, `Jadwal` |
| Aggregation | `SalonService` memegang kumpulan `Booking`, `Kapster`, `Pelanggan`, `Pembayaran` |
| Composition | `Pembayaran` membuat dan memiliki `Struk` |
| Dependency | `SalonService` memakai `LayananFactory` |

### Design Pattern

- **Strategy** (`DiskonStrategy`): cara menghitung diskon bisa diganti tanpa mengubah `Pembayaran`.
- **Factory** (`LayananFactory`): pembuatan objek layanan dipusatkan di satu tempat, sehingga menambah layanan baru cukup menambah satu class dan satu baris di factory.

---

## Cara Menjalankan

Prasyarat: **JDK 11 atau lebih baru** (cek dengan `javac -version`).

Dari folder utama proyek (yang berisi folder `src`):

```bash
mkdir out
javac -d out -sourcepath src src/app/Main.java
java -cp out app.Main
```

Perintah di atas berjalan di PowerShell, CMD, maupun terminal Linux/Mac. Folder `out` boleh dihapus kapan saja karena hanya berisi hasil compile.

### Data Awal

| Jenis | ID | Keterangan |
|---|---|---|
| Pelanggan | `P01` | Andi (member) |
| Pelanggan | `P02` | Rina (non-member) |
| Kapster | `K01` | Budi (Potong & Cukur) |
| Kapster | `K02` | Sinta (Creambath & Warna) |

Tiap kapster punya 3 slot jadwal hari Senin: 09:00, 10:00, 11:00. Kode layanan yang bisa diketik: `potong`, `cukur`, `creambath`, `warna`.

### Contoh Penggunaan

Skenario lengkap (pelanggan member, Creambath, QRIS):

```
2  → Buat booking: P01, K01, creambath, jadwal 0
3  → Mulai layanan: BK001
4  → Selesai layanan: BK001
5  → Bayar: BK001, promo 0, metode qris, nominal 64000
8  → Total pendapatan
```

Keluaran struk:

```
========== STRUK ==========
Booking   : BK001
Pelanggan : Andi
Kapster   : Budi
Layanan   : Creambath
Subtotal  : Rp70,000
Diskon    : -Rp7,000 (Diskon Member 10%)
Biaya Adm : Rp1,000
TOTAL     : Rp64,000
Metode    : QRIS
===========================
```

---

## Pengujian

Pengujian black-box dilakukan terhadap 16 skenario dan seluruhnya sesuai harapan. Beberapa contohnya:

| Skenario | Hasil |
|---|---|
| Booking pada slot yang sudah terisi | Ditolak: "Jadwal sudah terisi" |
| Bayar sebelum layanan selesai | Ditolak: "Layanan belum selesai, belum bisa dibayar" |
| Selesaikan layanan yang belum dimulai | Ditolak: "Booking belum DIKERJAKAN" |
| QRIS dengan nominal tidak pas | Ditolak: "Nominal tidak sesuai." |
| Tunai lebih dari total | Kembalian dihitung, struk tercetak |
| Transfer dengan promo 20% (Potong Rambut) | Total Rp30.500 (35.000 − 7.000 + 2.500) |

Tabel lengkap ada di laporan (Bab V).

---

## Cara Mengembangkan

| Mau menambah | Buat class baru | Daftarkan di |
|---|---|---|
| Layanan baru (misal Facial) | `Facial extends Layanan` | `LayananFactory.buat()` |
| Metode bayar baru (misal OVO) | `OVO extends Pembayaran` | `SalonService.buatPembayaran()` |
| Diskon baru | class yang `implements DiskonStrategy` | `SalonService.pilihDiskon()` |

## Keterbatasan dan Rencana Pengembangan

- Data disimpan di memori sehingga hilang saat program ditutup (rencana: simpan ke file atau database).
- Jadwal masih berupa teks hari dan jam (rencana: `LocalDate` dan `LocalTime`).
- Method pembatalan booking (`Booking.batal()`) sudah ada tetapi belum dipasang di menu.
- Belum ada menu untuk menambah pelanggan atau kapster baru.
- Rencana lain: laporan pendapatan harian dan antarmuka grafis (GUI).
