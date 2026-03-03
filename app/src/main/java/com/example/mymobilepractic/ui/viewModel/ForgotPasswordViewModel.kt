package com.example.mymobilepractic.ui.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mymobilepractic.data.RetrofitInstance
import kotlinx.coroutines.launch
import kotlin.to

class ForgotPasswordViewModel : ViewModel() {
    val showDialog = mutableStateOf(false)
    val errorMessage = mutableStateOf<String?>(null)

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Отправляет запрос на сервер для восстановления пароля по указанному email.
     * При успешном ответе устанавливает флаг showDialog для отображения диалога
     * с уведомлением о необходимости проверить почту. В случае ошибки сервера
     * или сети устанавливает соответствующее сообщение в errorMessage.
     */
    fun sendRecoveryEmail(email: String) {
        viewModelScope.launch {
            try {
                errorMessage.value = null

                val response = RetrofitInstance.userManagementService
                    .recoverPassword(mapOf("email" to email))

                if (response.isSuccessful) {
                    // Письмо отправлено – показываем диалог "Проверьте email"
                    showDialog.value = true
                } else {
                    errorMessage.value = "Ошибка: ${response.code()} ${response.message()}"
                }
            } catch (e: Exception) {
                errorMessage.value = "Ошибка сети: ${e.message}"
            }
        }
    }
}