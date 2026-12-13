package id.nusantara.quran.inti.util

import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * Kalkulasi arah kiblat, jarak permukaan bumi menuju Ka'bah di Makkah,
 * pemetaan koordinat wilayah Indonesia, serta penamaan arah mata angin.
 */
object KompasKiblat {

    private const val LATITUD_KAABAH = 21.4225
    private const val LONGITUD_KAABAH = 39.8262
    private const val RADIUS_BUMI_KM = 6371.0

    /** Menghitung sudut arah kiblat (0-360 derajat dari Utara sejati). */
    fun arah(latitud: Double, longitud: Double): Double {
        val kaabahLat = Math.toRadians(LATITUD_KAABAH)
        val selisihBujur = Math.toRadians(LONGITUD_KAABAH - longitud)
        val latRad = Math.toRadians(latitud)
        return (
            Math.toDegrees(
                atan2(
                    sin(selisihBujur),
                    cos(latRad) * tan(kaabahLat) - sin(latRad) * cos(selisihBujur),
                ),
            ) + 360
            ) % 360
    }

    /** Menghitung jarak garis lingkar besar (Haversine) ke Ka'bah dalam kilometer. */
    fun jarakKilometer(latitud: Double, longitud: Double): Int {
        val dLat = Math.toRadians(LATITUD_KAABAH - latitud)
        val dLon = Math.toRadians(LONGITUD_KAABAH - longitud)
        val a = sin(dLat / 2).pow(2) +
            cos(Math.toRadians(latitud)) * cos(Math.toRadians(LATITUD_KAABAH)) * sin(dLon / 2).pow(2)
        val c = 2 * asin(sqrt(a.coerceIn(0.0, 1.0)))
        return (RADIUS_BUMI_KM * c).roundToInt()
    }

    /** Mengubah derajat kompas menjadi sebutan delapan arah mata angin Indonesia. */
    fun namaMataAngin(derajat: Float): String {
        val normal = ((derajat % 360f) + 360f) % 360f
        return when {
            normal < 22.5f || normal >= 337.5f -> "Utara"
            normal < 67.5f -> "Timur Laut"
            normal < 112.5f -> "Timur"
            normal < 157.5f -> "Tenggara"
            normal < 202.5f -> "Selatan"
            normal < 247.5f -> "Barat Daya"
            normal < 292.5f -> "Barat"
            else -> "Barat Laut"
        }
    }

    /** Selisih sudut bertanda paling pendek dari [dari] ke [ke] dalam rentang [-180, 180]. */
    fun bedaSudutBertanda(dari: Float, ke: Float): Float =
        ((ke - dari + 540f) % 360f) - 180f

    /** Memperkirakan koordinat geografis kota atau provinsi Indonesia berdasarkan ID MyQuran & nama kota. */
    fun koordinatDariKota(idKota: String, namaKota: String): Pair<Double, Double> {
        val namaKecil = namaKota.lowercase()
        val cocokNama = KOORDINAT_KOTA_UTAMA.entries.firstOrNull { namaKecil.contains(it.key) }?.value
        if (cocokNama != null) return cocokNama
        val kodeProvinsi = idKota.take(2)
        return KOORDINAT_PROVINSI[kodeProvinsi] ?: (-6.2088 to 106.8456)
    }

    private fun tan(nilai: Double) = sin(nilai) / cos(nilai)

    private val KOORDINAT_KOTA_UTAMA = mapOf(
        "jakarta" to (-6.2088 to 106.8456),
        "bandung" to (-6.9175 to 107.6191),
        "bekasi" to (-6.2383 to 106.9756),
        "bogor" to (-6.5971 to 106.8060),
        "depok" to (-6.4025 to 106.7942),
        "tangerang" to (-6.1783 to 106.6319),
        "semarang" to (-6.9667 to 110.4167),
        "surakarta" to (-7.5755 to 110.8243),
        "yogyakarta" to (-7.7956 to 110.3695),
        "surabaya" to (-7.2575 to 112.7521),
        "malang" to (-7.9666 to 112.6326),
        "banyuwangi" to (-8.2192 to 114.3691),
        "denpasar" to (-8.6705 to 115.2126),
        "mataram" to (-8.5833 to 116.1167),
        "kupang" to (-10.1772 to 123.6070),
        "banda aceh" to (5.5483 to 95.3238),
        "medan" to (3.5952 to 98.6722),
        "padang" to (-0.9471 to 100.4172),
        "pekanbaru" to (0.5071 to 101.4478),
        "batam" to (1.0456 to 104.0305),
        "jambi" to (-1.6101 to 103.6131),
        "bengkulu" to (-3.7928 to 102.2608),
        "palembang" to (-2.9761 to 104.7754),
        "pangkal pinang" to (-2.1316 to 106.1169),
        "bandar lampung" to (-5.4292 to 105.2619),
        "pontianak" to (-0.0263 to 109.3425),
        "banjarmasin" to (-3.3186 to 114.5944),
        "palangkaraya" to (-2.2136 to 113.9108),
        "samarinda" to (-0.5022 to 117.1536),
        "balikpapan" to (-1.2379 to 116.8529),
        "tarakan" to (3.3274 to 117.5785),
        "makassar" to (-5.1477 to 119.4327),
        "manado" to (1.4748 to 124.8421),
        "palu" to (-0.8917 to 119.8707),
        "kendari" to (-3.9985 to 122.5129),
        "gorontalo" to (0.5435 to 123.0568),
        "ambon" to (-3.6954 to 128.1814),
        "ternate" to (0.7893 to 127.3637),
        "jayapura" to (-2.5916 to 140.6690),
        "merauke" to (-8.4932 to 140.4018),
        "sorong" to (-0.8762 to 131.2558),
    )

    private val KOORDINAT_PROVINSI = mapOf(
        "01" to (4.6951 to 96.7494),
        "02" to (2.1154 to 99.5451),
        "03" to (-0.7399 to 100.8000),
        "04" to (0.2933 to 101.7068),
        "05" to (1.0456 to 104.0305),
        "06" to (-1.4852 to 102.4381),
        "07" to (-3.5778 to 102.3464),
        "08" to (-3.3194 to 103.9144),
        "09" to (-2.7411 to 106.4406),
        "10" to (-4.5586 to 105.4068),
        "11" to (-6.4058 to 106.0640),
        "12" to (-6.9175 to 107.6191),
        "13" to (-6.2088 to 106.8456),
        "14" to (-7.1510 to 110.1403),
        "15" to (-7.7956 to 110.3695),
        "16" to (-7.5361 to 112.2384),
        "17" to (-8.4095 to 115.1889),
        "18" to (-8.6529 to 117.3616),
        "19" to (-8.6574 to 121.0794),
        "20" to (-0.2788 to 111.4753),
        "21" to (-3.0926 to 115.2838),
        "22" to (-1.6815 to 113.3824),
        "23" to (0.5387 to 116.4194),
        "24" to (3.0731 to 116.0414),
        "25" to (0.6999 to 122.4467),
        "26" to (-3.6688 to 119.9741),
        "27" to (-4.1449 to 122.1746),
        "28" to (-1.4300 to 121.4456),
        "29" to (0.6247 to 123.9750),
        "30" to (-2.8442 to 119.2321),
        "31" to (-3.2385 to 130.1453),
        "32" to (1.5710 to 127.8088),
        "33" to (-4.2699 to 138.0804),
        "34" to (-1.3361 to 133.1747),
    )
}
