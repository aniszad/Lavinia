package com.az.lavinia.domain.repository

import com.az.lavinia.data.remote.MyFirebaseFirestore
import com.az.lavinia.domain.model.Order
import com.google.firebase.firestore.DocumentSnapshot
import javax.inject.Inject


class AdminOrdersRepository @Inject constructor(private val myFirebaseFirestore: MyFirebaseFirestore) {

    suspend fun getAdminLiveOrders() : Result<List<Order>> {
        val docList = myFirebaseFirestore.getAdminLiveOrders()
        val orderList = mapDocumentsToOrdersList(docList?.getOrNull() ?: emptyList())
        return Result.success(orderList)
    }
    private fun mapDocumentsToOrdersList(documents: List<DocumentSnapshot>): List<Order> {
        val ordersList = mutableListOf<Order>()
        for (document in documents) {
            if (document.data == null) continue // skip if no data

            val order = try {
                Order(
                    id = document.getString("id") ?: "",
                    customerId = document.getString("customerId") ?: "",
                    customerPhone = document.getString("customerPhone") ?: "",
                    customerName = document.getString("customerName") ?: "",
                    pizzaName = document.getString("pizzaName") ?: "",
                    quantity = (document.getLong("quantity") ?: 0L).toInt(),
                    totalPrice = document.getDouble("totalPrice") ?: 0.0,
                    status = document.getString("status") ?: "",
                    orderDate = document.getString("orderDate") ?: "",
                    customerAddress = document.getString("customerAddress") // nullable
                )
            } catch (e: Exception) {
                // If mapping fails, skip this document
                null
            }

            if (order != null) {
                ordersList.add(order)
            }
        }
        return ordersList
    }

    suspend fun getAdminOrdersHistory(): Result<List<Order>> {
        val docList = myFirebaseFirestore.getAdminOrdersHistory()
        val orderList = mapDocumentsToOrdersList(docList?.getOrNull() ?: emptyList())
        return Result.success(orderList)
    }

    suspend fun completeOrder(orderId: String): Result<Boolean>? {
        return try {
            myFirebaseFirestore.completeOrder(orderId)
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun cancelOrder(orderId: String): Result<Boolean>? {
        return try {
            myFirebaseFirestore.cancelOrder(orderId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}