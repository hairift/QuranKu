package id.nusantara.quran.fitur.beranda

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Topic
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import id.nusantara.quran.R
import id.nusantara.quran.inti.ui.tema.EmasTerang
import id.nusantara.quran.inti.ui.tema.GayaAngkaTabular
import id.nusantara.quran.inti.ui.tema.HijauZamrud
import id.nusantara.quran.inti.ui.tema.HijauZamrudTua
import id.nusantara.quran.inti.ui.tema.KeluargaHurufArab
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Data satu ubin pada grid menu utama beranda. */
private sealed class IkonMenuBeranda {
    data class Vektor(val ikon: ImageVector) : IkonMenuBeranda()
    data class Aset(val lukisan: Painter) : IkonMenuBeranda()
}

private data class ButirMenuBeranda(
    val ikon: IkonMenuBeranda,
    val judul: String,
    val onKlik: () -> Unit,
)

/**
 * Beranda utama QuranKu edisi Putih Murni dan Hijau Zamrud:
 * header identitas & lokasi, kartu Ayat Hari Ini, ringkasan baca terakhir & waktu sholat,
 * target tilawah harian, grid 4x2 layanan utama, bacaan unggulan, dan riwayat bacaan.
 */
@Composable
fun TampilanBeranda(
    modifier: Modifier = Modifier,
    bukaMushafDi: (Int, Int) -> Unit = { _, _ -> },
    bukaAudio: () -> Unit = {},
    bukaPencarian: () -> Unit = {},
    bukaBookmark: () -> Unit = {},
    bukaTematik: () -> Unit = {},
    bukaNusantara: () -> Unit = {},
    bukaRiwayat: () -> Unit = {},
    bukaUnggulan: () -> Unit = {},
    bukaSains: () -> Unit = {},
    bukaTopik: () -> Unit = {},
    bukaAsmaulHusna: () -> Unit = {},
    bukaDzikir: () -> Unit = {},
    model: ModelTampilanBeranda = hiltViewModel(),
) {
    val ayatHarian by model.ayatHarian.collectAsState()
    val surahAyatHarian by model.surahAyatHarian.collectAsState()
    val posisiBaca by model.posisiBaca.collectAsState()
    val sholatBerikutnya by model.sholatBerikutnya.collectAsState()
    val namaKota by model.namaKota.collectAsState()
    val unggulan by model.unggulan.collectAsState()
    val riwayatTerakhir by model.riwayatTerakhir.collectAsState()
    val bacaanHariIni by model.bacaanHariIni.collectAsState()
    val targetHarian by model.targetHarian.collectAsState()

    var dialogTarget by remember { mutableStateOf(false) }

    val tanggalHariIni = remember {
        SimpleDateFormat("EEEE, d MMMM yyyy", Locale("id", "ID")).format(Date())
    }

    Column(
        modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp),
    ) {
        // Header atas: logo resmi, sapaan, serta pintasan cari & bookmark berlatar mint lembut.
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(44.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(R.drawable.quranku_icon_transparan),
                        contentDescription = "Logo QuranKu",
                        modifier = Modifier.size(32.dp),
                    )
                }
            }
            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                Text(
                    "Assalamu'alaikum",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    "QuranKu Nusantara",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceVariant,
            ) {
                IconButton(onClick = bukaPencarian, modifier = Modifier.size(40.dp)) {
                    Icon(
                        Icons.Rounded.Search,
                        contentDescription = "Cari ayat",
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
            Spacer(Modifier.width(8.dp))
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceVariant,
            ) {
                IconButton(onClick = bukaBookmark, modifier = Modifier.size(40.dp)) {
                    Icon(
                        Icons.Rounded.Bookmark,
                        contentDescription = "Koleksi bookmark",
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }

        // Baris metadata tanggal dan kota aktif tanpa tanda hubung berantai.
        Row(
            Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Rounded.CalendarMonth,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(15.dp),
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    tanggalHariIni,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.clickable(onClick = bukaNusantara),
            ) {
                Row(
                    Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(13.dp),
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        namaKota,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
            }
        }

        // Kartu utama Ayat Hari Ini dengan latar foto masjid luring dan gradien zamrud korporasi.
        Spacer(Modifier.height(14.dp))
        Card(
            Modifier
                .fillMaxWidth()
                .clickable { ayatHarian?.let { bukaMushafDi(it.surah, it.nomor) } },
            shape = RoundedCornerShape(22.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(HijauZamrudTua, HijauZamrud),
                        ),
                    ),
            ) {
                Image(
                    painter = painterResource(R.drawable.foto_masjid_banner),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    alpha = 0.14f,
                    modifier = Modifier.matchParentSize(),
                )
                Image(
                    painter = painterResource(R.drawable.ic_masjid_nusantara),
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .width(190.dp)
                        .height(104.dp),
                )
                Column(Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White.copy(alpha = 0.16f),
                        ) {
                            Text(
                                "Ayat Hari Ini",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                        val rujukan = ayatHarian?.let {
                            "QS. ${surahAyatHarian?.namaLatin ?: ""} : ${it.nomor}"
                        } ?: ""
                        Text(
                            rujukan,
                            color = EmasTerang,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        ayatHarian?.arab ?: "...",
                        color = Color.White,
                        fontFamily = KeluargaHurufArab,
                        fontSize = 23.sp,
                        lineHeight = 38.sp,
                        textAlign = TextAlign.Right,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        ayatHarian?.terjemahan ?: "Memuat ayat pilihan hari ini…",
                        color = Color.White.copy(alpha = 0.94f),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "Buka di Mushaf",
                            color = EmasTerang,
                            style = MaterialTheme.typography.labelLarge,
                        )
                        Spacer(Modifier.width(6.dp))
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = EmasTerang,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
            }
        }

        // Baris 2 kolom seragam (tinggi 106.dp): Terakhir Baca & Jadwal Sholat Berikutnya.
        Spacer(Modifier.height(12.dp))
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(106.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { bukaMushafDi(posisiBaca.first, posisiBaca.second) },
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            ) {
                Column(
                    Modifier.fillMaxSize().padding(14.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = "Lanjutkan membaca",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "Terakhir Baca",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Column {
                        Text(
                            posisiBaca.third,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            "Ayat ${posisiBaca.second}",
                            style = MaterialTheme.typography.bodySmall.merge(GayaAngkaTabular),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(106.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = bukaNusantara),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            ) {
                val infoSholat = sholatBerikutnya
                Column(
                    Modifier.fillMaxSize().padding(14.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            Icons.Rounded.Schedule,
                            contentDescription = "Jadwal sholat",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "Sholat Berikutnya",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                    Column {
                        Text(
                            if (infoSholat != null) "${infoSholat.first}  ${infoSholat.second}"
                            else "Jadwal Sholat",
                            style = MaterialTheme.typography.titleMedium.merge(GayaAngkaTabular),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            if (infoSholat != null) {
                                "${infoSholat.third / 60}j ${infoSholat.third % 60}m lagi"
                            } else {
                                namaKota
                            },
                            style = MaterialTheme.typography.bodySmall.merge(GayaAngkaTabular),
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }

        // Strip Target Tilawah Harian dengan indikator target dan tombol ubah target.
        Spacer(Modifier.height(10.dp))
        val targetTercapai = bacaanHariIni >= targetHarian
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable { dialogTarget = true },
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
            Column(Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.TrackChanges,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Target Tilawah Harian",
                            style = MaterialTheme.typography.titleSmall,
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            if (targetTercapai) "$bacaanHariIni / $targetHarian (Tercapai)"
                            else "$bacaanHariIni / $targetHarian ayat",
                            style = MaterialTheme.typography.labelLarge.merge(GayaAngkaTabular),
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Spacer(Modifier.width(6.dp))
                        Icon(
                            Icons.Rounded.Edit,
                            contentDescription = "Ubah target harian",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { (bacaanHariIni.toFloat() / targetHarian.toFloat()).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(4.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                )
            }
        }

        // Layanan Utama: Grid 4 kolom x 2 baris ukuran seragam penuh agar seluruh fitur tampak seketika.
        Spacer(Modifier.height(18.dp))
        Text("Layanan Utama", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))

        val daftarMenu = listOf(
            ButirMenuBeranda(IkonMenuBeranda.Vektor(Icons.Rounded.Explore), "Sholat & Kiblat", bukaNusantara),
            ButirMenuBeranda(IkonMenuBeranda.Aset(painterResource(R.drawable.ic_tasbih_butir)), "Dzikir & Tasbih", bukaDzikir),
            ButirMenuBeranda(IkonMenuBeranda.Aset(painterResource(R.drawable.ic_asmaul_husna)), "Asmaul Husna", bukaAsmaulHusna),
            ButirMenuBeranda(IkonMenuBeranda.Vektor(Icons.Rounded.Science), "Quran & Sains", bukaSains),
            ButirMenuBeranda(IkonMenuBeranda.Vektor(Icons.Rounded.AutoStories), "Kajian Tematik", bukaTematik),
            ButirMenuBeranda(IkonMenuBeranda.Vektor(Icons.Rounded.Topic), "Jelajah Topik", bukaTopik),
            ButirMenuBeranda(IkonMenuBeranda.Vektor(Icons.Rounded.WorkspacePremium), "Bacaan Pilihan", bukaUnggulan),
            ButirMenuBeranda(IkonMenuBeranda.Vektor(Icons.Rounded.History), "Riwayat Baca", bukaRiwayat),
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            daftarMenu.chunked(4).forEach { baris ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    baris.forEach { butir ->
                        UbinMenuBeranda(
                            butir = butir,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }

        // Bacaan Pilihan: kartu horizontal berukuran seragam (228.dp x 122.dp).
        if (unggulan.isNotEmpty()) {
            Spacer(Modifier.height(22.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Bacaan Unggulan",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                TextButton(onClick = bukaUnggulan) { Text("Lihat semua") }
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(unggulan, key = { it.id }) { bacaan ->
                    Surface(
                        Modifier
                            .width(228.dp)
                            .height(122.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { bukaMushafDi(bacaan.surah, if (bacaan.ayat > 0) bacaan.ayat else 1) },
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    ) {
                        Column(
                            Modifier.fillMaxSize().padding(14.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                            ) {
                                Text(
                                    bacaan.rekomendasi,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }
                            Column {
                                Text(
                                    bacaan.judul,
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    bacaan.deskripsi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(top = 2.dp),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Riwayat bacaan terakhir dengan pemisah garis tipis.
        if (riwayatTerakhir.isNotEmpty()) {
            Spacer(Modifier.height(22.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Riwayat Bacaan",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                TextButton(onClick = bukaRiwayat) { Text("Lihat semua") }
            }
            Surface(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            ) {
                Column(Modifier.padding(vertical = 4.dp)) {
                    riwayatTerakhir.forEachIndexed { indeks, butir ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .clickable { bukaMushafDi(butir.surah, butir.ayat) }
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                Icons.Rounded.History,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                Text(
                                    "QS. ${butir.namaSurah.ifBlank { butir.surah.toString() }}",
                                    style = MaterialTheme.typography.titleSmall,
                                )
                                Text(
                                    "Ayat ${butir.ayat}",
                                    style = MaterialTheme.typography.bodySmall.merge(GayaAngkaTabular),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                        if (indeks < riwayatTerakhir.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                color = MaterialTheme.colorScheme.outline,
                            )
                        }
                    }
                }
            }
        }

        // Pintasan cepat pencarian & murottal tanpa spasi manual.
        Spacer(Modifier.height(20.dp))
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            OutlinedButton(
                onClick = bukaPencarian,
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            ) {
                Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Cari Ayat", style = MaterialTheme.typography.labelLarge)
            }
            OutlinedButton(
                onClick = bukaAudio,
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            ) {
                Icon(Icons.Rounded.GraphicEq, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Murottal", style = MaterialTheme.typography.labelLarge)
            }
        }
        Spacer(Modifier.height(12.dp))
    }

    if (dialogTarget) {
        var pilihan by remember(targetHarian) { mutableIntStateOf(targetHarian) }
        val opsiTarget = listOf(5, 10, 20, 30, 50)
        AlertDialog(
            onDismissRequest = { dialogTarget = false },
            title = { Text("Atur Target Tilawah Harian") },
            text = {
                Column {
                    Text(
                        "Pilih target jumlah ayat yang ingin dibaca setiap hari:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        opsiTarget.forEach { nilai ->
                            FilterChip(
                                selected = pilihan == nilai,
                                onClick = { pilihan = nilai },
                                label = { Text("$nilai") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                ),
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    model.ubahTargetHarian(pilihan)
                    dialogTarget = false
                }) { Text("Simpan") }
            },
            dismissButton = {
                TextButton(onClick = { dialogTarget = false }) { Text("Batal") }
            },
        )
    }
}

/** Ubin grid seragam berlatar mint lembut tanpa penumpukan border berlebihan. */
@Composable
private fun UbinMenuBeranda(
    butir: ButirMenuBeranda,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .height(92.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = butir.onKlik),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
    ) {
        Column(
            Modifier.fillMaxSize().padding(horizontal = 6.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier.size(32.dp),
                contentAlignment = Alignment.Center,
            ) {
                when (val sumberIkon = butir.ikon) {
                    is IkonMenuBeranda.Vektor -> Icon(
                        imageVector = sumberIkon.ikon,
                        contentDescription = butir.judul,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp),
                    )
                    is IkonMenuBeranda.Aset -> Image(
                        painter = sumberIkon.lukisan,
                        contentDescription = butir.judul,
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(
                butir.judul,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 2,
                lineHeight = 14.sp,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
