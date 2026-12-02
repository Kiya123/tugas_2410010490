# Aplikasi Desktop Ensiklopedia Hukum

Tugas PBO 2 — Muhammad Azkiya / 2410010490

Aplikasi desktop Java (NetBeans) yang terhubung ke database MySQL. Pengguna dapat membaca kitab undang-undang
beserta bab dan pasalnya, serta kamus istilah hukum, lalu mencari data lewat kolom Cari.
Data dapat ditambah, diubah, dan dihapus lewat menu Tambah Data.

## Jurnal referensi

Lambonan, G. A., Sengkey, R., & Najoan, X. B. N. (2019). Rancang Bangun Aplikasi Ensiklopedia Hukum Indonesia Berbasis Android. Jurnal Teknik Informatika, 14(3), 341-348.
https://ejournal.unsrat.ac.id/v3/index.php/informatika/article/view/27125
DOI: 10.35793/jti.v14i3.27125

## Database

Nama database: **`hukum_2410010490`** (MySQL)

| Tabel | Isi |
|---|---|
| `kitab` | daftar kitab undang-undang (`kitab_id`, `nama_kitab`) |
| `isi_kitab` | bab pada tiap kitab (`bab_id`, `nama_bab`, `ket_pasal`, `kitab_id`) |
| `isi_bab` | pasal pada tiap bab (`id`, `pasal`, `isi_pasal`, `bab_id`) |
| `kamus` | istilah hukum (`id`, `kata`, `definisi`) |

Relasi: `kitab` 1 - N `isi_kitab` 1 - N `isi_bab`. Kolom `id` pada `kamus` terisi otomatis oleh program
(nilai terbesar + 1), sedangkan `id` pada `isi_bab` diketik sendiri saat menambah data.

## Fitur

- **Dashboard** (`frame.Dashboard`): menu utama dengan 4 tab (Kitab, Isi Kitab(Bab), Isi Bab(Pasal), Kamus).
  Tiap tab menampilkan tabel dan kolom Cari. Teks panjang tidak terpotong (`TabelUtil`).
- **Tambah Data** (`frame.TambahData`): satu tab per tabel dengan tombol Simpan, Ubah, Hapus, dan Bersih.
  Klik satu baris tabel untuk menampilkan semua datanya di kolom isian. Tombol Kembali kembali ke Dashboard.
- Hapus kitab ikut menghapus bab dan pasalnya, hapus bab ikut menghapus pasalnya.

## Struktur proyek

| Folder / file | Keterangan |
|---|---|
| `src/crud/logicCrud.java` | koneksi dan semua method simpan, tampil, cari, ubah, hapus |
| `src/frame/Dashboard`, `TambahData` | tampilan utama dan tampilan kelola data |
| `src/frame/FormKitab`, `FormIsiKitab`, `FormIsiBab`, `FormKamus` | panel CRUD tiap tabel |
| `src/frame/TabelUtil.java` | pembantu tampilan tabel |
| `src/hukum_2410010490/Hukum_2410010490.java` | uji koneksi dan CRUD lewat konsol |

## Cara menjalankan

1. Jalankan MySQL dan buat database `hukum_2410010490` beserta keempat tabel di atas.
2. Pasang library MySQL Connector/J 5.x (`com.mysql.jdbc.Driver`) pada Libraries proyek.
3. Buka proyek di NetBeans, lalu jalankan `frame/Dashboard.java` (klik kanan, Run File).
