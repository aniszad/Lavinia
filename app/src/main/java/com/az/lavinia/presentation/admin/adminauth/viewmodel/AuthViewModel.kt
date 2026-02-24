package com.az.lavinia.presentation.admin.adminauth.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.az.lavinia.data.local.MySharedPreferences
import com.az.lavinia.domain.model.Admin
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.az.lavinia.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
open class AuthViewModel @Inject constructor(
    private val authRepo: AuthRepository,
) : ViewModel() {

    private val _loginState = MutableStateFlow<Result<String>?>(null)
    val loginState: StateFlow<Result<String>?> = _loginState

    private val _isSigninLoading = MutableStateFlow(false)
    val isSigninLoading : StateFlow<Boolean> = _isSigninLoading

    fun signIn(email: String, password: String) = viewModelScope.launch(Dispatchers.IO) {
        _loginState.value = authRepo.signIn(email, password)
    }
    fun updateSignInLoading(isLoading: Boolean) {
        _isSigninLoading.value = isLoading
    }

    fun isAdminLoggedIn() = authRepo.isAdminLoggedIn()
}