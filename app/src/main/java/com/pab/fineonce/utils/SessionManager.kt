package com.pab.fineonce.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val pref: SharedPreferences =
        context.getSharedPreferences("session", Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = pref.edit()

    fun setLogin(nama: String, email: String) {
        editor.putBoolean("LOGIN", true)
        editor.putString("NAMA", nama)
        editor.putString("EMAIL", email)
        editor.apply()
    }

    fun isLogin(): Boolean {
        return pref.getBoolean("LOGIN", false)
    }

    fun getNama(): String {
        return pref.getString("NAMA", "") ?: ""
    }

    fun getEmail(): String {
        return pref.getString("EMAIL", "") ?: ""
    }

    fun logout() {
        editor.clear()   // 🔥 PALING PENTING
        editor.apply()
    }
}
