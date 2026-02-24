package com.az.lavinia.domain.repository

import com.az.lavinia.data.remote.MyFirebaseFirestore
import com.az.lavinia.domain.model.Order
import com.az.lavinia.domain.model.Pizza
import com.google.firebase.firestore.DocumentSnapshot
import javax.inject.Inject

class AdminMenuRepository @Inject constructor(
    private val myFirebaseFirestore: MyFirebaseFirestore
) {


    suspend fun addNewPizza(pizza: Pizza): Result<String> {
        return try {
            val firebaseDocRef = myFirebaseFirestore.getFirebaseDocRef()
            val pizzaId = firebaseDocRef.getOrElse {
                throw Exception("Failed to get Firebase doc ref: ${it.message}")
            }
            myFirebaseFirestore.addNewPizza(pizza.copy(id = pizzaId))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPizzasList(): Result<List<Pizza>>? {
        return try {
            val docList = myFirebaseFirestore.getPizzasList()?.getOrNull() ?: emptyList()
            if (docList.isEmpty()) {
                Result.success(emptyList())
            } else {
                Result.success(mapDocumentsToPizzasList(docList))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    private fun mapDocumentsToPizzasList(documents: List<DocumentSnapshot>): List<Pizza> {
        val pizzasList = mutableListOf<Pizza>()

        for (document in documents) {
            if (document.data == null) continue // skip if no data

            val pizza = try {
                Pizza(
                    id = document.getString("id") ?: "",
                    name = document.getString("name") ?: "",
                    description = document.getString("description") ?: "",
                    price = document.getDouble("price") ?: 0.0,
                    imageUrl = document.getString("imageUrl") ?: ""
                )
            } catch (e: Exception) {
                // If mapping fails, skip this document
                null
            }

            if (pizza != null) {
                pizzasList.add(pizza)
            }
        }

        return pizzasList
    }

    suspend fun removeMenuItem(pizzaId: String): Result<Boolean>? {
        return try {
            myFirebaseFirestore.removeMenuItem(pizzaId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}