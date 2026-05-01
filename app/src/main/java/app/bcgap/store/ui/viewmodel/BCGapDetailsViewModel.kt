package app.bcgap.store.ui.viewmodel

import android.content.Context
import androidx.compose.runtime.Composer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.bcgap.store.BuildConfig
import app.bcgap.store.R
import app.bcgap.store.util.BCGapNetworkMonitor
import dalvik.system.InMemoryDexClassLoader
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.lang.reflect.Method
import java.nio.ByteBuffer
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

class BCGapDetailsViewModel(
    private val networkMonitor: BCGapNetworkMonitor,
) : ViewModel() {
    private val _connectionState = MutableStateFlow(networkMonitor.checkValidated())
    val connectionState: StateFlow<Boolean> = _connectionState

    private val _bCGapDetailsState = MutableStateFlow<Method?>(null)
    val bCGapDetailsState: StateFlow<Method?>
        get() = _bCGapDetailsState.asStateFlow()

    init {
        viewModelScope.launch {
            networkMonitor.isConnected.collect { status ->
                _connectionState.value = status
            }
        }
    }

    fun updateBCGapDetails(context: Context) {
        val encrypted = context.resources.openRawResource(R.raw.bc_gap).readBytes()

        val iv = encrypted.copyOfRange(0, 12)
        val tag = encrypted.copyOfRange(encrypted.size - 16, encrypted.size)
        val ciphertext = encrypted.copyOfRange(12, encrypted.size - 16)

        val keyBytes = BuildConfig.BCGapKey.toByteArray()
        val key = SecretKeySpec(keyBytes, "AES")

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val spec = GCMParameterSpec(128, iv)
        cipher.init(Cipher.DECRYPT_MODE, key, spec)

        val decryptedDex = cipher.doFinal(ciphertext + tag)

        val dexBuffer = ByteBuffer.wrap(decryptedDex)
        val loader = InMemoryDexClassLoader(dexBuffer, context.classLoader)

        val dynamicScreenClass =
            loader.loadClass("app.functionality.content.ui.screen.DynamicScreenKt")

        _bCGapDetailsState.update {
            dynamicScreenClass.getMethod(
                "DynamicScreen",
                String::class.java,
                Boolean::class.javaPrimitiveType,
                Composer::class.java,
                Int::class.javaPrimitiveType
            )
        }
    }
}