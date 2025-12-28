package dev.nikhilkukreja.instagramclone.features.auth.presentation

import dev.nikhilkukreja.instagramclone.features.auth.domain.model.AuthMode

data class AuthState(
    val mode: AuthMode = AuthMode.LOGIN,
    val username: String = "",
    val password: String = "",
    val confirmPassword: String = "",
)
