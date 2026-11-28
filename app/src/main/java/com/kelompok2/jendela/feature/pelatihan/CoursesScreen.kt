package com.kelompok2.jendela.feature.pelatihan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CoursesScreen(
    trainings: List<Training>,
    onTrainingClick: (Training) -> Unit,
    onDashboardClick: () -> Unit,
    onBusinessClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selectedLocation by remember { mutableStateOf("Semua lokasi") }
    var selectedSkill by remember { mutableStateOf("Semua keterampilan") }
    var locationMenuOpen by remember { mutableStateOf(false) }
    var skillMenuOpen by remember { mutableStateOf(false) }

    val locations =
        listOf("Semua lokasi") + trainings.map { it.location }.distinct().sorted()
    val skills =
        listOf("Semua keterampilan") + trainings.map { it.skill }.distinct().sorted()

    val visibleTrainings = trainings.filter { training ->
        training.title.contains(query.trim(), ignoreCase = true) &&
                (selectedLocation == "Semua lokasi" ||
                        training.location == selectedLocation) &&
                (selectedSkill == "Semua keterampilan" ||
                        training.skill == selectedSkill)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9F8))
    ) {
        JendelaHeader(
            selectedPage = "courses",
            onLogoClick = onDashboardClick,
            onCoursesClick = {},
            onBusinessClick = onBusinessClick,
            onProfileClick = onProfileClick
        )

        Text(
            text = "Explore Courses",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3A6B4C)
        )

        Text(
            text = "Discover the perfect course to unlock your potential.",
            modifier = Modifier.padding(start = 24.dp, end = 24.dp),
            fontSize = 13.sp,
            color = Color.DarkGray
        )

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Search by name") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, top = 18.dp)
        )

        androidx.compose.foundation.layout.Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                OutlinedButton(
                    onClick = { locationMenuOpen = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = selectedLocation,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontSize = 11.sp
                    )
                }

                DropdownMenu(
                    expanded = locationMenuOpen,
                    onDismissRequest = { locationMenuOpen = false }
                ) {
                    locations.forEach { location ->
                        DropdownMenuItem(
                            text = { Text(location) },
                            onClick = {
                                selectedLocation = location
                                locationMenuOpen = false
                            }
                        )
                    }
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                OutlinedButton(
                    onClick = { skillMenuOpen = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = selectedSkill,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontSize = 11.sp
                    )
                }

                DropdownMenu(
                    expanded = skillMenuOpen,
                    onDismissRequest = { skillMenuOpen = false }
                ) {
                    skills.forEach { skill ->
                        DropdownMenuItem(
                            text = { Text(skill) },
                            onClick = {
                                selectedSkill = skill
                                skillMenuOpen = false
                            }
                        )
                    }
                }
            }
        }

        if (visibleTrainings.isEmpty()) {
            Text(
                text = "Tidak ada pelatihan yang cocok.",
                modifier = Modifier.padding(24.dp),
                color = Color.DarkGray
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    start = 24.dp,
                    end = 24.dp,
                    top = 8.dp,
                    bottom = 24.dp
                ),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(visibleTrainings, key = { it.id }) { training ->
                    TrainingCard(
                        training = training,
                        onClick = { onTrainingClick(training) }
                    )
                }
            }
        }
    }
}