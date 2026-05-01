package app.bcgap.store.data.repository

import android.content.SharedPreferences
import androidx.core.content.edit
import app.bcgap.store.data.observeStringValue
import app.bcgap.store.data.service.BCGapRequest
import app.bcgap.store.data.service.BCGapService
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class BCGapPrepRepository(
    private val bCGapService: BCGapService,
    private val sharedPreferences: SharedPreferences,
    private val coroutineDispatcher: CoroutineDispatcher,
) {
    val urlState: Flow<BCGapUrlState> = sharedPreferences
        .observeStringValue(STORED_URL_KEY)
        .map(BCGapUrlState::urlStateFromValue)

    suspend fun install(request: BCGapRequest) {
        withContext(coroutineDispatcher) {
            try {
                val response = bCGapService.install(request)

                val url = response.body()?.url

                if (response.isSuccessful && url != null) {
                    storeUrlStateValue(url)
                } else {
                    storeUrlStateValue(BCGapUrlState.ACCESS_DENIED_URL_VALUE)
                }
            } catch (ex: Exception) {
                storeUrlStateValue(BCGapUrlState.ACCESS_DENIED_URL_VALUE)
            }
        }
    }

    private fun storeUrlStateValue(url: String) {
        sharedPreferences.edit { putString(STORED_URL_KEY, url) }
    }

    companion object {
        private const val STORED_URL_KEY = "stored_url"
    }
}

sealed class BCGapUrlState {
    data class Present(val url: String) : BCGapUrlState()

    object Loading : BCGapUrlState()
    object NoUrl : BCGapUrlState()
    object Denied : BCGapUrlState()

    companion object {
        const val ACCESS_DENIED_URL_VALUE = "access_denied"

        fun urlStateFromValue(url: String?): BCGapUrlState {
            return when (url) {
                null -> NoUrl
                ACCESS_DENIED_URL_VALUE -> Denied
                else -> Present(url)
            }
        }
    }
}