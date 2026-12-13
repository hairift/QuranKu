package id.nusantara.quran.inti.navigasi

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.nusantara.quran.fitur.asmaulhusna.TampilanAsmaulHusna
import id.nusantara.quran.fitur.audio.TampilanAudio
import id.nusantara.quran.fitur.beranda.TampilanBeranda
import id.nusantara.quran.fitur.bookmark.TampilanBookmark
import id.nusantara.quran.fitur.dzikir.TampilanDzikir
import id.nusantara.quran.fitur.mushaf.TampilanMushaf
import id.nusantara.quran.fitur.nusantara.TampilanNusantara
import id.nusantara.quran.fitur.pencarian.TampilanPencarian
import id.nusantara.quran.fitur.pengaturan.TampilanPengaturan
import id.nusantara.quran.fitur.riwayat.TampilanRiwayat
import id.nusantara.quran.fitur.sains.TampilanSains
import id.nusantara.quran.fitur.tematik.TampilanTematik
import id.nusantara.quran.fitur.tentang.TampilanTentang
import id.nusantara.quran.fitur.topik.TampilanTopik
import id.nusantara.quran.fitur.unggulan.TampilanUnggulan

/**
 * Navigasi utama empat tab: Beranda, Mushaf, Audio, dan Saya.
 * Layar alat dan rincian menyembunyikan bilah bawah dan kembali tepat ke tab asal.
 */
@Composable
fun GrafNavigasi() {
    var tab by remember { mutableIntStateOf(0) }
    var ruang by remember { mutableStateOf("beranda") }
    var asalSubLayar by remember { mutableStateOf("beranda") }

    // Tujuan lompat mushaf: (surah, ayat); 0 berarti tidak ada tujuan.
    var surahTujuan by remember { mutableIntStateOf(0) }
    var ayatTujuan by remember { mutableIntStateOf(0) }

    val daftarTabUtama = listOf("beranda", "mushaf", "audio", "saya")
    val diLayarUtama = ruang in daftarTabUtama

    /** Membuka sub-layar sambil mencatat tab asal agar tombol kembali selalu tepat sasaran. */
    fun bukaSubLayar(tujuan: String, dariTab: Int = tab) {
        asalSubLayar = daftarTabUtama.getOrElse(dariTab) { "beranda" }
        ruang = tujuan
    }

    /** Kembali dari sub-layar menuju tab asalnya dengan indeks tab yang konsisten. */
    fun kembaliDariSubLayar() {
        val indeksTujuan = daftarTabUtama.indexOf(asalSubLayar).let { if (it >= 0) it else 0 }
        tab = indeksTujuan
        ruang = daftarTabUtama[indeksTujuan]
    }

    /** Melompat langsung ke surah dan ayat tertentu di tab Mushaf. */
    fun lompatKeAyat(surah: Int, ayat: Int) {
        surahTujuan = surah
        ayatTujuan = ayat
        tab = 1
        ruang = "mushaf"
    }

    // Tangani tombol kembali perangkat saat di sub-layar atau tab bukan Beranda.
    BackHandler(enabled = !diLayarUtama || tab != 0) {
        if (!diLayarUtama) {
            kembaliDariSubLayar()
        } else {
            tab = 0
            ruang = "beranda"
        }
    }

    val judul = listOf("Beranda", "Mushaf", "Audio", "Saya")
    val ikonAktif = listOf(
        Icons.Rounded.Home,
        Icons.AutoMirrored.Rounded.MenuBook,
        Icons.Rounded.GraphicEq,
        Icons.Rounded.Person,
    )
    val ikonNonaktif = listOf(
        Icons.Outlined.Home,
        Icons.AutoMirrored.Outlined.MenuBook,
        Icons.Outlined.GraphicEq,
        Icons.Outlined.Person,
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (diLayarUtama) {
                Column {
                    HorizontalDivider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.outline,
                    )
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 0.dp,
                    ) {
                        judul.forEachIndexed { indeks, nama ->
                            val aktif = tab == indeks
                            NavigationBarItem(
                                selected = aktif,
                                onClick = {
                                    tab = indeks
                                    ruang = daftarTabUtama[indeks]
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (aktif) ikonAktif[indeks] else ikonNonaktif[indeks],
                                        contentDescription = nama,
                                    )
                                },
                                label = {
                                    Text(
                                        text = nama,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = if (aktif) FontWeight.Bold else FontWeight.Medium,
                                        ),
                                    )
                                },
                                alwaysShowLabel = true,
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primary,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.72f),
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                                ),
                            )
                        }
                    }
                }
            }
        },
    ) { bantalan ->
        when (ruang) {
            "beranda" -> TampilanBeranda(
                Modifier.padding(bantalan),
                bukaMushafDi = { surah, ayat -> lompatKeAyat(surah, ayat) },
                bukaAudio = { tab = 2; ruang = "audio" },
                bukaPencarian = { bukaSubLayar("pencarian", 0) },
                bukaBookmark = { bukaSubLayar("bookmark", 0) },
                bukaTematik = { bukaSubLayar("tematik", 0) },
                bukaNusantara = { bukaSubLayar("nusantara", 0) },
                bukaRiwayat = { bukaSubLayar("riwayat", 0) },
                bukaUnggulan = { bukaSubLayar("unggulan", 0) },
                bukaSains = { bukaSubLayar("sains", 0) },
                bukaTopik = { bukaSubLayar("topik", 0) },
                bukaAsmaulHusna = { bukaSubLayar("asmaul_husna", 0) },
                bukaDzikir = { bukaSubLayar("dzikir", 0) },
            )
            "mushaf" -> TampilanMushaf(
                Modifier.padding(bantalan),
                surahTujuan = surahTujuan,
                ayatTujuan = ayatTujuan,
                onTujuanSelesai = { surahTujuan = 0; ayatTujuan = 0 },
            )
            "audio" -> TampilanAudio(Modifier.padding(bantalan))
            "pencarian" -> TampilanPencarian(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
                bukaAyat = { surah, ayat -> lompatKeAyat(surah, ayat) },
            )
            "bookmark" -> TampilanBookmark(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
                bukaAyat = { surah, ayat -> lompatKeAyat(surah, ayat) },
            )
            "riwayat" -> TampilanRiwayat(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
                bukaAyat = { surah, ayat -> lompatKeAyat(surah, ayat) },
            )
            "unggulan" -> TampilanUnggulan(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
                bukaAyat = { surah, ayat -> lompatKeAyat(surah, ayat) },
            )
            "sains" -> TampilanSains(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
                bukaAyat = { surah, ayat -> lompatKeAyat(surah, ayat) },
            )
            "topik" -> TampilanTopik(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
                bukaAyat = { surah, ayat -> lompatKeAyat(surah, ayat) },
            )
            "tematik" -> TampilanTematik(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
                bukaAyat = { surah, ayat -> lompatKeAyat(surah, ayat) },
            )
            "nusantara" -> TampilanNusantara(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
            )
            "asmaul_husna" -> TampilanAsmaulHusna(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
            )
            "dzikir" -> TampilanDzikir(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
            )
            "tentang" -> TampilanTentang(
                Modifier.padding(bantalan),
                onKembali = ::kembaliDariSubLayar,
            )
            else -> TampilanPengaturan(
                Modifier.padding(bantalan),
                bukaTentang = { bukaSubLayar("tentang", 3) },
                bukaNusantara = { bukaSubLayar("nusantara", 3) },
            )
        }
    }
}
