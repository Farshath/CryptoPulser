package com.farshath.cryptopulse.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farshath.cryptopulse.domain.repository.AuthRepository
import com.farshath.cryptopulse.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _authState = MutableStateFlow<Resource<Boolean>>(Resource.Success(false))
    val authState: StateFlow<Resource<Boolean>> = _authState

    fun login(email: String, pass: String) {
        viewModelScope.launch {
            authRepository.login(email, pass).collect {
                _authState.value = it
            }
        }
    }

    fun register(name: String, email: String, pass: String) {
        viewModelScope.launch {
            authRepository.register(name, email, pass).collect {
                _authState.value = it
            }
        }
    }

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            authRepository.forgotPassword(email).collect {
                _authState.value = it
            }
        }
    }

    fun logout() {
        authRepository.logout()
    }

    fun getCurrentUser() = authRepository.getCurrentUser()

    fun isUserLoggedIn() = authRepository.isUserLoggedIn()
}
