package app.bcgap.store.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.bcgap.store.data.repository.BCGapPrepRepository
import app.bcgap.store.data.repository.BCGapUrlState
import app.bcgap.store.data.service.BCGapRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BCGapPrepViewModel(
    private val repository: BCGapPrepRepository
) : ViewModel() {
    private val _bCGapUrlState = MutableStateFlow<BCGapUrlState>(BCGapUrlState.Loading)
    val bCGapUrlState: StateFlow<BCGapUrlState> = _bCGapUrlState

    init {
        viewModelScope.launch {
            repository.urlState.collect { state ->
                _bCGapUrlState.value = state
                handleState(state)
            }
        }
    }

    private suspend fun handleState(state: BCGapUrlState) {
        when (state) {
            is BCGapUrlState.NoUrl -> {
                val request = BCGapRequest(
                    bundle = "app.bcgap.store"
                )

                repository.install(request)
            }

            else -> Unit
        }
    }
}