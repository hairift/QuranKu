package id.nusantara.quran.fitur.pengaturan

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import id.nusantara.quran.R
import id.nusantara.quran.inti.ui.tema.EmasTerang
import id.nusantara.quran.inti.ui.tema.GayaAngkaTabular
import id.nusantara.quran.inti.ui.tema.HijauZamrud
import id.nusantara.quran.inti.ui.tema.HijauZamrudTua

/** Tautan donasi resmi pengembang QuranKu. */
const val TAUTAN_DONASI = "https://trakteer.id/fira73"

/** Tautan aplikasi di Google Play untuk dibagikan. */
const val TAUTAN_PLAY_STORE = "https://play.google.com/store/apps/details?id=id.nusantara.quran"

/**
 * Ruang "Saya": pengaturan tema Putih/Gelap, pengingat ayat, target tilawah,
 * ukuran huruf mushaf, kota jadwal sholat, manajemen penyimpanan, cadangan JSON, serta Tentang Kami.
 */
@Composable
fun TampilanPengaturan(
    modifier: Modifier = Modifier,
    bukaTentang: () -> Unit = {},
    bukaNusantara: () -> Unit = {},
    model: ModelTampilanPengaturan = hiltViewModel(),
) {
    val konteks = LocalContext.current
    val temaGelap by model.temaGelap.collectAsState()
    val pengingatAyat by model.pengingatAyat.collectAsState()
    val jamPengingat by model.jamPengingat.collectAsState()
    val namaKota by model.namaKota.collectAsState()
    val targetHarian by model.targetAyatHarian.collectAsState()
    val ukuranArab by model.ukuranArab.collectAsState()
    val ukuranTerjemahan by model.ukuranTerjemahan.collectAsState()
    val ukuranCache by model.ukuranCache.collectAsState()
    val pesanStatus by model.pesanStatus.collectAsState()
    val sedangProses by model.sedangProses.collectAsState()

    var tanyaBersihkan by remember { mutableStateOf(false) }
    var dialogTarget by remember { mutableStateOf(false) }
    var dialogUkuran by remember { mutableStateOf(false) }

    val peluncurEkspor = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json"),
    ) { uri -> uri?.let { model.eksporData(it) } }
    val peluncurImpor = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { uri -> uri?.let { model.imporData(it) } }

    val peluncurNotifikasi = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { diberikan ->
        if (diberikan) {
            model.alihkanPengingatAyat(true)
        } else {
            Toast.makeText(
                konteks,
                "Izin notifikasi diperlukan agar pengingat ayat harian dapat tampil.",
                Toast.LENGTH_SHORT,
            ).show()
        }
    }

    Column(
        modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
    ) {
        Row(
            Modifier.fillMaxWidth().padding(bottom = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(52.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(R.drawable.quranku_icon_transparan),
                        contentDescription = "Logo QuranKu",
                        modifier = Modifier.size(36.dp),
                    )
                }
            }
            Column(Modifier.weight(1f).padding(start = 14.dp)) {
                Text("Pengaturan & Akun", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "QuranKu Nusantara, bebas iklan dan sepenuhnya luring",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
            ) {
                Text(
                    "v1.4.0",
                    style = MaterialTheme.typography.labelSmall.merge(GayaAngkaTabular),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                )
            }
        }

        Text(
            "Tampilan & Ibadah",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp),
        )
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
            Column {
                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Mode Gelap", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Tema malam hijau zamrud yang tenang untuk membaca") },
                    leadingContent = {
                        Icon(Icons.Rounded.DarkMode, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Switch(checked = temaGelap, onCheckedChange = { model.aturTema(it) })
                    },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Target Tilawah Harian", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("$targetHarian ayat per hari") },
                    leadingContent = {
                        Icon(Icons.Rounded.TrackChanges, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable { dialogTarget = true },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Ukuran Teks Mushaf", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Teks Arab ${ukuranArab} sp, terjemahan ${ukuranTerjemahan} sp") },
                    leadingContent = {
                        Icon(Icons.Rounded.FormatSize, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable { dialogUkuran = true },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Pengingat Ayat Harian", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Notifikasi ayat pilihan setiap pukul ${"%02d".format(jamPengingat)}:00") },
                    leadingContent = {
                        Icon(Icons.Rounded.Notifications, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Switch(
                            checked = pengingatAyat,
                            onCheckedChange = { inginAktif ->
                                if (inginAktif && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    val izin = ContextCompat.checkSelfPermission(
                                        konteks, Manifest.permission.POST_NOTIFICATIONS,
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (izin) model.alihkanPengingatAyat(true)
                                    else peluncurNotifikasi.launch(Manifest.permission.POST_NOTIFICATIONS)
                                } else {
                                    model.alihkanPengingatAyat(inginAktif)
                                }
                            },
                        )
                    },
                )
                if (pengingatAyat) {
                    Text(
                        "Jam pengingat: ${"%02d".format(jamPengingat)}:00",
                        style = MaterialTheme.typography.labelMedium.merge(GayaAngkaTabular),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                    Slider(
                        value = jamPengingat.toFloat(),
                        onValueChange = { model.aturJamPengingat(it.toInt()) },
                        valueRange = 4f..21f,
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Kota Jadwal Sholat & Kiblat", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("$namaKota, ketuk untuk ubah lokasi") },
                    leadingContent = {
                        Icon(Icons.Rounded.Place, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable(onClick = bukaNusantara),
                )
            }
        }

        Spacer(Modifier.height(20.dp))
        Text(
            "Penyimpanan & Cadangan Data",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp),
        )
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
            Column {
                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Pembersihan Penyimpanan", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Cache sementara: $ukuranCache") },
                    leadingContent = {
                        Icon(Icons.Rounded.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable(enabled = !sedangProses) { tanyaBersihkan = true },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Ekspor Cadangan Data", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Simpan bookmark, riwayat, target, dan pengaturan ke JSON") },
                    leadingContent = {
                        Icon(Icons.Rounded.Upload, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable(enabled = !sedangProses) {
                        peluncurEkspor.launch("quranku_cadangan.json")
                    },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Impor Cadangan Data", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Pulihkan cadangan yang pernah diekspor") },
                    leadingContent = {
                        Icon(Icons.Rounded.Download, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable(enabled = !sedangProses) {
                        peluncurImpor.launch(arrayOf("application/json", "text/plain", "*/*"))
                    },
                )
            }
        }

        Spacer(Modifier.height(20.dp))
        Text(
            "Informasi & Komunitas",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp),
        )
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
            Column {
                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Tentang QuranKu & Tag Rilis", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Profil pengembang, daftar fitur, privasi, dan sumber data v1.4.0") },
                    leadingContent = {
                        Icon(Icons.Rounded.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable(onClick = bukaTentang),
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Beri Rating", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Nilai QuranKu di Google Play") },
                    leadingContent = {
                        Icon(Icons.Rounded.Star, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable {
                        val niatToko = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=id.nusantara.quran"))
                        try {
                            konteks.startActivity(niatToko)
                        } catch (tidakAda: ActivityNotFoundException) {
                            konteks.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(TAUTAN_PLAY_STORE)))
                        }
                    },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Berbagi Aplikasi", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Ajak keluarga dan sahabat membaca Al-Quran") },
                    leadingContent = {
                        Icon(Icons.Rounded.Share, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable {
                        val niatBagi = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(
                                Intent.EXTRA_TEXT,
                                "QuranKu — Al-Quran digital Nusantara gratis, tanpa iklan, dan bisa luring. " +
                                    "Unduh di: $TAUTAN_PLAY_STORE",
                            )
                        }
                        konteks.startActivity(Intent.createChooser(niatBagi, "Bagikan QuranKu"))
                    },
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                ListItem(
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    headlineContent = { Text("Donasi Pengembang", style = MaterialTheme.typography.titleSmall) },
                    supportingContent = { Text("Dukung pengembangan berkelanjutan lewat Trakteer") },
                    leadingContent = {
                        Icon(Icons.Rounded.Favorite, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingContent = {
                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null)
                    },
                    modifier = Modifier.clickable {
                        konteks.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(TAUTAN_DONASI)))
                    },
                )
            }
        }

        Spacer(Modifier.height(20.dp))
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
                    .padding(20.dp),
            ) {
                Column(Modifier.fillMaxWidth()) {
                    Text(
                        "Bantu QuranKu tetap gratis dan tanpa iklan",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                    )
                    Text(
                        "Dukungan seikhlasnya melalui Trakteer membantu pemeliharaan konten dan pengembangan fitur baru. Jazakumullah khairan.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.92f),
                        modifier = Modifier.padding(top = 8.dp),
                    )
                    Text(
                        TAUTAN_DONASI,
                        style = MaterialTheme.typography.labelLarge,
                        color = EmasTerang,
                        modifier = Modifier.padding(top = 10.dp),
                    )
                }
            }
        }
        Spacer(Modifier.height(20.dp))
    }

    if (dialogTarget) {
        var pilihan by remember(targetHarian) { mutableIntStateOf(targetHarian) }
        AlertDialog(
            onDismissRequest = { dialogTarget = false },
            title = { Text("Target Tilawah Harian") },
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
                        listOf(5, 10, 20, 30, 50).forEach { nilai ->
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
                    model.aturTargetHarian(pilihan)
                    dialogTarget = false
                }) { Text("Simpan") }
            },
            dismissButton = { TextButton(onClick = { dialogTarget = false }) { Text("Batal") } },
        )
    }

    if (dialogUkuran) {
        var uArab by remember(ukuranArab) { mutableIntStateOf(ukuranArab) }
        var uTerjemahan by remember(ukuranTerjemahan) { mutableIntStateOf(ukuranTerjemahan) }
        AlertDialog(
            onDismissRequest = { dialogUkuran = false },
            title = { Text("Ukuran Teks Mushaf") },
            text = {
                Column {
                    Text("Teks Arab: $uArab sp", style = MaterialTheme.typography.bodyMedium)
                    Slider(
                        value = uArab.toFloat(),
                        onValueChange = { uArab = it.toInt() },
                        valueRange = 22f..44f,
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("Terjemahan: $uTerjemahan sp", style = MaterialTheme.typography.bodyMedium)
                    Slider(
                        value = uTerjemahan.toFloat(),
                        onValueChange = { uTerjemahan = it.toInt() },
                        valueRange = 12f..24f,
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    model.aturUkuranTeks(uArab, uTerjemahan)
                    dialogUkuran = false
                }) { Text("Simpan") }
            },
            dismissButton = { TextButton(onClick = { dialogUkuran = false }) { Text("Batal") } },
        )
    }

    if (tanyaBersihkan) {
        AlertDialog(
            onDismissRequest = { tanyaBersihkan = false },
            title = { Text("Bersihkan Penyimpanan?") },
            text = {
                Text("Cache sementara ($ukuranCache) akan dihapus. Bookmark, riwayat, dan pengaturan Anda tetap aman.")
            },
            confirmButton = {
                TextButton(onClick = {
                    model.bersihkanPenyimpanan()
                    tanyaBersihkan = false
                }) { Text("Bersihkan") }
            },
            dismissButton = { TextButton(onClick = { tanyaBersihkan = false }) { Text("Batal") } },
        )
    }

    pesanStatus?.let { pesan ->
        AlertDialog(
            onDismissRequest = { model.tutupPesan() },
            title = { Text("QuranKu") },
            text = { Text(pesan) },
            confirmButton = { TextButton(onClick = { model.tutupPesan() }) { Text("OK") } },
        )
    }
}
