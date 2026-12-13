package id.nusantara.quran.fitur.tentang

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import id.nusantara.quran.R
import id.nusantara.quran.fitur.pengaturan.TAUTAN_DONASI
import id.nusantara.quran.inti.ui.tema.EmasTerang
import id.nusantara.quran.inti.ui.tema.HijauZamrud
import id.nusantara.quran.inti.ui.tema.HijauZamrudTua

private const val TAUTAN_GITHUB = "https://github.com/hairift/QuranKu"
private const val TAUTAN_RILIS = "https://github.com/hairift/QuranKu/releases"

/**
 * Tentang Kami: profil lengkap aplikasi QuranKu, tag identitas dan kemampuan,
 * transparansi privasi, profil pengembang, repositori terbuka, serta sumber data resmi.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TampilanTentang(
    modifier: Modifier = Modifier,
    onKembali: () -> Unit = {},
) {
    val konteks = LocalContext.current

    Column(
        modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
    ) {
        Row(
            Modifier.fillMaxWidth().padding(top = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onKembali) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Kembali")
            }
            Column {
                Text("Tentang QuranKu", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Identitas aplikasi, teknologi, privasi, dan sumber terbuka",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // Kartu identitas utama & tag inti aplikasi
        Spacer(Modifier.height(14.dp))
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                Modifier.fillMaxWidth().padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.size(84.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Image(
                            painter = painterResource(R.drawable.quranku_icon_transparan),
                            contentDescription = "Logo QuranKu",
                            modifier = Modifier.size(62.dp),
                        )
                    }
                }
                Text(
                    "QuranKu",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 12.dp),
                )
                Text(
                    "Mushaf Digital Nusantara untuk Ketenangan Tilawah Harian",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp),
                )
                Spacer(Modifier.height(14.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TagInformasi("Versi 1.4.0 (Build 5)", disorot = true)
                    TagInformasi("Edisi Mushaf Nusantara", disorot = true)
                    TagInformasi("100% Luring")
                    TagInformasi("Bebas Iklan")
                    TagInformasi("Tanpa Pelacak")
                    TagInformasi("Gratis Selamanya")
                }
            }
        }

        // Penjelasan lengkap visi & tujuan aplikasi
        Spacer(Modifier.height(16.dp))
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("Mengapa QuranKu Dibangun", style = MaterialTheme.typography.titleMedium)
                Text(
                    "QuranKu dirancang khusus untuk mendampingi ibadah harian umat Islam di Indonesia " +
                        "dengan antarmuka yang bersih, tenang, dan mudah dibaca di segala suasana. " +
                        "Seluruh teks Al-Qur'an sebanyak 114 surah dan 6.236 ayat, terjemahan resmi Indonesia, " +
                        "catatan kaki, kumpulan dzikir, Asmaul Husna, hingga kajian tematik dibundel langsung di " +
                        "dalam aplikasi agar tetap dapat dibuka di daerah minim sinyal maupun saat bepergian tanpa kuota.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp),
                )
                Text(
                    "Aplikasi ini berkomitmen penuh menjaga kekhusyukan pengguna: tidak ada iklan pop-up, " +
                        "tidak ada langganan berbayar, dan tidak ada pengumpulan data pribadi atau pelacak analitik apa pun.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
        }

        // Tag Fitur & Kemampuan Lengkap
        Spacer(Modifier.height(16.dp))
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("Cakupan Fitur & Layanan", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Seluruh perangkat ibadah harian tersusun dalam satu aplikasi terpadu:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp, bottom = 12.dp),
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    listOf(
                        "114 Surah & 30 Juz",
                        "6.236 Ayat Luring",
                        "Terjemahan Kemenag RI",
                        "Catatan Kaki Ayat",
                        "Mode Fokus Arab",
                        "Kompas Kiblat 8 Penjuru",
                        "Jadwal Sholat 518 Kota",
                        "Pengingat Azan 5 Waktu",
                        "Dzikir Pagi & Petang",
                        "Tasbih Digital Haptik",
                        "99 Asmaul Husna",
                        "Audio Murottal 5 Qari",
                        "Pencarian Suara Indonesia",
                        "Quran & Sains (18 Kajian)",
                        "Penjelajah Topik & Suasana Hati",
                        "Target Tilawah Harian",
                        "Bookmark & Catatan Pribadi",
                        "Ekspor & Impor Cadangan JSON",
                    ).forEach { namaTag ->
                        TagInformasi(namaTag)
                    }
                }
            }
        }

        // Pengembang & Repositori Terbuka
        Spacer(Modifier.height(16.dp))
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.Code,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Pengembang & Kode Sumber", style = MaterialTheme.typography.titleMedium)
                }
                Text(
                    "Dikembangkan secara mandiri oleh Muhammad Arif Triyana sebagai karya teknologi dakwah " +
                        "yang terbuka dan dapat ditinjau oleh komunitas pengembang Android Indonesia.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp),
                )
                Spacer(Modifier.height(12.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TagInformasi("Kotlin 100%", disorot = true)
                    TagInformasi("Jetpack Compose", disorot = true)
                    TagInformasi("Material 3")
                    TagInformasi("MVVM + Clean Architecture")
                    TagInformasi("Room Database")
                    TagInformasi("Media3 ExoPlayer")
                    TagInformasi("WorkManager")
                    TagInformasi("Hilt DI")
                }
                Spacer(Modifier.height(14.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                Spacer(Modifier.height(12.dp))
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { konteks.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(TAUTAN_GITHUB))) }
                        .padding(vertical = 8.dp, horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Repositori GitHub Resmi", style = MaterialTheme.typography.titleSmall)
                        Text(
                            TAUTAN_GITHUB,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Icon(
                        Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = "Buka GitHub",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { konteks.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(TAUTAN_RILIS))) }
                        .padding(vertical = 8.dp, horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Unduh Rilis & Pembaruan APK", style = MaterialTheme.typography.titleSmall)
                        Text(
                            TAUTAN_RILIS,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Icon(
                        Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = "Buka Halaman Rilis",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }

        // Transparansi Privasi & Izin
        Spacer(Modifier.height(16.dp))
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.Shield,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Privasi & Transparansi Izin", style = MaterialTheme.typography.titleMedium)
                }
                Spacer(Modifier.height(8.dp))
                val izin = listOf(
                    "Lokasi (GPS)" to "Hanya dibaca saat Anda menekan tombol Kalibrasi GPS di halaman Kompas Kiblat.",
                    "Mikrofon" to "Hanya aktif saat Anda menekan ikon pencarian suara pada halaman Cari Ayat.",
                    "Notifikasi" to "Hanya digunakan untuk pengingat masuk waktu sholat dan ayat pilihan harian.",
                    "Penyimpanan Lokal" to "Bookmark, catatan, target harian, dan riwayat tilawah tersimpan sepenuhnya di perangkat Anda.",
                )
                izin.forEachIndexed { indeks, (judul, ket) ->
                    Column(Modifier.padding(vertical = 6.dp)) {
                        Text(judul, style = MaterialTheme.typography.titleSmall)
                        Text(
                            ket,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (indeks < izin.lastIndex) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                    }
                }
            }
        }

        // Sumber Data Terbuka & Atribusi
        Spacer(Modifier.height(16.dp))
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.VerifiedUser,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Sumber Data Terbuka & Atribusi", style = MaterialTheme.typography.titleMedium)
                }
                Spacer(Modifier.height(8.dp))
                val sumber = listOf(
                    "Teks Arab Al-Qur'an dan Terjemahan" to "QuranEnc dan Proyek Tanzil (lisensi Creative Commons dan domain publik)",
                    "Jadwal Waktu Sholat 518 Kota/Kabupaten" to "Hisab Kemenag RI melalui layanan publik API MyQuran",
                    "Audio Murottal 5 Qari Internasional" to "EveryAyah / Islamic Network CDN Publik",
                    "Aset Grafis dan Ikon Aplikasi" to "Ilustrasi vektor dan fotografi luring yang disiapkan khusus untuk QuranKu",
                )
                sumber.forEachIndexed { indeks, (apa, dari) ->
                    Column(Modifier.padding(vertical = 8.dp)) {
                        Text(apa, style = MaterialTheme.typography.titleSmall)
                        Text(
                            dari,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (indeks < sumber.lastIndex) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                    }
                }
            }
        }

        // Kartu Dukungan Trakteer
        Spacer(Modifier.height(16.dp))
        Card(
            Modifier
                .fillMaxWidth()
                .clickable { konteks.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(TAUTAN_DONASI))) },
            shape = RoundedCornerShape(20.dp),
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(listOf(HijauZamrudTua, HijauZamrud)))
                    .padding(18.dp),
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = EmasTerang,
                        modifier = Modifier.size(26.dp),
                    )
                    Column(Modifier.weight(1f).padding(start = 14.dp)) {
                        Text(
                            "Dukung Pengembangan via Trakteer",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                        )
                        Text(
                            "Kontribusi Anda menjaga QuranKu tetap gratis, luring, dan bebas iklan.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier.padding(top = 2.dp),
                        )
                        Text(
                            TAUTAN_DONASI,
                            style = MaterialTheme.typography.labelMedium,
                            color = EmasTerang,
                            modifier = Modifier.padding(top = 4.dp),
                        )
                    }
                }
            }
        }

        Text(
            "Jazakumullah khairan katsiran atas doa dan dukungan Anda dalam menyebarkan kebaikan.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth().padding(vertical = 22.dp),
            textAlign = TextAlign.Center,
        )
    }
}

/** Tag/badge informasi bersih bernuansa Putih Murni dan Hijau Zamrud. */
@Composable
private fun TagInformasi(teks: String, disorot: Boolean = false) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (disorot) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer,
        border = if (disorot) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Text(
            teks,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (disorot) FontWeight.SemiBold else FontWeight.Medium,
            ),
            color = if (disorot) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
        )
    }
}
