package com.example.mymobilepractic.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.mymobilepractic.ui.viewModel.NewPasswordViewModel

/**
 * Экран для установки нового пароля после подтверждения OTP.
 * Передается email, полученный из OTP‑экрана.
 *
 * @param navController Навигационный контроллер для возврата или перехода
 * @param email Email, на который пришел OTP, и который используется для сброса пароля
 * @param viewModel Вьюмодель для управления состоянием
 */
@Composable
fun NewPasswordScreen(
    navController: NavHostController,
    email: String, // ВАЖНО: сюда передаём email из OTP‑экрана
    viewModel: NewPasswordViewModel = viewModel()
) {
    // Храним введенный новый пароль
    var password by remember { mutableStateOf("") }
    // Храним подтверждение пароля
    var confirmPassword by remember { mutableStateOf("") }

    // Валидируем пароль: минимум 6 символов и совпадение с подтверждением
    val isValid = password.length >= 6 && password == confirmPassword

    // Основной контейнер с фоном белого цвета
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        // Колонка для вертикального расположения элементов
        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            Spacer(modifier = Modifier.height(50.dp))
            // Кнопка "Назад" для возврата назад
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFF7F7F7))
                    .clickable { navController.popBackStack() }, // возвращает на предыдущий экран
                contentAlignment = Alignment.Center
            ) {
                // Можно разместить иконку или оставить пустым
            }

            Spacer(modifier = Modifier.height(30.dp))
            // Заголовок экрана
            Text(
                "Задать Новый Пароль",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            // Подзаголовок с инструкцией
            Text(
                "Установите Новый Пароль Для Входа В\nВашу Учетную Запись",
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(40.dp))
            // Поле для ввода пароля
            Text("Пароль", fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = { Text("********") },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFF7F7F7),
                    focusedContainerColor = Color(0xFFF7F7F7),
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))
            // Поле для подтверждения пароля
            Text("Подтверждение пароля", fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = { Text("********") },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFF7F7F7),
                    focusedContainerColor = Color(0xFFF7F7F7),
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(30.dp))
            // Кнопка "Сохранить"
            Button(
                onClick = {
                    // Тут предполагается вызов логики сохранения нового пароля
                    // Например, можно вызвать функцию из viewModel, передав email и новые пароли
                },
                enabled = isValid && !viewModel.isLoading.value, // блокируем, если не валидно или идет загрузка
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF48B2E7),
                    disabledContainerColor = Color(0xFF2B6B8B),
                    contentColor = Color.White
                )
            ) {
                // Показываем индикатор загрузки, если идет процесс
                if (viewModel.isLoading.value) {
                    CircularProgressIndicator(
                        color = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Text("Сохранить")
                }
            }
        }
    }
}