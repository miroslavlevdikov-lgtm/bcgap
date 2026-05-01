package app.bcgap.store.data

import android.content.SharedPreferences
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow

fun SharedPreferences.observeStringValue(key: String, default: String? = null) = callbackFlow {
    val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, changedKey ->
        if (changedKey == key) {
            trySend(getString(key, default))
        }
    }

    registerOnSharedPreferenceChangeListener(listener)

    trySend(getString(key, default))

    awaitClose {
        unregisterOnSharedPreferenceChangeListener(listener)
    }
}