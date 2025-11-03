package ap.mobile.counterapp.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AppViewModel : ViewModel(){


    private val _uiState = MutableStateFlow(UiState())

    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        reset()
    }

    fun reset() {
        _uiState.value = UiState(counter = 0, enableReset = false)

    }


    fun addCounter(){
        val count: Int = _uiState.value.counter + 1

        _uiState.update { currentState -> currentState.copy(counter = count)
    }

    }

}