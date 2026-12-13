package id.nusantara.quran.fitur.nusantara

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.location.LocationManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import id.nusantara.quran.data.lokal.PengaturanAplikasi
import id.nusantara.quran.data.lokal.SumberDataLokal
import id.nusantara.quran.data.repositori.RepositoriSholat
import id.nusantara.quran.domain.model.ModelKota
import id.nusantara.quran.domain.model.ModelWaktuSholat
import id.nusantara.quran.fitur.sholat.PenjadwalAzan
import id.nusantara.quran.inti.util.KompasKiblat
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Model tampilan Ruang Nusantara: jadwal sholat 7 waktu per kota,
 * koordinat kiblat presisi, waktu sholat berikutnya, dan saklar pengingat azan.
 */
@HiltViewModel
class ModelTampilanNusantara @Inject constructor(
    @ApplicationContext private val konteks: Context,
    private val sumber: SumberDataLokal,
    private val repositoriSholat: RepositoriSholat,
    private val pengaturan: PengaturanAplikasi,
) : ViewModel() {

    private val _jadwal = MutableStateFlow(ModelWaktuSholat())
    val jadwal: StateFlow<ModelWaktuSholat> = _jadwal.asStateFlow()

    private val _sholatBerikutnya = MutableStateFlow<Triple<String, String, Long>?>(null)
    val sholatBerikutnya: StateFlow<Triple<String, String, Long>?> = _sholatBerikutnya.asStateFlow()

    private val _semuaKota = MutableStateFlow<List<ModelKota>>(emptyList())
    val semuaKota: StateFlow<List<ModelKota>> = _semuaKota.asStateFlow()

    private val _pesanLokasi = MutableStateFlow<String?>(null)
    val pesanLokasi: StateFlow<String?> = _pesanLokasi.asStateFlow()

    /** Kota terpilih: pasangan id dan nama. */
    val kotaTerpilih: StateFlow<Pair<String, String>> = combine(
        pengaturan.idKota, pengaturan.namaKota,
    ) { id, nama -> id to nama }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), "1301" to "Kota Jakarta")

    /** Koordinat untuk perhitungan arah kiblat. */
    val koordinat: StateFlow<Pair<Double, Double>> = combine(
        pengaturan.latitud, pengaturan.longitud,
    ) { lat, lng -> lat to lng }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), -6.2088 to 106.8456)

    val pengingatAzan = pengaturan.pengingatAzan.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), false,
    )

    init {
        viewModelScope.launch {
            _semuaKota.value = sumber.daftarKota()
            muatJadwal()
        }
        viewModelScope.launch {
            while (true) {
                _sholatBerikutnya.value = repositoriSholat.sholatBerikutnya(_jadwal.value)
                delay(30_000)
            }
        }
    }

    /** Memuat ulang jadwal sholat sesuai kota terpilih. */
    fun muatJadwal() {
        viewModelScope.launch {
            val (idKota, _) = kotaTerpilih.first()
            val waktu = repositoriSholat.jadwalHariIni(idKota)
            _jadwal.value = waktu
            _sholatBerikutnya.value = repositoriSholat.sholatBerikutnya(waktu)
        }
    }

    /** Mengganti kota lalu memperbarui koordinat kiblat, jadwal sholat, dan alarm azan. */
    fun pilihKota(kota: ModelKota) {
        viewModelScope.launch {
            pengaturan.aturKota(kota.id, kota.nama)
            val (lat, lng) = KompasKiblat.koordinatDariKota(kota.id, kota.nama)
            pengaturan.aturKoordinat(lat, lng)
            muatJadwal()
            _pesanLokasi.value = "Jadwal dan kiblat diperbarui untuk ${kota.nama}"
            if (pengaturan.pengingatAzan.first()) {
                PenjadwalAzan.jadwalkan(konteks, repositoriSholat.jadwalHariIni(kota.id))
            }
        }
    }

    /** Menyalakan atau mematikan pengingat azan. */
    fun alihkanPengingatAzan(aktif: Boolean) {
        viewModelScope.launch {
            pengaturan.aturPengingatAzan(aktif)
            if (aktif) {
                val (idKota, _) = kotaTerpilih.first()
                PenjadwalAzan.jadwalkan(konteks, repositoriSholat.jadwalHariIni(idKota))
            } else {
                PenjadwalAzan.batalkan(konteks)
            }
        }
    }

    /** Mencari kota berdasarkan potongan nama. */
    fun cariKota(kata: String): List<ModelKota> {
        val daftar = _semuaKota.value
        if (kata.isBlank()) return daftar
        val kunci = kata.trim().lowercase()
        return daftar.filter { it.nama.lowercase().contains(kunci) }
    }

    /** Memakai lokasi GPS/jaringan perangkat paling akurat sebagai titik hitung kiblat. */
    @SuppressLint("MissingPermission")
    fun pakaiLokasiPerangkat() {
        val pengelola = konteks.getSystemService(LocationManager::class.java)
        if (pengelola == null) {
            _pesanLokasi.value = "Layanan lokasi perangkat tidak tersedia."
            return
        }
        val penyedia = listOf(
            LocationManager.GPS_PROVIDER,
            LocationManager.NETWORK_PROVIDER,
            LocationManager.PASSIVE_PROVIDER,
        )
        var terbaik: Location? = null
        for (nama in penyedia) {
            val lokasi = runCatching { pengelola.getLastKnownLocation(nama) }.getOrNull()
            if (lokasi != null && (terbaik == null || lokasi.accuracy < terbaik.accuracy)) {
                terbaik = lokasi
            }
        }
        if (terbaik != null) {
            viewModelScope.launch {
                pengaturan.aturKoordinat(terbaik.latitude, terbaik.longitude)
                _pesanLokasi.value = "Titik GPS berhasil dikalibrasi (${"%.2f".format(terbaik.latitude)}, ${"%.2f".format(terbaik.longitude)})"
            }
        } else {
            val (_, namaKota) = kotaTerpilih.value
            _pesanLokasi.value = "Sinyal GPS belum tersedia; memakai koordinat wilayah $namaKota."
        }
    }

    fun bersihkanPesanLokasi() {
        _pesanLokasi.value = null
    }
}
