package com.az.lavinia.presentation.admin.adminmenu.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.az.lavinia.domain.model.Pizza
import com.az.lavinia.domain.repository.AdminMenuRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class AdminMenuViewModel @Inject constructor(
    private val adminMenuRepository: AdminMenuRepository
) : ViewModel() {

    private val _addNewPizzaResult : MutableStateFlow<Result<String>?> = MutableStateFlow(null)
    val addNewPizzaResult : StateFlow<Result<String>?> = _addNewPizzaResult

    private val _removeMenuItemResult : MutableStateFlow<Result<Boolean>?> = MutableStateFlow(null)
    val removeMenuItemResult : StateFlow<Result<Boolean>?> = _removeMenuItemResult

    private val _pizzasList : MutableStateFlow<Result<List<Pizza>>?> = MutableStateFlow(null)
    val pizzasList : StateFlow<Result<List<Pizza>>?> = _pizzasList

    // UI state
    val name = MutableStateFlow("")
    val description = MutableStateFlow("")
    val price = MutableStateFlow("")
    val imageUrl = MutableStateFlow("")

    val nameError = MutableStateFlow(false)
    val descriptionError = MutableStateFlow(false)
    val priceError = MutableStateFlow(false)

    private val _showDialog = MutableStateFlow(false)
    val showDialog: StateFlow<Boolean> = _showDialog

    private val _selectedPizzaId = MutableStateFlow<String?>(null)
    val selectedPizzaId: StateFlow<String?> = _selectedPizzaId

    fun addNewPizza(pizza: Pizza) = viewModelScope.launch(Dispatchers.IO) {
        _addNewPizzaResult.value = adminMenuRepository.addNewPizza(pizza)
    }

    fun getPizzasList() = viewModelScope.launch(Dispatchers.IO) {
        _pizzasList.value = adminMenuRepository.getPizzasList()
    }

    fun removeMenuItem(pizzaId: String) = viewModelScope.launch(Dispatchers.IO) {
        _removeMenuItemResult.value = adminMenuRepository.removeMenuItem(pizzaId)
    }

    fun onDeletePizzaClick(pizzaId: String) {
        _selectedPizzaId.value = pizzaId
        _showDialog.value = true
    }

    fun dismissDialog() {
        _showDialog.value = false
        _selectedPizzaId.value = null
    }

    fun confirmDeletePizza() {
        _selectedPizzaId.value?.let {
            removeMenuItem(it)
        }
        dismissDialog()
    }
}
