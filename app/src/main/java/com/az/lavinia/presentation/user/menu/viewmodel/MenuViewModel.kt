package com.az.lavinia.presentation.user.menu.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.az.lavinia.domain.model.Pizza
import com.az.lavinia.domain.repository.AdminMenuRepository
import com.az.lavinia.domain.repository.MenuRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MenuViewModel @Inject constructor(
    private val menuRepository: MenuRepository
) : ViewModel() {
    private val _pizzasList : MutableStateFlow<Result<List<Pizza>>?> = MutableStateFlow(null)
    val pizzasList : StateFlow<Result<List<Pizza>>?> = _pizzasList
    fun getPizzasList() = viewModelScope.launch(Dispatchers.IO) {
        _pizzasList.value = menuRepository.getPizzasList()
    }
}