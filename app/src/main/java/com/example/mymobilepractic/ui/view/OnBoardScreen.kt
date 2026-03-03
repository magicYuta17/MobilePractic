package com.example.mymobilepractic.ui.view

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.mymobilepractic.R
import kotlinx.coroutines.launch
import kotlin.text.isNotEmpty



/**
 * @author Nikita Konkin Hokage
 * @email konkinhokage@gmail.com
 */


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(navController: NavHostController) {
    // Создаем состояние Pager для управления прокруткой страниц
    val pagerState = rememberPagerState(pageCount = { 3 }) // 3 слайда
    val coroutineScope = rememberCoroutineScope() // Для асинхронных анимаций прокрутки

    // Данные каждого слайда
    val pages = listOf(
        OnboardPageData(
            imageRes = R.drawable.onboard1,
            title = "ДОБРО\nПОЖАЛОВАТЬ",
            subtitle = "",
            isFirstPage = true
        ),
        OnboardPageData(
            imageRes = R.drawable.onboard2,
            title = "Начнем\nпутешествие",
            subtitle = "Умная, великолепная и модная\nколлекция. Изучите сейчас",
            isFirstPage = false
        ),
        OnboardPageData(
            imageRes = R.drawable.onboard3,
            title = "У Вас Есть Сила,\nЧтобы",
            subtitle = "В вашей комнате много красивых\nи привлекательных растений",
            isFirstPage = false
        )
    )

    // Фон градиентного цвета с вертикальным градиентом
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF48B2E7),
                        Color(0xFF44A9DC),
                        Color(0xFF2B6B8B)
                    )
                )
            )
    ) {
        // Основной контейнер с отступами
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.SpaceBetween // Распределение по вертикали
        ) {
            Spacer(modifier = Modifier.height(16.dp)) // Верхний отступ

            // Свайпинг страниц с помощью HorizontalPager
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f) // Заполняет большую часть экрана
            ) { page ->
                // Отрисовка каждого слайда
                OnboardPage(
                    data = pages[page]
                )
            }

            // Колонка для индикаторов и кнопки
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Строка с индикаторами страницы
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 16.dp)
                ) {
                    // Генерируем индикаторы в зависимости от количества страниц
                    repeat(pagerState.pageCount) { index ->
                        val isSelected = pagerState.currentPage == index
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                // ширина: 24dp для выбранной, 8dp для невыбранной
                                .width(if (isSelected) 24.dp else 8.dp)
                                .height(6.dp)
                                // фон у индикаторов: выделенный или полупрозрачный
                                .background(
                                    color = if (isSelected) Color.White else Color(0x55FFFFFF),
                                    shape = RoundedCornerShape(3.dp)
                                )
                        )
                    }
                }

                // Кнопка действия (Далее / Завершить)
                Button(
                    onClick = {
                        // Обработка нажатия — анимация или переход
                        coroutineScope.launch {
                            if (pagerState.currentPage < pagerState.pageCount - 1) {
                                // Переход на следующую страницу
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            } else {
                                // Завершение онбординга — переход на экран регистрации
                                navController.navigate("register")
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(20.dp),
                    // Цвета кнопки и текста
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color(0xFF48B2E7)
                    )
                ) {
                    // Текст на кнопке: "Далее" или "Завершить"
                    Text(
                        text = if (pagerState.currentPage == pagerState.pageCount - 1) "Завершить" else "Далее",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

// Данные для каждого слайда
data class OnboardPageData(
    val imageRes: Int,
    val title: String,
    val subtitle: String,
    val isFirstPage: Boolean
)

// Компонент для отображения отдельного слайда
@Composable
fun OnboardPage(
    data: OnboardPageData
) {
    // Колонка для всего содержимого слайда
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 0.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Специальное позиционирование и изображение для первого слайда
        if (data.isFirstPage) {
            Image(
                painter = painterResource(id = data.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth() // немного больше ширины экрана
                    .height(320.dp)
                    .offset(x = 20.dp, y = (-20).dp)
            )
        } else {
            // Стандартное позиционирование для остальных слайдов
            Image(
                painter = painterResource(id = data.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .offset(y = (-40).dp)
            )
        }

        Spacer(modifier = Modifier.height(if (data.isFirstPage) 24.dp else 16.dp))

        // Заголовок
        Text(
            text = data.title,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        // Если есть подкрепляющий текст, отображаем его
        if (data.subtitle.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = data.subtitle,
                fontSize = 14.sp,
                color = Color(0xFFE0E0E0),
                textAlign = TextAlign.Center
            )
        }
    }
}