# Status Fitur & Peningkatan QuranKu

## Sudah Aktif dan Terverifikasi (Versi 1.4.0 / Kode Versi 5)

Seluruh fitur utama berjalan secara luring penuh menggunakan antarmuka **100% Bahasa Indonesia** dan **0 emoji**, berstandar desain **Putih Murni (`#FFFFFF`) & Hijau Zamrud (`#0A6B4E`)**.

- **Sistem Desain Putih Murni & Hijau Zamrud (`TemaNusantara`)**
  - Mengganti palet krem pucat lama menjadi permukaan utama Putih Murni (`#FFFFFF`), wadah lembut Putih Mint (`#F3F8F5` dan `#E6F4EE`), aksen primer Hijau Zamrud (`#0A6B4E`), dan zamrud dalam (`#054734`), dilengkapi aksen emas sakral terbatas di bawah 5% elemen dan mode gelap hijau hutan malam yang nyaman.
  - Bilah status dan navigasi sistem diselaraskan otomatis menggunakan `WindowCompat` mengikuti mode terang maupun gelap.
  - Angka jam sholat, hitungan tasbih, statistik progres, dan penomoran ayat menggunakan gaya angka tabular (`tnum`) agar tidak bergeser saat angka berubah.
  - Penyeragaman vektor internal (`ic_kompas_piringan`, `ic_kompas_jarum_kiblat`, `ic_kaabah`, `ic_bingkai_ayat`, `ic_tasbih_butir`, `ic_asmaul_husna`, dan `ikon_nusantara`) dengan presisi label arah utara yang bersih dari tabrakan ikon segitiga utara.

- **Navigasi & Arsitektur Multilayar**
  - Empat tab utama: `Beranda`, `Mushaf`, `Audio`, dan `Saya` dengan penyorotan status aktif/pasif yang kontras.
  - Pelacakan asal sub-layar (`asalSubLayar`) sehingga membuka *Jadwal Sholat & Kiblat* dari tab `Saya` atau dari `Beranda` akan mengembalikan pengguna tepat ke tab asalnya, sambil menyembunyikan bottom navigation saat layar fokus terbuka.
  - Penanganan tombol kembali (*BackHandler*) pada `Mushaf`, `Kajian Tematik`, dan `Jelajah Topik` agar kembali satu tingkat ke daftar sebelum menutup fitur.

- **Beranda Ibadah & Mushaf Al-Qur'an**
  - Kartu *Ayat Hari Ini* dengan foto masjid lokal luring dan tombol lompat langsung ke nomor ayat tujuan (termasuk perbaikan posisi gulir `indeks + 1` dan pencatatan riwayat `firstVisibleItemIndex - 1`).
  - Kartu *Terakhir Baca* & *Sholat Berikutnya* berdimensi sejajar simetris, pelacak **Target Tilawah Harian** dengan dialog ubah target dan progres hingga 1.000 entri harian.
  - Daftar 114 surah (`surah_info.json` ternormalisasi tanpa aksen grave maupun salah ketik) dengan filter `Semua`, `30 Juz`, `Makkiyah`, dan `Madaniyah`.
  - Pembaca 6.236 ayat Rasm Utsmani, terjemahan Indonesia, catatan kaki interaktif dalam modal sheet, salin dan bagikan ayat, mode fokus Arab, dan pemutar audio per ayat dengan umpan balik galat `Player.Listener`.

- **Kompas Kiblat Presisi, Jadwal Sholat 518 Kota & Notifikasi**
  - Kompas kiblat dengan perhitungan beda sudut bertanda (`bedaSudutBertanda`) agar piringan berputar halus mengikuti lintasan sudut terpendek tanpa melompati batas 360 derajat.
  - Pemetaan koordinat otomatis dari 518 kota Nusantara (`koordinatDariKota`) plus opsi pelacakan lokasi perangkat (GPS/Jaringan terbaik), sehingga memilih kota langsung memperbarui sudut kiblat sekaligus jadwal sholat.
  - Perbaikan ID notifikasi `PenerimaAzan` memakai nilai absolut (`abs(namaWaktu.hashCode()) % 1000`) dan pemeriksaan izin `POST_NOTIFICATIONS` saat pengingat Azan atau Ayat Harian diaktifkan di Android 13+.

- **Pemutar Audio, Pencarian, Dzikir, Asmaul Husna, Kajian & Tentang Kami**
  - Pemutar Murottal Media3 (`MediaSessionService`) untuk **5 qari internasional** (Misyari Rasyid Al-Afasy, Abdul Basit Abdus Samad, Abdurrahman As-Sudais, Sa'ud Asy-Syuraim, dan Ali Al-Hudzaifi) lengkap dengan status `sedangMemuat` dan penanganan kesalahan aliran.
  - Pencarian ayat dibuka dengan kueri awal bersih (`""`), pengenalan suara Indonesia, dan penyaring topik populer.
  - Dzikir Pagi, Petang, Seusai Sholat, Tasbih Digital haptik (33/99/100), 99 Asmaul Husna, 18 kajian *Quran & Sains*, *Kajian Tematik*, *Jelajah Topik*, *Bookmark* beserta pratinjau terjemahan ayat, *Riwayat Baca*, serta cadangan JSON terpadu (`tampilTerjemahan` dan `targetAyatHarian` ikut dicadangkan).
  - Halaman **Tentang QuranKu** versi 1.4.0 dengan narasi misi aplikasi, tiga kelompok **Tag Informasi** (`FlowRow`), rincian pengembang dan repositori GitHub, transparansi izin perangkat, serta atribusi sumber data terbuka.
