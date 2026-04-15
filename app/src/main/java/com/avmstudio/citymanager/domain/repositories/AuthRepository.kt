package com.avmstudio.citymanager.domain.repositories

import android.annotation.SuppressLint
import com.google.firebase.firestore.auth.User

interface AuthRepository {
    @SuppressLint("RestrictedApi")
    suspend fun login(email: String, password: String): User
}