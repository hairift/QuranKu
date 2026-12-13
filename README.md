<div align="center">

<img src="assets/logo/quranku_transparan_full.png" width="360" alt="Logo QuranKu - Baca, Pahami, Amalkan" />

<br />

[![Versi 1.4.0](https://img.shields.io/badge/Versi-1.4.0_(Build_5)-0A6B4E?style=for-the-badge&logo=android&logoColor=white)](https://github.com/hairift/QuranKu/releases/tag/v1.4.0)
[![Kotlin](https://img.shields.io/badge/Kotlin-100%25-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/compose)
[![Room Database](https://img.shields.io/badge/Room-Offline_First-054734?style=for-the-badge&logo=sqlite&logoColor=white)](https://developer.android.com/training/data-storage/room)
[![Media3](https://img.shields.io/badge/Media3-Audio_5_Qari-158965?style=for-the-badge)](https://developer.android.com/media/media3)
[![Android API](https://img.shields.io/badge/Android-API_24%2B-0A6B4E?style=for-the-badge&logo=android&logoColor=white)](https://github.com/hairift/QuranKu/releases/tag/v1.4.0)

# QuranKu (Mushaf Digital Nusantara)

Aplikasi Al-Qur'an Android asli berbasis **Kotlin** dan **Jetpack Compose** yang dirancang luring penuh (*offline-first*), bebas iklan, tanpa pelacak analitik, serta menggunakan **100% antarmuka berbahasa Indonesia**.

</div>

## Tampilan Antarmuka Utama

Seluruh gambar berasal dari build produksi **`v1.4.0`** berpalet **Putih Murni (`#FFFFFF`)** dan **Hijau Zamrud (`#0A6B4E`)** yang diuji langsung di emulator Android.

| Beranda Utama | Pembaca Mushaf (QS. Al-Isra' : 64) | Pencarian Ayat Al-Quran |
| :---: | :---: | :---: |
| ![Beranda](docs/foto/App01.jpeg) | ![Mushaf Ayat](docs/foto/App02.jpeg) | ![Pencarian](docs/foto/App03jpeg.jpeg) |

| Beranda Layanan Utama 4x2 | Daftar 114 Surah & Filter Juz | Kompas Kiblat 8 Penjuru |
| :---: | :---: | :---: |
| ![Layanan Utama](docs/foto/App11.jpeg) | ![Daftar Surah](docs/foto/App06.jpeg) | ![Kompas Kiblat](docs/foto/App05.jpeg) |

| Jadwal Sholat 7 Waktu | Dzikir & Tasbih Digital | 99 Asmaul Husna |
| :---: | :---: | :---: |
| ![Jadwal Sholat](docs/foto/App12.jpeg) | ![Dzikir dan Tasbih](docs/foto/App07.jpeg) | ![Asmaul Husna](docs/foto/App08.jpeg) |

| Pemutar Audio Murottal | Tab Saya & Cadangan JSON | Tentang QuranKu & Tag Rilis |
| :---: | :---: | :---: |
| ![Audio Murottal](docs/foto/App09.jpeg) | ![Pengaturan Saya](docs/foto/App04.jpeg) | ![Tentang QuranKu](docs/foto/App10.jpeg) |

Daftar deskripsi lebih rinci tersedia di [Dokumentasi Foto Aplikasi](docs/FOTO-APLIKASI.md).

## Fitur Utama

- **Mushaf Al-Qur'an Luring 114 Surah & 6.236 Ayat**
  - Teks Arab Rasm Utsmani, terjemahan resmi Indonesia, catatan kaki interaktif per ayat, mode fokus Arab tanpa terjemahan, serta penyaring Daftar Surah per 30 Juz, Makkiyah, dan Madaniyah.
  - Lompatan presisi langsung ke nomor ayat tujuan dari kartu *Ayat Hari Ini*, *Hasil Pencarian*, *Bookmark*, maupun *Riwayat Baca*.
  - Navigasi bertahap dengan penanganan tombol kembali sistem (*BackHandler*) dari pembaca ayat kembali ke daftar surah sebelum keluar layar.
- **Beranda Ibadah & Produktivitas Tilawah**
  - Kartu *Ayat Hari Ini* dengan latar foto masjid yang dibundel secara luring di dalam aplikasi.
  - Ringkasan simetris *Terakhir Baca* dan *Sholat Berikutnya*, indikator progres **Target Tilawah Harian** yang dapat diatur oleh pengguna, grid **Layanan Utama 4x2** seragam, dan rak **Bacaan Unggulan**.
- **Kompas Kiblat Presisi 8 Penjuru & Jadwal Sholat 518 Kota**
  - Piringan kompas vektor berpenanda 8 mata angin (U, TL, T, TG, S, BD, B, BL), jarum arah zamrud, ikon Baitullah Ka'bah di sudut tujuan, stabilisasi putaran sudut terpendek (`bedaSudutBertanda`), serta kalibrasi koordinat otomatis dari 518 kota di Indonesia maupun sensor lokasi GPS/Jaringan perangkat.
  - Jadwal sholat 7 waktu harian (Imsak, Subuh, Terbit, Dzuhur, Ashar, Maghrib, Isya) dengan penanda waktu aktif berikutnya, penghitung mundur waktu nyata, serta pengingat Azan dan Ayat Harian lengkap dengan izin notifikasi Android 13+.
- **Pemutar Audio Murottal 5 Qari Internasional**
  - Pemutaran latar belakang berbasis Media3 `MediaSessionService` dengan pilihan **5 qari**: Misyari Rasyid Al-Afasy, Abdul Basit Abdus Samad, Abdurrahman As-Sudais, Sa'ud Asy-Syuraim, dan Ali Al-Hudzaifi, disertai indikator pemuatan dan penanganan kesalahan audio.
- **Dzikir, Tasbih Digital & 99 Asmaul Husna**
  - Dzikir Pagi, Dzikir Petang, dan Dzikir Seusai Sholat beserta target hitungan per bacaan, ditambah Tasbih Digital melingkar (target 33, 99, dan 100) dengan umpan balik getaran haptik.
  - Daftar lengkap 99 Asmaul Husna dengan pencarian langsung, makna, dan hikmah.
- **Pencarian Ayat Suara & Teks, Kajian Tematik, Quran & Sains, Jelajah Topik**
  - Pencarian cepat 6.236 ayat secara luring berdasarkan kata terjemahan, tulisan Arab, topik populer, atau input suara Indonesia.
  - Indeks tematik (*Doa, Solusi Hati, Adab, Dosa-Dosa Besar, Kisah Para Nabi*), **18 kajian Quran & Sains**, serta jelajah topik suasana hati.
- **Personalisasi Tampilan, Cadangan JSON & Halaman Tentang Lengkap**
  - Palet **Putih Murni (`#FFFFFF`)** berpadu **Hijau Zamrud (`#0A6B4E`)** dengan dukungan Mode Gelap zamrud malam dan angka tabular (`tnum`).
  - Pengaturan ukuran huruf Arab dan terjemahan, target ayat harian, ekspor-impor cadangan JSON lengkap (bookmark, catatan, riwayat baca, preferensi tampil terjemahan, dan target tilawah), serta layar **Tentang QuranKu** berisikan narasi aplikasi, tag layanan terstruktur, transparansi privasi, profil pengembang, dan sumber data terbuka.

## Dokumentasi & Arsitektur

- Ringkasan status pengembangan dan perbaikan: [`docs/STATUS-FITUR.md`](docs/STATUS-FITUR.md)
- Tabel paritas kapabilitas v1.4.0: [`docs/PARITAS-FITUR.md`](docs/PARITAS-FITUR.md)
- Panduan antarmuka & desain anti-AI-slop (`Putih Murni & Hijau Zamrud`): [`docs/06-UI-UX-GUIDELINE-ANTI-AI-SLOP.md`](docs/06-UI-UX-GUIDELINE-ANTI-AI-SLOP.md)
- Arsitektur teknis Kotlin & Compose: [`docs/05-ARSITEKTUR-TEKNIS-KOTLIN.md`](docs/05-ARSITEKTUR-TEKNIS-KOTLIN.md)
- Sumber data Al-Qur'an dan lisensi terbuka: [`docs/SUMBER-DATA-DAN-LISENSI.md`](docs/SUMBER-DATA-DAN-LISENSI.md)
- Prosedur rilis produksi: [`docs/RILIS.md`](docs/RILIS.md)

## Instalasi & Kompilasi

### Mengunduh APK Siap Pasang

Paket instalasi produksi tersedia pada halaman [GitHub Releases](https://github.com/hairift/QuranKu/releases) dengan nama berkas:

- `QuranKu-v1.4.0.apk` (atau `QuranKu.apk`)

### Membangun dari Kode Sumber

1. Pastikan JDK 17 dan Android SDK (minimal API 24, target API 34) telah terkonfigurasi.
2. Bangun varian debug dan rilis:

```powershell
.\gradlew.bat assembleDebug assembleRelease
```

3. Pasang langsung pada perangkat Android yang terhubung:

```powershell
adb install -r app/build/outputs/apk/release/QuranKu-v1.4.0.apk
```
