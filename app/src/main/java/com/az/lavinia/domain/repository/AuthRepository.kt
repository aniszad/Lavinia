package com.az.lavinia.domain.repository

import com.az.lavinia.data.local.MySharedPreferences
import com.az.lavinia.data.remote.FirebaseAuth
import javax.inject.Inject


class AuthRepository @Inject constructor(
    private var firebaseAuth: FirebaseAuth,
    private val mySharedPreferences: MySharedPreferences

) {

    suspend fun signIn(email: String, password: String) : Result<String> {
        return try {
            val signInResult = firebaseAuth.signIn(email, password)
            mySharedPreferences.saveAdminLoggedIn(true)
            mySharedPreferences.saveAdminId(signInResult.getOrThrow())
            Result.success(signInResult.getOrThrow())
        }catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signInAnonymously() =
         firebaseAuth.signInAnonymously()


    fun signOut() : Boolean {
        mySharedPreferences.removeAdminId()
        mySharedPreferences.saveAdminLoggedIn(false)
        return firebaseAuth.signOutUser()
    }

    suspend fun isUserSignIn() =
        firebaseAuth.isUserSignedIn()

    fun isAdminLoggedIn() : Boolean {
        return mySharedPreferences.isAdminLoggedIn()
    }

}