package com.kelompok2.jendela.feature.pelatihan

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
    onProfileClick: () -> Unit,
    onEvaluationClick: () -> Unit
) {
    val green = Color(0xFF3A6B4C)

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
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 26.dp)
        ) {
            Text(
                text = "Hello, $username",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = green
            )

            Text(
                text = "Welcome back! We're happy to see you again.",
                fontSize = 13.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF214F38))
                    .clickable(onClick = onEvaluationClick)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Evaluasi Berkala",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )

                Button(
                    onClick = onEvaluationClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE7C777),
                        contentColor = Color(0xFF214F38)
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(
                        text = "Buka Evaluasi",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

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

            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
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
                    color = green
                )
            }

            Spacer(modifier = Modifier.height(88.dp))
        }
    }
}