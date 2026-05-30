package com.example.comunicappescolar.ui.login

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.comunicappescolar.data.local.SessionDataStore
import com.example.comunicappescolar.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch



class LoginViewModel(
    private val repository: AuthRepository = AuthRepository(),
    private val session: SessionDataStore
) : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()
    var email    by mutableStateOf("")
    var password by mutableStateOf("")
    var rolSeleccionado by mutableStateOf("Padre de familia")
    var emailError    by mutableStateOf<String?>(null)
    var passwordError by mutableStateOf<String?>(null)
    var passwordVisible by mutableStateOf(false)

    private fun validar(): Boolean {
        emailError = when {
            email.isBlank() -> "El correo es obligatorio"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Correo no válido"
            else -> null
        }
        passwordError = when {
            password.isBlank()  -> "La contraseña es obligatoria"
            password.length < 6 -> "Mínimo 6 caracteres"
            else -> null
        }
        return emailError == null && passwordError == null
    }

    fun login() {
        if (!validar()) return

        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading
            try {
                // 1. Buscar usuario en MockAPI y validar credenciales
                val usuario = repository.login(email.trim(), password)

                // 2. Guardar todos los datos en DataStore
                session.guardarSesion(usuario)

                // 3. Navegar al home
                _uiState.value = LoginUiState.Success

            } catch (e: Exception) {
                _uiState.value = LoginUiState.Error(
                    e.message ?: "Error al iniciar sesión"
                )
            }
        }
    }

    fun resetState() { _uiState.value = LoginUiState.Idle }
}