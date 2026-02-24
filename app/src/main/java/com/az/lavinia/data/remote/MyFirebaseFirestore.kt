package com.az.lavinia.data.remote

import android.util.Log
import com.az.lavinia.domain.model.Order
import com.az.lavinia.domain.model.Pizza
import com.google.firebase.Firebase
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await
import kotlin.Result

class MyFirebaseFirestore {
    private val db = Firebase.firestore

    suspend fun placeOrder(order: Order): Result<String> {
        return try {
            val docRef = db.collection("ORDERS").document(order.id)
            docRef.set(order).await()
            Result.success(order.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getFirebaseDocRef(): Result<String> {
        return try {
            Result.success(db.collection("PUBLISHED_POSTS").document().id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMyOrders(customerId: String): Result<List<DocumentSnapshot>>? {
        return try {
            val querySnapshot =
                db.collection("ORDERS")
                    .whereEqualTo("customerId", customerId)
                    .whereEqualTo("status", "Pending")
                    .get()
                    .await()

            val docList = querySnapshot.documents
            Log.e("RETRIEVE ORDERS", docList.toString())
            if (docList.isEmpty()) return Result.success(emptyList())
            Result.success(docList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getAdminLiveOrders(): Result<List<DocumentSnapshot>>? {
        return try {
            val querySnapshot =
                db.collection("ORDERS").whereEqualTo("status", "Pending").get().await()
            val docList = querySnapshot.documents
            Log.e("RETRIEVE LIVE ORDERS", docList.toString())
            if (docList.isEmpty()) return Result.success(emptyList())
            Result.success(docList)
        } catch (e: Exception) {
            Result.failure(e)
        }

    }

    suspend fun getAdminOrdersHistory(): Result<List<DocumentSnapshot>>? {
        return try {
            val querySnapshot =
                db.collection("ORDERS")
                    .whereIn("status", listOf("Complete", "Cancelled"))
                    .get()
                    .await()

            val docList = querySnapshot.documents
            Log.e("RETRIEVE ORDERS HISTORY", docList.toString())
            if (docList.isEmpty()) return Result.success(emptyList())
            Result.success(docList)
        } catch (e: Exception) {
            Result.failure(e)
        }

    }

    suspend fun cancelOrder(orderId: String): Result<Boolean> {
        return try {
            db.collection("ORDERS").document(orderId).delete().await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun completeOrder(orderId: String): Result<Boolean> {
        return try {
            db.collection("ORDERS").document(orderId)
                .update("status", "Complete")
                .await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addNewPizza(pizza: Pizza): Result<String> {
        return try {
            val docRef = db.collection("MENU").document(pizza.id!!)
            docRef.set(pizza).await()
            Result.success(pizza.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPizzasList(): Result<List<DocumentSnapshot>>? {
        return try {
            val querySnapshot = db.collection("MENU").get().await()
            val docList = querySnapshot.documents
            Log.e("RETRIEVE PIZZAS", docList.toString())
            if (docList.isEmpty()) return Result.success(emptyList())
            Result.success(docList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun removeMenuItem(pizzaId: String): Result<Boolean>? {
        return try {
            db.collection("MENU").document(pizzaId).delete().await()
            Log.d("MyFirebaseFirestore", "Pizza successfully deleted!")
            Result.success(true)
        } catch (e: Exception) {
            Log.w("MyFirebaseFirestore", "Error deleting pizza", e)
            Result.failure(e)
        }
    }

    suspend fun getTodaysSpecial(): Result<List<DocumentSnapshot>>? {
        return try {
            val querySnapshot = db.collection("TODAY_SPECIAL").get().await()
            val todaySpecial = querySnapshot.documents
            Result.success(todaySpecial)
        } catch (e: Exception) {
            Result.failure(e)
        }

    }

    fun getPersonnelList(): Result<List<DocumentSnapshot>>? {
        return try {
            val personnelList = db.collection("PERSONNEL").get().result?.documents ?: emptyList()
            if (personnelList.isEmpty()) return Result.success(emptyList())
            Result.success(personnelList)
        } catch (e: Exception) {
            Result.failure(e)
        }

    }

    suspend fun cancelUserOrder(orderId: String): Result<Boolean> {
        return try {
            db.collection("ORDERS").document(orderId)
                .update("status", "Cancelled")
                .await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}