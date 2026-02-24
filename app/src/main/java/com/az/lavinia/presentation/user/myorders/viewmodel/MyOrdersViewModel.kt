package com.az.lavinia.presentation.user.myorders.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.az.lavinia.domain.model.Order
import com.az.lavinia.domain.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyOrdersViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
) : ViewModel() {

    private val _showDialog = MutableStateFlow(false)
    val showDialog: StateFlow<Boolean> = _showDialog

    private val _myOrders : MutableStateFlow<Result<List<Order>>?> = MutableStateFlow(null)
    val myOrders : StateFlow<Result<List<Order>>?> = _myOrders

    private val _cancelOrderResult : MutableStateFlow<Result<Boolean>?> = MutableStateFlow(null)
    val cancelOrderResult : StateFlow<Result<Boolean>?> = _cancelOrderResult

    fun getMyOrders() = viewModelScope.launch(Dispatchers.IO) {
        _myOrders.value = orderRepository.getMyOrders()
    }

    fun cancelOrder(orderId: String) = viewModelScope.launch(Dispatchers.IO) {
        _cancelOrderResult.value = orderRepository.cancelOrder(orderId)
    }
    fun dismissDialog() {
        _showDialog.value = false
    }
    fun onDeletePizzaClick(pizzaId: String) {
        _showDialog.value = true
    }
}