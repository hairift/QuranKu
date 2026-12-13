package id.nusantara.quran

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import dagger.hilt.android.AndroidEntryPoint
import id.nusantara.quran.data.lokal.PengaturanAplikasi
import id.nusantara.quran.inti.navigasi.GrafNavigasi
import id.nusantara.quran.inti.ui.tema.HijauLatarMalam
import id.nusantara.quran.inti.ui.tema.PutihMurni
import id.nusantara.quran.inti.ui.tema.TemaNusantara
import javax.inject.Inject

/** Aktivitas utama dengan satu alur Compose dan pewarnaan bilah sistem selaras tema. */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var pengaturan: PengaturanAplikasi

    override fun onCreate(keadaan: Bundle?) {
        super.onCreate(keadaan)
        setContent {
            val gelap by pengaturan.temaGelap.collectAsState(initial = false)
            val tampilan = LocalView.current
            if (!tampilan.isInEditMode) {
                SideEffect {
                    val jendela = (tampilan.context as Activity).window
                    val warnaBilah = if (gelap) HijauLatarMalam else PutihMurni
                    @Suppress("DEPRECATION")
                    jendela.statusBarColor = warnaBilah.toArgb()
                    @Suppress("DEPRECATION")
                    jendela.navigationBarColor = warnaBilah.toArgb()
                    val pengontrol = WindowCompat.getInsetsController(jendela, tampilan)
                    pengontrol.isAppearanceLightStatusBars = !gelap
                    pengontrol.isAppearanceLightNavigationBars = !gelap
                }
            }
            TemaNusantara(gelap = gelap) {
                Surface(color = Color.Transparent) {
                    GrafNavigasi()
                }
            }
        }
    }
}
