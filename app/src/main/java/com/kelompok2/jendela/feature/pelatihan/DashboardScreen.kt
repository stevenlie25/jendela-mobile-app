package com.kelompok2.jendela.feature.pelatihan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen(
    username: String,
    trainings: List<Training>,
    onTrainingClick: (Training) -> Unit,
    onCoursesClick: () -> Unit,
    onBusinessClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9F8))
    ) {
        JendelaHeader(
            selectedPage = "",
            onLogoClick = {},
            onCoursesClick = onCoursesClick,
            onBusinessClick = onBusinessClick,
            onProfileClick = onProfileClick
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 26.dp)
        ) {
            Text(
                text = "Hello, $username",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3A6B4C)
            )

            Text(
                text = "Welcome back! We're happy to see you again.",
                fontSize = 13.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Courses for you",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Text(
                text = "Explore some training opportunities available to you.",
                fontSize = 12.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(20.dp))

            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                trainings.take(3).forEach { training ->
                    TrainingCard(
                        training = training,
                        onClick = { onTrainingClick(training) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            TextButton(onClick = onCoursesClick) {
                Text(
                    text = "Lihat semua pelatihan →",
                    color = Color(0xFF3A6B4C)
                )
            }

            Spacer(modifier = Modifier.height(72.dp))
        }
    }
}