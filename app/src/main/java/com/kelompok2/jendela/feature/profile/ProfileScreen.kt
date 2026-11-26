package com.kelompok2.jendela.feature.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kelompok2.jendela.feature.pelatihan.JendelaHeader
import com.kelompok2.jendela.feature.pelatihan.Training
import com.kelompok2.jendela.feature.pelatihan.TrainingCard

@Composable
fun ProfileScreen(
    email: String,
    enrolledTrainings: List<Training>,
    onTrainingClick: (Training) -> Unit,
    onDashboardClick: () -> Unit,
    onCoursesClick: () -> Unit,
    onBusinessClick: () -> Unit,
    onLogout: () -> Unit
) {
    val green = Color(0xFF3A6B4C)
    val username = email.substringBefore("@")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9F8))
    ) {
        JendelaHeader(
            selectedPage = "profile",
            onLogoClick = onDashboardClick,
            onCoursesClick = onCoursesClick,
            onBusinessClick = onBusinessClick,
            onProfileClick = {}
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 24.dp,
                end = 24.dp,
                top = 24.dp,
                bottom = 32.dp
            ),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Text(
                    text = "My Profile",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = green
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            androidx.compose.foundation.layout.Box(
                                modifier = Modifier
                                    .size(68.dp)
                                    .border(4.dp, green, CircleShape)
                                    .background(
                                        Color(0xFFE9F0EA),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = username
                                        .firstOrNull()
                                        ?.uppercase()
                                        ?: "U",
                                    fontSize = 27.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = green
                                )
                            }

                            Text(
                                text = username,
                                fontSize = 12.sp,
                                color = Color.Black
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "✉  $email",
                                fontSize = 12.sp,
                                color = Color.DarkGray
                            )
                            Text(
                                text = "Akun pengguna Jendela",
                                fontSize = 12.sp,
                                color = Color.DarkGray
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "Courses",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        if (enrolledTrainings.isEmpty()) {
                            Text(
                                text = "Kamu belum mendaftar pelatihan.",
                                color = Color.DarkGray,
                                fontSize = 13.sp
                            )
                        } else {
                            enrolledTrainings.forEach { training ->
                                Column {
                                    TrainingCard(
                                        training = training,
                                        onClick = {
                                            onTrainingClick(training)
                                        }
                                    )
                                    Text(
                                        text = "Terdaftar",
                                        color = green,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(
                                            start = 4.dp,
                                            top = 5.dp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                TextButton(onClick = onLogout) {
                    Text("Keluar", color = green)
                }
            }
        }
    }
}