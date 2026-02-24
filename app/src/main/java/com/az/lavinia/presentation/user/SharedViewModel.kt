package com.az.lavinia.presentation.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.az.lavinia.domain.model.Pizza
import com.az.lavinia.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class SharedViewModel @Inject constructor(private val authRepository: AuthRepository) :
    ViewModel() {

    private val _selectedPizza = MutableStateFlow<Pizza?>(null)
    val selectedPizza: StateFlow<Pizza?> = _selectedPizza

    private val _signedInAnonymously = MutableStateFlow<Result<String>?>(null)
    val signedInAnonymously: StateFlow<Result<String>?> = _signedInAnonymously

    fun setSelectedPizza(pizza: Pizza) {
        _selectedPizza.value = pizza
    }

    fun signInAnonymously() = viewModelScope.launch(Dispatchers.IO) {
        _signedInAnonymously.value = authRepository.signInAnonymously()
    }

    fun isAdminLoggedIn(): Boolean {
        return authRepository.isAdminLoggedIn()
    }
}