package id.nusantara.quran.fitur.pencarian

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.nusantara.quran.data.lokal.SumberDataLokal
import id.nusantara.quran.domain.model.ModelAyat
import id.nusantara.quran.domain.model.ModelSurah
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Model tampilan pencarian ayat dengan jeda ketik, resolusi nama surah, dan batas hasil. */
@OptIn(FlowPreview::class)
@HiltViewModel
class ModelTampilanPencarian @Inject constructor(private val sumber: SumberDataLokal) : ViewModel() {

    private val _kataKunci = MutableStateFlow("")
    val kataKunci: StateFlow<String> = _kataKunci.asStateFlow()

    private val _hasil = MutableStateFlow<List<ModelAyat>>(emptyList())
    val hasil: StateFlow<List<ModelAyat>> = _hasil.asStateFlow()

    private val _sedangMencari = MutableStateFlow(false)
    val sedangMencari: StateFlow<Boolean> = _sedangMencari.asStateFlow()

    private var petaNamaSurah: Map<Int, ModelSurah> = emptyMap()

    init {
        viewModelScope.launch {
            petaNamaSurah = sumber.daftarSurah().associateBy { it.nomor }
        }
        viewModelScope.launch {
            _kataKunci.debounce(300).collect { kata ->
                val kunci = kata.trim()
                if (kunci.length < 3) {
                    _hasil.value = emptyList()
                    _sedangMencari.value = false
                    return@collect
                }
                _sedangMencari.value = true
                val semua = sumber.semuaAyat()
                val kunciKecil = kunci.lowercase()
                _hasil.value = semua.asSequence()
                    .filter {
                        it.terjemahan.lowercase().contains(kunciKecil) || it.arab.contains(kunci)
                    }
                    .take(60)
                    .toList()
                _sedangMencari.value = false
            }
        }
    }

    /** Memperbarui kata kunci pencarian. */
    fun ketik(kata: String) {
        _kataKunci.value = kata
    }

    /** Mengambil nama Latin surah untuk label hasil pencarian. */
    fun namaSurah(nomor: Int): String = petaNamaSurah[nomor]?.namaLatin ?: "Surah $nomor"
}
