package app.bcgap.store.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    // Primary
    primary = OceanBlue,
    onPrimary = Color.White,
    primaryContainer = OceanBlueContainer,
    onPrimaryContainer = DeepNavy,

    // Secondary
    secondary = SoftTeal,
    onSecondary = Color.White,
    secondaryContainer = SoftTealContainer,
    onSecondaryContainer = DeepNavy,

    // Tertiary
    tertiary = WarmTerracotta,
    onTertiary = Color.White,
    tertiaryContainer = WarmTerracottaContainer,
    onTertiaryContainer = DeepNavy,

    // Error
    error = SoftRed,
    onError = Color.White,
    errorContainer = SoftRedContainer,
    onErrorContainer = DeepNavy,

    // Background / Surface
    background = CreamWhite,
    onBackground = DeepNavy,

    surface = CreamWhite,
    onSurface = DeepNavy,

    surfaceVariant = LightGrayBeige,
    onSurfaceVariant = SlateGray,

    // Outline
    outline = MediumGray
)

@Composable
fun BCGapTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}