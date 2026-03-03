package com.example.mymobilepractic.ui.viewModel

import android.app.AlertDialog
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.mymobilepractic.data.RetrofitInstance
import com.example.mymobilepractic.data.model.VerifyOtpRequest
import kotlinx.coroutines.launch

class VerifyOTPViewModel : ViewModel() {

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Отображает AlertDialog с заданным заголовком и сообщением.
     */
    private fun showAlert(context: Context, title: String, message: String) {
        AlertDialog.Builder(context)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("ОК") { dialog, _ -> dialog.dismiss() }
            .show()
    }

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Выполняет верификацию OTP-кода, введённого пользователем. Отправляет запрос
     * на сервер с email, токеном и типом верификации ("signup" или "recovery").
     * При успешной верификации для восстановления пароля — переходит на экран
     * установки нового пароля, для регистрации — переходит на экран входа.
     * В случае ошибки отображает соответствующий AlertDialog.
     */
    fun verifyOTP(
        email: String,
        token: String,
        type: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch {
            try {
                val requestType = if (type == "recovery") "recovery" else "signup"

                val request = VerifyOtpRequest(
                    type = requestType,
                    email = email,
                    token = token
                )

                val response = RetrofitInstance.userManagementService.verifyOTP(request)

                if (response.isSuccessful) {
                    if (type == "recovery") {
                        // После успешного ввода кода для восстановления → экран нового пароля
                        navController.navigate("new_password/$email")
                    } else {
                        // После подтверждения регистрации → на логин
                        navController.navigate("login") {
                            popUpTo("register") { inclusive = true }
                        }
                    }
                } else {
                    showAlert(context, "Ошибка", "Неверный код")
                }
            } catch (e: Exception) {
                showAlert(context, "Ошибка сети", "Ошибка сети: ${e.message}")
            }
        }
    }
}