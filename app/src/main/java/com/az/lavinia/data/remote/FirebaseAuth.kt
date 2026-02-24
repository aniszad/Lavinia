package com.az.lavinia.data.remote

import android.util.Log
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await
import kotlin.Result

class FirebaseAuth {
    private val auth = Firebase.auth

    suspend fun signIn(email: String, password: String): Result<String> {
        return try {
            Log.e("Sign in", "Attempting to sign in with email: $email, $password")
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser: FirebaseUser? = authResult.user
            if (firebaseUser != null) {
                Result.success(firebaseUser.uid)
            } else {
                Log.e("Sign in", "User not found")
                Result.failure(Exception("User not found"))
            }
        } catch (e: Exception) {
            Log.e("Sign in", e.stackTraceToString())
            Result.failure(e)
        }
    }
    fun signOutUser() : Boolean {
        return try {
            auth.signOut()
            true
        }catch (e : Exception){
            false
        }
    }
    fun isUserSignedIn(): Result<Boolean> {
        return if (auth.currentUser != null) {
            Result.success(true)
        } else {
            Result.failure(Exception("User not found"))
        }
    }

    suspend fun signInAnonymously(): Result<String> {
        return try {
            val authResult = auth.signInAnonymously().await()
            val firebaseUser: FirebaseUser? = authResult.user
            if (firebaseUser != null) {
                Result.success(firebaseUser.uid)
            } else {
                Log.e("Sign in", "Anonymous user not found")
                Result.failure(Exception("Anonymous user not found"))
            }
        } catch (e: Exception) {
            Log.e("Sign in", e.stackTraceToString())
            Result.failure(e)
        }
    }

    fun getCurrentUserId(): String? {
        return auth.currentUser?.uid
    }

}