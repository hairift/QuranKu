package id.nusantara.quran.fitur.nusantara

import android.Manifest
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import id.nusantara.quran.R
import id.nusantara.quran.inti.ui.tema.EmasSakral
import id.nusantara.quran.inti.ui.tema.EmasTerang
import id.nusantara.quran.inti.ui.tema.GayaAngkaTabular
import id.nusantara.quran.inti.ui.tema.HijauZamrud
import id.nusantara.quran.inti.ui.tema.HijauZamrudTua
import id.nusantara.quran.inti.util.KompasKiblat
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Ruang Nusantara: Kompas Kiblat presisi bebas lompatan 360 derajat berdesain Putih-Hijau,
 * kalibrasi GPS atau kota terpilih, dan jadwal sholat 7 waktu harian.
 */
@Composable
fun TampilanNusantara(
    modifier: Modifier = Modifier,
    onKembali: () -> Unit = {},
    model: ModelTampilanNusantara = hiltViewModel(),
) {
    val konteks = LocalContext.current
    val jadwal by model.jadwal.collectAsState()
    val sholatBerikutnya by model.sholatBerikutnya.collectAsState()
    val kotaTerpilih by model.kotaTerpilih.collectAsState()
    val koordinat by model.koordinat.collectAsState()
    val pengingatAzan by model.pengingatAzan.collectAsState()
    val pesanLokasi by model.pesanLokasi.collectAsState()
    var tampilPilihKota by remember { mutableStateOf(false) }

    LaunchedEffect(pesanLokasi) {
        pesanLokasi?.let {
            Toast.makeText(konteks, it, Toast.LENGTH_SHORT).show()
            model.bersihkanPesanLokasi()
        }
    }

    // Akumulator sudut kontinu agar tidak berputar terbalik 358 derajat saat melewati Utara (0/360).
    var sudutKontinu by remember { mutableFloatStateOf(0f) }
    var sensorTersedia by remember { mutableStateOf(true) }
    val sensorManager = remember { konteks.getSystemService(SensorManager::class.java) }
    DisposableEffect(sensorManager) {
        val sensor = sensorManager?.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
            ?: sensorManager?.getDefaultSensor(Sensor.TYPE_GEOMAGNETIC_ROTATION_VECTOR)
        sensorTersedia = sensor != null
        val pendengar = object : SensorEventListener {
            override fun onSensorChanged(peristiwa: SensorEvent) {
                val matriks = FloatArray(9)
                val orientasi = FloatArray(3)
                SensorManager.getRotationMatrixFromVector(matriks, peristiwa.values)
                SensorManager.getOrientation(matriks, orientasi)
                val baru = ((Math.toDegrees(orientasi[0].toDouble()) + 360) % 360).toFloat()
                val sekarangNormal = ((sudutKontinu % 360f) + 360f) % 360f
                val delta = KompasKiblat.bedaSudutBertanda(sekarangNormal, baru)
                sudutKontinu += delta
            }

            override fun onAccuracyChanged(sensor: Sensor?, akurasi: Int) = Unit
        }
        sensor?.let { sensorManager.registerListener(pendengar, it, SensorManager.SENSOR_DELAY_GAME) }
        onDispose { sensorManager?.unregisterListener(pendengar) }
    }

    val arahPonselKontinu by animateFloatAsState(
        targetValue = sudutKontinu,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 120f),
        label = "jarumKompas",
    )
    val arahPonselNormal = ((arahPonselKontinu % 360f) + 360f) % 360f

    val arahKiblat = KompasKiblat.arah(koordinat.first, koordinat.second)
    val jarakKm = KompasKiblat.jarakKilometer(koordinat.first, koordinat.second)
    val sebutanKiblat = KompasKiblat.namaMataAngin(arahKiblat.toFloat())
    val sebutanHadap = KompasKiblat.namaMataAngin(arahPonselNormal)
    val formatAngka = remember { NumberFormat.getNumberInstance(Locale("id", "ID")) }

    val peluncurLokasi = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions(),
    ) { hasil ->
        if (hasil.values.any { it }) {
            model.pakaiLokasiPerangkat()
        } else {
            Toast.makeText(
                konteks,
                "Izin lokasi ditolak; arah kiblat memakai koordinat ${kotaTerpilih.second}.",
                Toast.LENGTH_SHORT,
            ).show()
        }
    }

    val peluncurIzinNotifikasi = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { diberikan ->
        if (diberikan) {
            model.alihkanPengingatAzan(true)
        } else {
            Toast.makeText(
                konteks,
                "Izin notifikasi diperlukan agar pengingat azan dapat berbunyi.",
                Toast.LENGTH_SHORT,
            ).show()
        }
    }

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
            Column(Modifier.weight(1f)) {
                Text("Sholat & Kiblat", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "${kotaTerpilih.second}, Kompas Kiblat dan Jadwal Harian",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // Banner Ka'bah dengan aset foto luring dan info jarak Makkah.
        Spacer(Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(colors = listOf(HijauZamrudTua, HijauZamrud))),
            ) {
                Image(
                    painter = painterResource(R.drawable.foto_kaabah_banner),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    alpha = 0.22f,
                    modifier = Modifier.matchParentSize(),
                )
                Row(
                    Modifier.fillMaxWidth().padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_kaabah),
                        contentDescription = "Ikon Ka'bah",
                        modifier = Modifier.size(54.dp),
                    )
                    Column(Modifier.weight(1f).padding(start = 14.dp)) {
                        Text(
                            "Baitullah, Makkah Al-Mukarramah",
                            style = MaterialTheme.typography.labelMedium,
                            color = EmasTerang,
                        )
                        Text(
                            "Kiblat ${arahKiblat.roundToInt()}° ($sebutanKiblat)",
                            style = MaterialTheme.typography.titleMedium.merge(GayaAngkaTabular),
                            color = Color.White,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                        Text(
                            "Jarak garis lurus ${formatAngka.format(jarakKm)} km ke Makkah",
                            style = MaterialTheme.typography.bodySmall.merge(GayaAngkaTabular),
                            color = Color.White.copy(alpha = 0.90f),
                            modifier = Modifier.padding(top = 2.dp),
                        )
                    }
                }
            }
        }

        // Kartu Kompas Kiblat Utama berlatar Putih Murni.
        Spacer(Modifier.height(14.dp))
        Surface(
            Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
            Column(
                Modifier.fillMaxWidth().padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                    ) {
                        Column(
                            Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                "Arah Hadap",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                "${arahPonselNormal.roundToInt()}° $sebutanHadap",
                                style = MaterialTheme.typography.titleSmall.merge(GayaAngkaTabular),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(top = 2.dp),
                            )
                        }
                    }
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                    ) {
                        Column(
                            Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                "Arah Kiblat",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                            Text(
                                "${arahKiblat.roundToInt()}° $sebutanKiblat",
                                style = MaterialTheme.typography.titleSmall.merge(GayaAngkaTabular),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(top = 2.dp),
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                val selisih = abs(KompasKiblat.bedaSudutBertanda(arahPonselNormal, arahKiblat.toFloat()))
                val tepatKiblat = selisih < 6f

                KompasVisual(
                    arahPonsel = arahPonselKontinu,
                    arahKiblat = arahKiblat.toFloat(),
                    tepatKiblat = tepatKiblat,
                    modifier = Modifier.padding(vertical = 6.dp),
                )

                Spacer(Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (tepatKiblat) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(
                        1.dp,
                        if (tepatKiblat) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                    ),
                ) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            if (tepatKiblat) Icons.Rounded.CheckCircle else Icons.Rounded.Explore,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            when {
                                !sensorTersedia -> "Sensor magnetik tidak terdeteksi; kiblat dihitung dari Utara sejati"
                                tepatKiblat -> "Perangkat sudah menghadap tepat ke arah Kiblat"
                                else -> "Sejajarkan ikon Ka'bah dan jarum emas ke penanda atas"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = if (tepatKiblat) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        val izinAda = ContextCompat.checkSelfPermission(
                            konteks, Manifest.permission.ACCESS_FINE_LOCATION,
                        ) == PackageManager.PERMISSION_GRANTED
                        if (izinAda) {
                            model.pakaiLokasiPerangkat()
                        } else {
                            peluncurLokasi.launch(
                                arrayOf(
                                    Manifest.permission.ACCESS_FINE_LOCATION,
                                    Manifest.permission.ACCESS_COARSE_LOCATION,
                                ),
                            )
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                ) {
                    Icon(
                        Icons.Rounded.MyLocation,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Kalibrasi GPS (${"%.2f".format(koordinat.first)}, ${"%.2f".format(koordinat.second)})",
                        style = MaterialTheme.typography.labelLarge.merge(GayaAngkaTabular),
                    )
                }
            }
        }

        // Kartu jadwal sholat 7 waktu harian.
        Spacer(Modifier.height(16.dp))
        Surface(
            Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
            Column(Modifier.padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(40.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                    Column(Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("Jadwal Sholat Harian", style = MaterialTheme.typography.titleMedium)
                        Text(
                            kotaTerpilih.second,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    OutlinedButton(
                        onClick = { tampilPilihKota = true },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    ) {
                        Icon(Icons.Rounded.Place, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Ganti Kota", style = MaterialTheme.typography.labelMedium)
                    }
                }

                Spacer(Modifier.height(14.dp))
                val daftarLengkap = jadwal.sebagaiDaftarLengkap()
                val namaBerikutnya = sholatBerikutnya?.first
                daftarLengkap.forEachIndexed { indeks, (nama, jam) ->
                    val sedangBerikutnya = nama == namaBerikutnya
                    val wajib = nama !in listOf("Imsak", "Terbit")
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (sedangBerikutnya) MaterialTheme.colorScheme.primaryContainer
                        else Color.Transparent,
                    ) {
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp, horizontal = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    nama,
                                    style = if (sedangBerikutnya || wajib) MaterialTheme.typography.titleSmall
                                    else MaterialTheme.typography.bodyMedium,
                                    color = when {
                                        sedangBerikutnya -> MaterialTheme.colorScheme.onPrimaryContainer
                                        wajib -> MaterialTheme.colorScheme.onSurface
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                )
                                if (sedangBerikutnya) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(start = 8.dp),
                                    ) {
                                        Text(
                                            "Berikutnya",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        )
                                    }
                                }
                            }
                            Text(
                                jam,
                                style = MaterialTheme.typography.titleSmall.merge(GayaAngkaTabular),
                                color = when {
                                    sedangBerikutnya -> MaterialTheme.colorScheme.primary
                                    wajib -> MaterialTheme.colorScheme.onSurface
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                },
                            )
                        }
                    }
                    if (indeks < daftarLengkap.lastIndex && !sedangBerikutnya) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                    }
                }

                Spacer(Modifier.height(14.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                ) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            Icons.Rounded.NotificationsActive,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                        Column(Modifier.weight(1f).padding(start = 12.dp)) {
                            Text("Pengingat Azan Otomatis", style = MaterialTheme.typography.titleSmall)
                            Text(
                                "Bunyikan notifikasi azan setiap masuk waktu sholat wajib",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Switch(
                            checked = pengingatAzan,
                            onCheckedChange = { inginAktif ->
                                if (inginAktif && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    val izin = ContextCompat.checkSelfPermission(
                                        konteks, Manifest.permission.POST_NOTIFICATIONS,
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (izin) model.alihkanPengingatAzan(true)
                                    else peluncurIzinNotifikasi.launch(Manifest.permission.POST_NOTIFICATIONS)
                                } else {
                                    model.alihkanPengingatAzan(inginAktif)
                                }
                            },
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(24.dp))
    }

    if (tampilPilihKota) {
        DialogPilihKota(model = model, onTutup = { tampilPilihKota = false })
    }
}

/**
 * Visual kompas berlapis dengan spasi huruf bersih (tanpa tumpang tindih segitiga Utara),
 * skala derajat per 5 derajat, jarum tombak emas sakral, dan lencana Ka'bah di sudut kiblat.
 */
@Composable
private fun KompasVisual(
    arahPonsel: Float,
    arahKiblat: Float,
    tepatKiblat: Boolean,
    modifier: Modifier = Modifier,
) {
    val warnaUtama = MaterialTheme.colorScheme.primary
    val warnaGaris = MaterialTheme.colorScheme.outline
    val warnaTinta = MaterialTheme.colorScheme.onSurface
    val warnaRedup = MaterialTheme.colorScheme.onSurfaceVariant
    val density = LocalDensity.current.density

    Box(modifier.size(292.dp), contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(R.drawable.ic_kompas_piringan),
            contentDescription = "Piringan mata angin kompas",
            modifier = Modifier
                .size(248.dp)
                .rotate(-arahPonsel),
        )

        Canvas(Modifier.fillMaxSize()) {
            val pusat = Offset(size.width / 2f, size.height / 2f)
            val radiusLuar = size.minDimension / 2f - 10f

            if (tepatKiblat) {
                drawCircle(
                    color = warnaUtama.copy(alpha = 0.14f),
                    radius = radiusLuar + 6f,
                    center = pusat,
                )
            }
            drawCircle(
                color = if (tepatKiblat) warnaUtama else warnaUtama.copy(alpha = 0.35f),
                radius = radiusLuar,
                center = pusat,
                style = Stroke(width = if (tepatKiblat) 5f else 2.5f),
            )

            rotate(-arahPonsel, pusat) {
                for (derajat in 0 until 360 step 5) {
                    val sudutRad = Math.toRadians((derajat - 90).toDouble())
                    val utama = derajat % 90 == 0
                    val sedang = derajat % 30 == 0
                    val panjang = when {
                        utama -> 15f
                        sedang -> 11f
                        else -> 6f
                    }
                    val awal = Offset(
                        pusat.x + (radiusLuar - 16f - panjang) * cos(sudutRad).toFloat(),
                        pusat.y + (radiusLuar - 16f - panjang) * sin(sudutRad).toFloat(),
                    )
                    val akhir = Offset(
                        pusat.x + (radiusLuar - 16f) * cos(sudutRad).toFloat(),
                        pusat.y + (radiusLuar - 16f) * sin(sudutRad).toFloat(),
                    )
                    drawLine(
                        color = when {
                            derajat == 0 -> EmasSakral
                            utama -> warnaUtama
                            sedang -> warnaTinta.copy(alpha = 0.55f)
                            else -> warnaGaris
                        },
                        start = awal,
                        end = akhir,
                        strokeWidth = when {
                            utama -> 4f
                            sedang -> 2.4f
                            else -> 1.2f
                        },
                    )
                }
            }

            // Penanda bidik atas statis.
            val jalurSegitiga = Path().apply {
                moveTo(pusat.x, 1f)
                lineTo(pusat.x - 12f, 17f)
                lineTo(pusat.x + 12f, 17f)
                close()
            }
            drawPath(
                path = jalurSegitiga,
                color = if (tepatKiblat) warnaUtama else EmasSakral,
            )
        }

        Image(
            painter = painterResource(R.drawable.ic_kompas_jarum_kiblat),
            contentDescription = "Jarum penunjuk kiblat",
            modifier = Modifier
                .size(220.dp)
                .rotate(arahKiblat - arahPonsel),
        )

        val delapanPenjuru = listOf(
            "U" to 0f,
            "TL" to 45f,
            "T" to 90f,
            "TG" to 135f,
            "S" to 180f,
            "BD" to 225f,
            "B" to 270f,
            "BL" to 315f,
        )
        delapanPenjuru.forEach { (kode, sudutDasar) ->
            val sudut = Math.toRadians((sudutDasar - arahPonsel - 90f).toDouble())
            val utama = kode.length == 1
            val jarakPiksel = (if (utama) 91.dp else 90.dp).value * density
            Text(
                text = kode,
                color = when {
                    kode == "U" -> warnaUtama
                    utama -> warnaTinta
                    else -> warnaRedup
                },
                style = if (utama) {
                    MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                } else {
                    MaterialTheme.typography.labelSmall
                },
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset {
                        IntOffset(
                            (cos(sudut) * jarakPiksel).toInt(),
                            (sin(sudut) * jarakPiksel).toInt(),
                        )
                    },
            )
        }

        val sudutKiblatRad = Math.toRadians((arahKiblat - arahPonsel - 90f).toDouble())
        val jarakIkonKaabah = 122.dp.value * density
        Image(
            painter = painterResource(R.drawable.ic_kaabah),
            contentDescription = "Arah Ka'bah",
            modifier = Modifier
                .size(34.dp)
                .align(Alignment.Center)
                .offset {
                    IntOffset(
                        (cos(sudutKiblatRad) * jarakIkonKaabah).toInt(),
                        (sin(sudutKiblatRad) * jarakIkonKaabah).toInt(),
                    )
                },
        )
    }
}

/** Dialog pencarian dan pemilihan 518 kota/kabupaten Indonesia. */
@Composable
private fun DialogPilihKota(model: ModelTampilanNusantara, onTutup: () -> Unit) {
    var kata by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onTutup,
        title = { Text("Pilih Kota atau Kabupaten") },
        text = {
            Column {
                OutlinedTextField(
                    value = kata,
                    onValueChange = { kata = it },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    placeholder = { Text("Ketik nama kota…") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth(),
                )
                LazyColumn(Modifier.height(320.dp).padding(top = 8.dp)) {
                    items(model.cariKota(kata).take(60), key = { it.id }) { kota ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .clickable {
                                    model.pilihKota(kota)
                                    onTutup()
                                }
                                .padding(vertical = 12.dp, horizontal = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                kota.nama,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(start = 10.dp),
                            )
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onTutup) { Text("Tutup") } },
    )
}
