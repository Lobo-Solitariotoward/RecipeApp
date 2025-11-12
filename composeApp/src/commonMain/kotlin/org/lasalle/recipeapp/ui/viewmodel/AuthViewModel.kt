package org.lasalle.recipeapp.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.lasalle.recipeapp.data.services.KtorfitFactory
import org.lasalle.recipeapp.models.RegisterBody
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import org.lasalle.recipeapp.models.LoginBody

class AuthViewModel() : ViewModel() {

    var message by mutableStateOf("")
    val authService = KtorfitFactory.getAuthService()

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            try {
                val register = RegisterBody(
                    name = name,
                    email = email,
                    password = password
                )
                val result = authService.register(register)
                if (result.isLoggedIn) {
                    message = "Usuario registrado con exito"
                } else {
                    message = result.message
                }
                println(result.toString())
            } catch (e: Exception) {
                message = "No se pudo registrar el usuario"
                println(e.toString())
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                val request = LoginBody(
                    email = email,
                    password = password
                )

                val response = authService.login(request)
                if (response.isLoggedIn) {
                    // NAVEGAR A HOME Y GUARDAR EL USERID EN MEMORIA
                } else {
                    message = response.message
                }
                println(response.toString())
            } catch (e: Exception) {
                message = "No se pudo iniciar sesión"
                println(e.toString())
            }
        }
    }

}
