package com.az.lavinia.presentation.admin.adminauth.state


data class SignInFormState (
    var credentials: String = "",
    var password: String = "",
    var passwordVisible: Boolean = false,
    var errors: Map<String, String> = mapOf()
)

