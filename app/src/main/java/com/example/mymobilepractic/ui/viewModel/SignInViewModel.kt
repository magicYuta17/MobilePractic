package com.example.mymobilepractic.ui.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.mymobilepractic.data.RetrofitInstance
import com.example.mymobilepractic.data.UserSession
import com.example.mymobilepractic.data.model.SignInRequest
import kotlinx.coroutines.launch

class SignInViewModel : ViewModel() {

    var showDialog = mutableStateOf(false)
    var dialogText = mutableStateOf("")

    /**
     * @author Nikita Konkin Hokage
     * @email konkinhokage@gmail.com
     *
     * Выполняет авторизацию пользователя. Отправляет на сервер запрос с данными
     * для входа (email и пароль). При успешном ответе сохраняет access_token и
     * userId в UserSession и осуществляет переход на главный экран (home),
     * очищая стек навигации от экрана входа. В случае ошибки авторизации или
     * сетевой ошибки устанавливает текст диалогового окна и флаг его отображения.
     */
    fun signIn(signInRequest: SignInRequest, navController: NavController) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.userManagementService.signIn(signInRequest)
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        // предполагаем, что в SignInResponse есть поля access_token и user.id
                        val accessToken = body.access_token
                        val userId = body.user.id

                        UserSession.accessToken = accessToken
                        UserSession.userId = userId
                    }

                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                } else {
                    dialogText.value = "Неверный логин или пароль"
                    showDialog.value = true
                }
            } catch (e: Exception) {
                dialogText.value = "Ошибка: ${e.message}"
                showDialog.value = true
            }
        }
    }
}