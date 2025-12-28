package dev.nikhilkukreja.instagramclone.features.auth.presentation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor() : ViewModel() {

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    fun onUsernameChange(value: String) {
        _authState.value = _authState.value.copy(username = value)
    }

    fun onPasswordChange(value: String) {
        _authState.value = _authState.value.copy(password = value)
    }

    fun onConfirmPasswordChange(value: String) {
        _authState.value = _authState.value.copy(confirmPassword = value)
    }

}