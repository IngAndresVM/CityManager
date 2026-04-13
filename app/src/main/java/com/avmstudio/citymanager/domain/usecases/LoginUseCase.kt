package com.avmstudio.citymanager.domain.usecases

import android.annotation.SuppressLint
import com.avmstudio.citymanager.data.remote.FirebaseAuthDataSource
import com.avmstudio.citymanager.domain.repositories.AuthRepository
import com.google.firebase.firestore.auth.User
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repo: AuthRepository
) {
    suspend fun execute(email: String, password: String) =
        repo.login(email, password)
}