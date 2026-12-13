package id.nusantara.quran.inti.ui.tema

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** Skema warna terang berlandaskan Putih Murni (#FFFFFF) dan Hijau Zamrud (#0A6B4E). */
private val SkemaTerang = lightColorScheme(
    primary = HijauZamrud,
    onPrimary = PutihMurni,
    primaryContainer = HijauMintLembut,
    onPrimaryContainer = HijauZamrudTua,
    secondary = HijauZamrudCerah,
    onSecondary = PutihMurni,
    secondaryContainer = PutihMint,
    onSecondaryContainer = HijauZamrudTua,
    tertiary = EmasSakral,
    onTertiary = PutihMurni,
    background = PutihMurni,
    onBackground = TintaUtama,
    surface = PutihPermukaan,
    onSurface = TintaUtama,
    surfaceVariant = PutihMint,
    onSurfaceVariant = TintaRedup,
    surfaceTint = Color.Transparent,
    outline = GarisHijauHalus,
    outlineVariant = GarisHijauHalus,
    error = MerahPeringatan,
)

/** Skema warna gelap bernuansa malam hutan zamrud yang nyaman dan bebas silau. */
private val SkemaGelap = darkColorScheme(
    primary = HijauMalam,
    onPrimary = HijauLatarMalam,
    primaryContainer = HijauZamrudTua,
    onPrimaryContainer = HijauMalam,
    secondary = HijauZamrudCerah,
    onSecondary = PutihMurni,
    secondaryContainer = PermukaanMalamNaik,
    onSecondaryContainer = TintaMalam,
    tertiary = EmasTerang,
    onTertiary = HijauLatarMalam,
    background = HijauLatarMalam,
    onBackground = TintaMalam,
    surface = PermukaanMalam,
    onSurface = TintaMalam,
    surfaceVariant = PermukaanMalamNaik,
    onSurfaceVariant = TintaMalamRedup,
    surfaceTint = Color.Transparent,
    outline = GarisMalam,
    outlineVariant = GarisMalam,
)

/** Tema utama QuranKu dengan sistem warna Putih-Hijau dan tipografi Material 3. */
@Composable
fun TemaNusantara(gelap: Boolean, isi: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (gelap) SkemaGelap else SkemaTerang,
        typography = TipografiQuranKu,
        content = isi,
    )
}
