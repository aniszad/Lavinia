package com.az.lavinia.data.local

import android.content.Context
import android.content.SharedPreferences


class MySharedPreferences(context: Context) {

    companion object {
        const val IS_ADMIN_LOGGED_IN = "is_admin_logged_in"
        const val ADMIN_ID = "admin_id"
        private const val PREF_NAME = "admin_prefs"
    }

    private val sharedPreferences: SharedPreferences by lazy {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    private val isAdminLoggedIn = context.getSharedPreferences(IS_ADMIN_LOGGED_IN, Context.MODE_PRIVATE)
    private val adminId = context.getSharedPreferences(ADMIN_ID, Context.MODE_PRIVATE)

    private val isAdminLoggedInEditor = isAdminLoggedIn.edit()
    private val adminIdEditor = adminId.edit()

    fun saveAdminLoggedIn(isAdminLoggedIn:Boolean) {
        isAdminLoggedInEditor.putBoolean(IS_ADMIN_LOGGED_IN, isAdminLoggedIn)
        isAdminLoggedInEditor.apply()
    }
    fun isAdminLoggedIn(): Boolean {
        return isAdminLoggedIn.getBoolean(IS_ADMIN_LOGGED_IN, false)
    }

    fun saveAdminId(adminId: String) {
        adminIdEditor.putString(ADMIN_ID, adminId)
        adminIdEditor.apply()
    }
    fun getAdminId(): String? {
        return adminId.getString(ADMIN_ID, "")
    }
    fun removeAdminId() {
        adminIdEditor.remove(ADMIN_ID)
        adminIdEditor.apply()
    }
}