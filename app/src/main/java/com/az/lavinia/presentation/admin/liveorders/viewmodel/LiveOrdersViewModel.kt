package com.az.lavinia.presentation.admin.liveorders.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.az.lavinia.domain.model.Order
import com.az.lavinia.domain.repository.AdminOrdersRepository
import com.az.lavinia.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class LiveOrdersViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val adminOrdersRepository: AdminOrdersRepository
) : ViewModel() {
    private val _liveOrders : MutableStateFlow<Result<List<Order>>?> = MutableStateFlow(null)
    val liveOrders : StateFlow<Result<List<Order>>?> = _liveOrders

    private val _cancelOrderResult : MutableStateFlow<Result<Boolean>?> = MutableStateFlow(null)
    val cancelOrderResult : StateFlow<Result<Boolean>?> = _cancelOrderResult

    private val _completeOrderResult : MutableStateFlow<Result<Boolean>?> = MutableStateFlow(null)
    val completeOrderResult : StateFlow<Result<Boolean>?> = _completeOrderResult

    private val _ordersHistory : MutableStateFlow<Result<List<Order>>?> = MutableStateFlow(null)
    val ordersHistory : StateFlow<Result<List<Order>>?> = _ordersHistory

    private val _signOutResult : MutableStateFlow<Boolean?> = MutableStateFlow(null)
    val signOutResult: StateFlow<Boolean?> = _signOutResult

    fun getLiveOrders() = viewModelScope.launch(Dispatchers.IO) {
        _liveOrders.value = adminOrdersRepository.getAdminLiveOrders()
    }

    fun getOrdersHistory() = viewModelScope.launch(Dispatchers.IO) {
        _ordersHistory.value = adminOrdersRepository.getAdminOrdersHistory()
    }

    fun completeOrder(orderId: String) = viewModelScope.launch(Dispatchers.IO) {
        _completeOrderResult.value = adminOrdersRepository.completeOrder(orderId)
    }

    fun cancelOrder(orderId: String) = viewModelScope.launch {
        _cancelOrderResult.value = adminOrdersRepository.cancelOrder(orderId)
    }

    fun signOut() = viewModelScope.launch(Dispatchers.IO) {
        _signOutResult.value = authRepository.signOut()

    }
}