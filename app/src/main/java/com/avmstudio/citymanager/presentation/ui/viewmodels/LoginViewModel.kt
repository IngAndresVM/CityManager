package com.avmstudio.citymanager.presentation.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.avmstudio.citymanager.domain.usecases.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    object Success : LoginState()
    data class Error(val message: String) : LoginState()
}


@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {
    private val _loginstate = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginstate: StateFlow<LoginState> = _loginstate
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginstate.value = LoginState.Loading
            if(email.isEmpty()){
                _loginstate.value = LoginState.Error("Tu correo electonico no debe quedar vacio")
            }
            if(email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$".toRegex())){
                _loginstate.value = LoginState.Error("Correo Electronico Invalido")
            }
           if(password.isEmpty()){
               _loginstate.value = LoginState.Error("El campo contraseña no debe quedar vacio")
           }

            try {
                loginUseCase.execute(email, password)
                _loginstate.value = LoginState.Success
            } catch (e: Exception) {
                _loginstate.value = LoginState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}