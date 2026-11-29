package com.example.littlelemon.data

import android.content.Context
import android.content.SharedPreferences

class UserPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("little_lemon_prefs", Context.MODE_PRIVATE)

    var firstName: String
        get() = prefs.getString(KEY_FIRST_NAME, "") ?: ""
        set(value) = prefs.edit().putString(KEY_FIRST_NAME, value).apply()

    var lastName: String
        get() = prefs.getString(KEY_LAST_NAME, "") ?: ""
        set(value) = prefs.edit().putString(KEY_LAST_NAME, value).apply()

    var email: String
        get() = prefs.getString(KEY_EMAIL, "") ?: ""
        set(value) = prefs.edit().putString(KEY_EMAIL, value).apply()

    val isRegistered: Boolean
        get() = firstName.isNotBlank() && lastName.isNotBlank() && email.isNotBlank()

    fun saveUser(first: String, last: String, userEmail: String) {
        prefs.edit()
            .putString(KEY_FIRST_NAME, first.trim())
            .putString(KEY_LAST_NAME, last.trim())
            .putString(KEY_EMAIL, userEmail.trim())
            .apply()
    }

    fun clear() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val KEY_FIRST_NAME = "first_name"
        private const val KEY_LAST_NAME = "last_name"
        private const val KEY_EMAIL = "email"
    }
}
