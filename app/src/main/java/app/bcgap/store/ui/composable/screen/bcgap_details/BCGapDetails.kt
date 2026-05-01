package app.bcgap.store.ui.composable.screen.bcgap_details

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.currentComposer
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import app.bcgap.store.ui.viewmodel.BCGapDetailsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun BCGapDetailsScreen(
    url: String,
    modifier: Modifier = Modifier,
    viewModel: BCGapDetailsViewModel = koinViewModel()
) {
    val context = LocalContext.current

    val isConnected by viewModel.connectionState.collectAsState()
    val bCGapDetails by viewModel.bCGapDetailsState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.updateBCGapDetails(context)
    }

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        if (bCGapDetails != null) {
            bCGapDetails!!.invoke(
                null,
                url,
                isConnected,
                currentComposer,
                0
            )
        } else {
            CircularProgressIndicator()
        }
    }
}