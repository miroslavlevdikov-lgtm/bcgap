package app.bcgap.store.ui.composable.screen.bcgap_prep

import android.os.Build
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import app.bcgap.store.data.repository.BCGapUrlState
import app.bcgap.store.ui.viewmodel.BCGapPrepViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun BCGapPrepScreen(
    modifier: Modifier = Modifier,
    viewModel: BCGapPrepViewModel = koinViewModel(),
    onNavigateToWebview: (url: String) -> Unit,
    onFallbackNavigation: () -> Unit,
) {
    val bCGapUrlState by viewModel.bCGapUrlState.collectAsState()

    LaunchedEffect(Unit) {
        if (checkIfItIsEmulator()) {
            onFallbackNavigation()
        }
    }

    LaunchedEffect(bCGapUrlState) {
        when (bCGapUrlState) {
            BCGapUrlState.NoUrl, BCGapUrlState.Loading -> Unit
            BCGapUrlState.Denied -> onFallbackNavigation()
            is BCGapUrlState.Present -> onNavigateToWebview((bCGapUrlState as BCGapUrlState.Present).url)
        }
    }

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator()
    }
}

private fun checkIfItIsEmulator(): Boolean {
    return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
            || Build.FINGERPRINT.startsWith("generic")
            || Build.FINGERPRINT.startsWith("unknown")
            || Build.HARDWARE.contains("goldfish")
            || Build.HARDWARE.contains("ranchu")
            || Build.MODEL.contains("google_sdk")
            || Build.MODEL.contains("Emulator")
            || Build.MODEL.contains("Android SDK built for x86")
            || Build.MANUFACTURER.contains("Genymotion")
            || Build.PRODUCT.contains("sdk_google")
            || Build.PRODUCT.contains("google_sdk")
            || Build.PRODUCT.contains("sdk")
            || Build.PRODUCT.contains("sdk_x86")
            || Build.PRODUCT.contains("sdk_gphone64_arm64")
            || Build.PRODUCT.contains("vbox86p")
            || Build.PRODUCT.contains("emulator")
            || Build.PRODUCT.contains("simulator");
}