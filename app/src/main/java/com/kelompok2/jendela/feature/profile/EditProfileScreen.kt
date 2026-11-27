package com.kelompok2.jendela.feature.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kelompok2.jendela.data.account.UserAccount
import com.kelompok2.jendela.feature.pelatihan.JendelaHeader
import com.kelompok2.jendela.feature.pelatihan.TrainingSamples
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    account: UserAccount,
    onSave: (
        username: String,
        email: String,
        phone: String,
        birthDate: String,
        location: String,
        interests: String
    ) -> Unit,
    onBack: () -> Unit,
    onCoursesClick: () -> Unit,
    onBusinessClick: () -> Unit
) {
    var username by remember(account.id) {
        mutableStateOf(
            account.username.ifBlank {
                account.email.substringBefore("@")
            }
        )
    }
    var email by remember(account.id) {
        mutableStateOf(account.email)
    }
    var phone by remember(account.id) {
        mutableStateOf(account.phone)
    }
    var birthDate by remember(account.id) {
        mutableStateOf(account.birthDate)
    }
    var location by remember(account.id) {
        mutableStateOf(account.location)
    }
    var showDatePicker by remember { mutableStateOf(false) }

    val selectedInterests = remember(account.id) {
        mutableStateListOf<String>().apply {
            addAll(
                account.interests
                    .split("|")
                    .filter { it.isNotBlank() }
            )
        }
    }

    val availableInterests = remember {
        TrainingSamples.items
            .map { it.skill }
            .distinct()
            .sorted()
    }

    val dateFormat = remember {
        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).apply {
            isLenient = false
            timeZone = TimeZone.getTimeZone("UTC")
        }
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = runCatching {
            dateFormat.parse(account.birthDate)?.time
        }.getOrNull()
    )

    val green = Color(0xFF3A6B4C)
    val validEmail = Regex(
        "^[A-Za-z0-9._%+-]+@gmail\\.com$",
        RegexOption.IGNORE_CASE
    ).matches(email.trim())

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.Black,
        unfocusedTextColor = Color.Black,
        errorTextColor = Color.Black,
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White,
        errorContainerColor = Color.White,
        cursorColor = green,
        errorCursorColor = green
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9F8))
    ) {
        JendelaHeader(
            selectedPage = "profile",
            onLogoClick = onBack,
            onCoursesClick = onCoursesClick,
            onBusinessClick = onBusinessClick,
            onProfileClick = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            TextButton(onClick = onBack) {
                Text("← Kembali ke Profile", color = green)
            }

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
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Edit Profile",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = green
                    )

                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Username") },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        isError = email.isNotBlank() && !validEmail,
                        supportingText = {
                            if (email.isNotBlank() && !validEmail) {
                                Text("Gunakan alamat email @gmail.com")
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email
                        ),
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Nomor telepon") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Phone
                        ),
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = birthDate,
                        onValueChange = {},
                        label = { Text("Tanggal lahir") },
                        placeholder = { Text("dd/mm/yyyy") },
                        readOnly = true,
                        trailingIcon = {
                            TextButton(
                                onClick = { showDatePicker = true }
                            ) {
                                Text("Pilih", color = green)
                            }
                        },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = location,
                        onValueChange = { location = it },
                        label = { Text("Lokasi") },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Minat keterampilan",
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )

                    Text(
                        text = "Pilih satu atau lebih. Geser untuk melihat pilihan lain.",
                        fontSize = 12.sp,
                        color = Color.DarkGray
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(availableInterests) { skill ->
                            FilterChip(
                                selected = skill in selectedInterests,
                                onClick = {
                                    if (skill in selectedInterests) {
                                        selectedInterests.remove(skill)
                                    } else {
                                        selectedInterests.add(skill)
                                    }
                                },
                                label = { Text(skill) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            onSave(
                                username.trim(),
                                email.trim(),
                                phone.trim(),
                                birthDate.trim(),
                                location.trim(),
                                selectedInterests.joinToString("|")
                            )
                        },
                        enabled = username.isNotBlank() && validEmail,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = green
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save")
                    }
                }
            }
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            birthDate = dateFormat.format(Date(millis))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("Pilih")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDatePicker = false }
                ) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}