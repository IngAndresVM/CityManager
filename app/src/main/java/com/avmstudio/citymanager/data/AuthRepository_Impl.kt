package com.avmstudio.citymanager.data

import android.annotation.SuppressLint
import com.avmstudio.citymanager.data.remote.FirebaseAuthDataSource
import com.avmstudio.citymanager.domain.repositories.AuthRepository
import com.google.firebase.firestore.auth.User
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val firebase: FirebaseAuthDataSource
) : AuthRepository {

    @SuppressLint("RestrictedApi")
    override suspend fun login(email: String, password: String): User {
        val firebaseUser = firebase.login(email, password)
        return User(firebaseUser.uid)
    }
}