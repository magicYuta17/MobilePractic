package com.example.mymobilepractic.ui.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.mymobilepractic.data.RetrofitInstance
import com.example.mymobilepractic.data.model.SignUpRequest
import kotlinx.coroutines.launch

class SignUpViewModel : ViewModel() {
    val isLoading = mutableStateOf(false)
    val errorMessage = mutableStateOf<String?>(null)

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Выполняет регистрацию пользователя. Отправляет на сервер запрос с email и паролем.
     * При успешной регистрации осуществляет переход на экран верификации OTP-кода.
     * В процессе выполнения управляет состоянием загрузки (isLoading) и сообщением
     * об ошибке (errorMessage) для отображения в UI.
     */
    fun signUp(email: String, password: String, navController: NavController) {
        viewModelScope.launch {
            try {
                isLoading.value = true
                errorMessage.value = null

                val response = RetrofitInstance.userManagementService
                    .signUp(SignUpRequest(email, password))

                if (response.isSuccessful) {

                    navController.navigate("verifyOTP/$email/signup")
                } else {
                    errorMessage.value = "Ошибка: ${response.code()}"
                }

            } catch (e: Exception) {
                errorMessage.value = "Ошибка сети: ${e.message}"
            } finally {
                isLoading.value = false
            }
        }
    }
}