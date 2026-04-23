package com.example.electronicsshop.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.electronicsshop.data.model.UserProfile
import com.example.electronicsshop.data.repository.AuthRepository
import com.example.electronicsshop.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

// ViewModel owns auth form validation, loading state, and Firebase sign-in actions.
@HiltViewModel
class AuthViewModel @Inject constructor(private val repository: AuthRepository) : ViewModel() {
    val user: StateFlow<UserProfile?> = repository.currentUser.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
    private val _authState = MutableStateFlow<UiState<Unit>?>(null)
    val authState: StateFlow<UiState<Unit>?> = _authState.asStateFlow()

    fun login(email: String, password: String) = submit(email, password, false)
    fun signUp(email: String, password: String) = submit(email, password, true)

    private fun submit(email: String, password: String, isSignUp: Boolean) {
        val validationError = validate(email, password)
        if (validationError != null) {
            _authState.value = UiState.Error(validationError)
            return
        }
        viewModelScope.launch {
            _authState.value = UiState.Loading
            runCatching { if (isSignUp) repository.signUp(email, password) else repository.login(email, password) }
                .onSuccess { _authState.value = UiState.Success(Unit) }
                .onFailure { error -> _authState.value = UiState.Error(error.message ?: "Authentication failed.") }
        }
    }

    fun logout() = repository.logout()
    fun clearMessage() { _authState.value = null }

    private fun validate(email: String, password: String): String? = when {
        email.isBlank() || !email.contains("@") -> "Enter a valid email address."
        password.length < 6 -> "Password must be at least 6 characters."
        else -> null
    }
}

