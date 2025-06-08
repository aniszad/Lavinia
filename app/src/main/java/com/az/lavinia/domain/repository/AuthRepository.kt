package com.az.lavinia.domain.repository

import com.az.lavinia.data.remote.FirebaseAuth
import javax.inject.Inject


class AuthRepository @Inject constructor(
    private var firebaseAuth: FirebaseAuth
) {

    suspend fun signIn(email: String, password: String) =
        firebaseAuth.signIn(email, password)

    suspend fun signOut() =
        firebaseAuth.signOutUser()

    suspend fun isUserSignIn() =
        firebaseAuth.isUserSignedIn()

}