# 06 - Rencana dan Prompt Penyempurnaan UI/UX QuranKu (Putih Murni dan Hijau Zamrud)

Dokumen ini berisi hasil audit teknis serta rencana dan prompt penyempurnaan antarmuka **QuranKu v1.4.0** bergaya **Putih Murni dan Hijau Zamrud Korporasi** menggunakan prinsip sistem desain **Hallmark** (anti-AI-slop, bersih, tegas, dan berstandar produk profesional).

---

## A. Hasil Audit Masalah dan Bug Sebelum Perbaikan

### 1. Masalah Visual dan Warna
- Latar belakang sebelumnya menggunakan krem/kuning pucat (`#FAF7F0` dan `#FFFBF0`) serta wadah sekunder cokelat muda (`#F6EFE0`) sehingga terkesan kusam dan tidak putih bersih.
- Aksen emas (`#B8892E`) digunakan terlalu luas pada kartu status, tab chip, penanda teks, dan tombol sehingga identitas hijau zamrud menjadi terbelah.
- Pola teks generik ("template tells"): penggunaan titik tengah berantai (`A · B · C`), panah menempel pada teks tombol, huruf kapital penuh dengan spasi lebar (*tracked uppercase eyebrows*) seperti `AYAT HARI INI` / `TERAKHIR BACA`, serta awalan spasi ganda (`"  Teks"`) di dalam tombol yang membuat baris kedua tergeser saat membungkus.
- Baris pintasan Beranda menyembunyikan mayoritas fitur dalam guliran horizontal terpotong dan menempatkan kotak berbingkai di dalam kartu lain (*card inside a card*).
- Pada Kompas Kiblat, segitiga penanda arah Utara di aset piringan bertabrakan dengan huruf `"U"`.

### 2. Bug Fungsional yang Ditemukan dan Diperbaiki
1. **Salah posisi gulir ayat tujuan (`TampilanMushaf.kt`)**: indeks awal daftar adalah banner Surah (indeks 0), tetapi pemanggilan `scrollToItem(indeks)` tidak menambahkan `+ 1`, sehingga membuka ayat dari Beranda, Pencarian, atau Bookmark selalu meleset satu ayat ke atas.
2. **Pencatatan posisi baca bergeser (`TampilanMushaf.kt`)**: `firstVisibleItemIndex` langsung diindeks ke daftar ayat tanpa mengompensasi banner surah, dan posisi gulir tidak direset saat menekan tombol Surah Sebelumnya/Berikutnya.
3. **Tombol kembali perangkat tidak bertingkat**: di dalam pembaca ayat Mushaf, Kajian Tematik, dan Penjelajah Topik, menekan tombol kembali perangkat langsung keluar ke Beranda, tidak kembali ke daftar surah atau tingkat sebelumnya.
4. **Navigasi sub-layar keluar sinkronisasi (`GrafNavigasi.kt`)**: membuka `Sholat & Kiblat` dari tab `Saya` lalu menekan kembali membuat isi layar berpindah ke Beranda sementara tab `Saya` masih aktif di bilah navigasi bawah.
5. **Kata kunci pencarian bawaan tertinggal (`ModelTampilanPencarian.kt`)**: kolom pencarian langsung terisi `"Sabar"` saat baru dibuka dan belum menampilkan pesan keadaan kosong apabila tidak ada hasil.
6. **Kompas Kiblat melompat pada sudut 359 ke 0 derajat (`TampilanNusantara.kt`)**: animasi `animateFloatAsState` langsung memutar kompas berlawanan arah 358 derajat saat melewati utara.
7. **Koordinat kota tidak ikut berubah (`ModelTampilanNusantara.kt`)**: memilih kota selain Jakarta tanpa GPS membuat jadwal sholat berubah tetapi sudut kiblat dan jarak Makkah tetap di koordinat Jakarta.
8. **Izin notifikasi Android 13+ belum diminta (`TampilanNusantara.kt`, `TampilanPengaturan.kt`)**: mengaktifkan pengingat azan atau ayat harian belum memicu permintaan izin `POST_NOTIFICATIONS`.
9. **ID notifikasi azan berisiko negatif (`PenerimaAzan.kt`)**: pemakaian `hashCode() % 1000` tanpa `abs()` berpotensi menghasilkan ID negatif.
10. **Umpan balik audio luring (`ModelTampilanAudio.kt`)**: belum menangani kondisi *buffering* dan kesalahan jaringan saat perangkat luring.
11. **Inkonsistensi jumlah qari dan typo metadata surah**: catatan menyebutkan 4 qari padahal tersedia 5 qari, serta penulisan aksen grave (`` ` ``) dan salah ketik di `surah_info.json`.

---

## B. Rencana Penyempurnaan UI/UX (Arsitektur Desain)

1. **Palet Putih Murni dan Hijau Zamrud**:
   - Kanvas utama terang memakai **Putih Murni (`#FFFFFF`)** pada latar belakang dan permukaan kartu.
   - Permukaan struktural lembut memakai **Putih Hijau Muda / Mint Halus (`#F3F8F5`)** dan **Wadah Mint (`#E6F4EE`)** dengan garis tepi abu-hijau halus (`#DCE7E2`) menggantikan nuansa krem.
   - Warna utama memakai **Hijau Zamrud Korporasi (`#0A6B4E`)**, **Hijau Zamrud Dalam (`#054734`)**, dan **Hijau Daun Segar (`#158965`)**. Emas sakral (`#C4922B`) dibatasi hanya untuk aksen jarum kiblat, lencana Ka'bah, dan bingkai nomor ayat.
2. **Hierarki Antarmuka Standar Hallmark**:
   - Mengganti label kapital melacak (*tracked uppercase*) dengan *Title/Sentence Case* yang bersih.
   - Menghapus rantai tanda titik tengah (`·`) dan tanda panah menempel (`→`), diganti pemisahan baris, jarak terukur, serta badge/tag terstruktur.
   - Menggunakan angka tabular (`fontFeatureSettings = "tnum"`) untuk seluruh jam sholat, jarak kilometer, sudut kiblat, serta penghitung tasbih.
   - Menghilangkan spasi manual (`"  "`) di dalam label ikon tombol agar perataan selalu simetris.
3. **Tata Letak Beranda dan Fitur Lengkap**:
   - Menampilkan **Grid 4 kolom x 2 baris** beraturan dengan ukuran seragam di Beranda agar seluruh fitur unggulan langsung terlihat tanpa guliran yang terpotong.
   - Menyempurnakan kompas kiblat delapan penjuru agar penanda Utara, skala 5 derajat, lencana Ka'bah, dan jarum emas bebas tumpang tindih serta bebas putaran balik di 0 derajat.
   - Merombak layar **Tentang Kami** secara menyeluruh dengan narasi resmi, visi misi, profil pengembang, transparansi izin, sumber data terbuka, serta pengelompokan **Tag Informasi** (*FlowRow*) yang rapi.

---

## C. Prompt Desain Sistem (Acuan Standar)

```text
Rombak antarmuka aplikasi Android QuranKu (Jetpack Compose Material 3) menggunakan prinsip Hallmark anti-AI-slop menjadi tampilan bersih sekelas aplikasi korporasi modern:
1. Terapkan latar Putih Murni (#FFFFFF) dan wadah struktural Putih Mint (#F3F8F5 / #E6F4EE) berpadu Hijau Zamrud utama (#0A6B4E) dan Hijau Hutan Dalam (#054734); singkirkan warna krem kekuningan.
2. Hilangkan label uppercase melacak (eyebrow), rantai pemisah titik tengah berlebihan, kartu di dalam kartu yang seragam kaku, serta awalan spasi di tombol.
3. Gunakan angka tabular (tnum) pada waktu sholat, sudut derajat, jarak kilometer, dan penghitung ibadah.
4. Sajikan fitur utama Beranda dalam grid 4 kolom yang proporsional serta kartu beraturan dengan kontras tinggi pada Mode Terang dan Mode Gelap.
5. Rombak layar Tentang Kami agar berisi penjelasan lengkap, profil pengembang, transparansi privasi, sumber data terbuka, dan deretan tag rilis/teknologi yang terstruktur.
```
