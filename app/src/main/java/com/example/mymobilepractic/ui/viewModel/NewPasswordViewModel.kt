package com.example.mymobilepractic.ui.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.mymobilepractic.data.RetrofitInstance
import com.example.mymobilepractic.data.UserSession
import com.example.mymobilepractic.data.model.ChangePasswordRequest
import kotlinx.coroutines.launch

class NewPasswordViewModel : ViewModel() {

    val isLoading = mutableStateOf(false)
    val errorMessage = mutableStateOf<String?>(null)
    val password = mutableStateOf("")
    val confirmPassword = mutableStateOf("")
    val passwordError = mutableStateOf<String?>(null)

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Обновляет значение поля пароля и запускает валидацию совпадения паролей.
     */
    fun updatePassword(newPassword: String) {
        password.value = newPassword
        validatePasswords()
    }

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Обновляет значение поля подтверждения пароля и запускает валидацию совпадения паролей.
     */
    fun updateConfirmPassword(newConfirmPassword: String) {
        confirmPassword.value = newConfirmPassword
        validatePasswords()
    }

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Проверяет корректность введённых паролей: совпадение пароля и его подтверждения,
     * а также минимальную длину пароля (не менее 6 символов). Устанавливает сообщение
     * об ошибке в passwordError при несоответствии условиям.
     */
    private fun validatePasswords() {
        passwordError.value = when {
            password.value != confirmPassword.value -> "Пароли не совпадают"
            password.value.length < 6 -> "Пароль должен содержать минимум 6 символов"
            else -> null
        }
    }

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Выполняет смену пароля пользователя. Проводит валидацию полей, извлекает
     * access_token из UserSession, формирует запрос на сервер с email и новым паролем.
     * При успешном ответе очищает данные сессии (userId, accessToken) и осуществляет
     * переход на экран входа. В случае ошибки устанавливает сообщение в errorMessage.
     */
    fun changePassword(email: String, navController: NavController) {
        viewModelScope.launch {
            try {
                // Валидация
                if (password.value != confirmPassword.value) {
                    errorMessage.value = "Пароли не совпадают"
                    return@launch
                }

                if (password.value.length < 6) {
                    errorMessage.value = "Пароль должен содержать минимум 6 символов"
                    return@launch
                }

                isLoading.value = true
                errorMessage.value = null

                // Получаем токен из сессии
                val accessToken = UserSession.accessToken
                if (accessToken == null) {
                    errorMessage.value = "Ошибка авторизации. Токен не найден"
                    return@launch
                }

                // Создаем запрос на смену пароля с email и новым паролем
                val changePasswordRequest = ChangePasswordRequest(
                    email = email,
                    newPassword = password.value
                )

                // Формируем заголовок авторизации
                val authHeader = "Bearer $accessToken"

                // Вызываем метод с правильными параметрами
                val response = RetrofitInstance.userManagementService.changePassword(
                    authHeader = authHeader,
                    request = changePasswordRequest
                )

                if (response.isSuccessful) {
                    // Пароль успешно сменён – очищаем сессию и отправляем на экран входа
                    UserSession.userId = null
                    UserSession.accessToken = null

                    navController.navigate("sign_in") {
                        popUpTo("new_password") { inclusive = true }
                    }
                } else {
                    errorMessage.value = "Ошибка: ${response.code()} - ${response.message()}"
                }
            } catch (e: Exception) {
                errorMessage.value = "Ошибка сети: ${e.message}"
            } finally {
                isLoading.value = false
            }
        }
    }

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Очищает текущее сообщение об ошибке, сбрасывая значение errorMessage в null.
     */
    fun clearError() {
        errorMessage.value = null
    }
}