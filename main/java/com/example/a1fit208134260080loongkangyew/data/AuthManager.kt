package com.example.a1fit208134260080loongkangyew.data

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

object AuthManager {

    val userId: MutableState<String?> = mutableStateOf(null)

    fun login(context: Context, id: String) {
        userId.value = id
        context.getSharedPreferences("auth_shared_prefs", Context.MODE_PRIVATE).edit().putString("user_id", id).apply()
    }

    fun logout(context: Context) {
        userId.value = null
        context.getSharedPreferences("auth_shared_prefs", Context.MODE_PRIVATE).edit().remove("user_id").apply()
    }

    fun loadUserId(context: Context) {
        userId.value = context.getSharedPreferences("auth_shared_prefs", Context.MODE_PRIVATE).getString("user_id", null)
    }

    fun getPatientId() = userId.value
}