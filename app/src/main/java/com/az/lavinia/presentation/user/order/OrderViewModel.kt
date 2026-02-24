package com.az.lavinia.presentation.user.order

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.az.lavinia.domain.model.Order
import com.az.lavinia.domain.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class OrderViewModel @Inject constructor(
    private val orderRepository: OrderRepository
): ViewModel() {

    private val _orderSubmissionResult = MutableStateFlow<Result<String>?>(null)
    val orderSubmissionResult: StateFlow<Result<String>?> = _orderSubmissionResult

    private val _customerName = MutableStateFlow("")
    val customerName: StateFlow<String> = _customerName

    private val _customerPhone = MutableStateFlow("")
    val customerPhone: StateFlow<String> = _customerPhone

    private val _customerAddress = MutableStateFlow("")
    val customerAddress: StateFlow<String> = _customerAddress

    private val _quantity = MutableStateFlow(1)
    val quantity: StateFlow<Int> = _quantity

    fun placeOrder(order: Order) = viewModelScope.launch(Dispatchers.IO) {
        _orderSubmissionResult.value = orderRepository.placeOrder(order)
    }

    fun updateCustomerName(customerName: String) {
        _customerName.value = customerName
    }

    fun incrementQuantity() {
        _quantity.value += 1
    }

    fun decrementQuantity() {
        if (_quantity.value > 1) {
            _quantity.value -= 1
        }
    }

    fun updateCustomerAddress(address: String) {
        _customerAddress.value = address
    }

    fun updateCustomerPhone(phone: String) {
        _customerPhone.value = phone
    }
}