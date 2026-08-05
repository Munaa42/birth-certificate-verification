package com.example.birthverificationsystem1.data

import android.content.Context

object ServerPreferences {
    private const val PREFS_NAME = "birth_verification_settings"
    private const val KEY_SERVER_ADDRESS = "server_address"
    const val DEFAULT_SERVER_ADDRESS = "10.51.2.243:8080"

    fun getServerAddress(context: Context): String {
        return context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_SERVER_ADDRESS, DEFAULT_SERVER_ADDRESS)
            ?: DEFAULT_SERVER_ADDRESS
    }

    fun saveServerAddress(context: Context, serverAddress: String) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_SERVER_ADDRESS, serverAddress.trim())
            .apply()
    }
}
