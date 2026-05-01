package app.bcgap.store

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import app.bcgap.store.ui.composable.approot.BCGapApp
import app.bcgap.store.ui.theme.BCGapTheme
import app.bcgap.store.ui.theme.OceanBlue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(OceanBlue.toArgb()))
        setContent {
            BCGapTheme {
                BCGapApp()
            }
        }
    }
}