package com.az.lavinia.domain.repository

import com.az.lavinia.data.remote.FirebaseAuth
import com.az.lavinia.data.remote.MyFirebaseFirestore
import com.az.lavinia.domain.model.Order
import com.google.firebase.firestore.DocumentSnapshot
import javax.inject.Inject

class OrderRepository @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val myFirebaseFirestore: MyFirebaseFirestore
) {
    suspend fun placeOrder(order: Order): Result<String> {
        return try {
            val firebaseDocRef = myFirebaseFirestore.getFirebaseDocRef()
            val currentCustomerId = firebaseAuth.getCurrentUserId() ?: throw Exception("User not authenticated")
            val orderId = firebaseDocRef.getOrElse {
                throw Exception("Failed to get Firebase doc ref: ${it.message}")
            }

            myFirebaseFirestore.placeOrder(order.copy(id = orderId, customerId = currentCustomerId))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMyOrders(): Result<List<Order>> {
        return try {
            val currentCustomerId = firebaseAuth.getCurrentUserId() ?: throw Exception("User not authenticated")
            val docList = myFirebaseFirestore.getMyOrders(currentCustomerId)
            val orderList : List<Order> = mapDocumentsToOrdersList(docList?.getOrNull() ?: emptyList())
            Result.success(orderList)
        } catch (e: Exception) {
            Result.failure(e)
        }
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

    suspend fun cancelOrder(orderId: String): Result<Boolean>? {
        return myFirebaseFirestore.cancelUserOrder(orderId)
    }

}
