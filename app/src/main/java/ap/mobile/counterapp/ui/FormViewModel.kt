package ap.mobile.counterapp.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormUiState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val fullName: String = "",
    val firstNameError: String? = null,
    val lastNameError: String? = null,
    val emailError: String? = null
)

class FormViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FormUiState())
    val uiState = _uiState.asStateFlow()

    fun updateFirstName(value: String) {
        _uiState.update { it.copy(firstName = value, firstNameError = null) }
    }

    fun updateLastName(value: String) {
        _uiState.update { it.copy(lastName = value, lastNameError = null) }
    }

    fun updateEmail(value: String) {
        _uiState.update { it.copy(email = value, emailError = null) }
    }

    fun submitForm() {
        var valid = true
        var fNameError: String? = null
        var lNameError: String? = null
        var emailError: String? = null

        if (_uiState.value.firstName.isBlank()) {
            fNameError = "Nama depan wajib diisi"
            valid = false
        }
        if (_uiState.value.lastName.isBlank()) {
            lNameError = "Nama belakang wajib diisi"
            valid = false
        }
        if (!_uiState.value.email.contains("@")) {
            emailError = "Format email tidak valid"
            valid = false
        }

        if (!valid) {
            _uiState.update {
                it.copy(
                    firstNameError = fNameError,
                    lastNameError = lNameError,
                    emailError = emailError
                )
            }
            return
        }

        val fullName = "${_uiState.value.firstName} ${_uiState.value.lastName}"
        _uiState.update {
            it.copy(fullName = fullName)
        }
    }
}
