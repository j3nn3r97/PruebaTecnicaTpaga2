package com.example.pruebatecnicatpaga.utils

import android.content.Context

class SessionManager(context: Context) {

    private val preferences =
        context.getSharedPreferences(
            "session_preferences",
            Context.MODE_PRIVATE
        )

    companion object {
        private const val KEY_IS_LOGGED = "is_logged"
    }

    fun saveLogin() {
        preferences.edit()
            .putBoolean(KEY_IS_LOGGED, true)
            .apply()
    }

    fun logout() {
        preferences.edit()
            .clear()
            .apply()
    }

    fun isLogged(): Boolean {
        return preferences.getBoolean(KEY_IS_LOGGED, false)
    }

}