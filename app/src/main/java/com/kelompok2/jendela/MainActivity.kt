package com.kelompok2.jendela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kelompok2.jendela.data.account.AccountRepository
import com.kelompok2.jendela.data.account.UserAccount
import com.kelompok2.jendela.data.local.JendelaDatabase
import com.kelompok2.jendela.feature.auth.LoginScreen
import com.kelompok2.jendela.feature.auth.RegisterScreen
import com.kelompok2.jendela.feature.pelatihan.CoursesScreen
import com.kelompok2.jendela.feature.pelatihan.DashboardScreen
import com.kelompok2.jendela.feature.pelatihan.EnrollmentRepository
import com.kelompok2.jendela.feature.pelatihan.JendelaHeader
import com.kelompok2.jendela.feature.pelatihan.Training
import com.kelompok2.jendela.feature.pelatihan.TrainingDetailScreen
import com.kelompok2.jendela.feature.pelatihan.TrainingRecommender
import com.kelompok2.jendela.feature.pelatihan.TrainingSamples
import com.kelompok2.jendela.feature.profile.EditProfileScreen
import com.kelompok2.jendela.feature.profile.ProfileScreen
import com.kelompok2.jendela.ui.DelaAiButton
import com.kelompok2.jendela.ui.theme.JendelaTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            JendelaTheme {
                val database = remember {
                    JendelaDatabase.getInstance(applicationContext)
                }
                val accountRepository = remember {
                    AccountRepository(database.userAccountDao())
                }
                val enrollmentRepository = remember {
                    EnrollmentRepository(database.trainingEnrollmentDao())
                }
                val scope = rememberCoroutineScope()

                var showRegister by remember { mutableStateOf(false) }
                var currentAccount by remember {
                    mutableStateOf<UserAccount?>(null)
                }
                var page by remember { mutableStateOf("dashboard") }
                var chatReturnPage by remember {
                    mutableStateOf("dashboard")
                }
                var selectedTraining by remember {
                    mutableStateOf<Training?>(null)
                }
                var message by remember { mutableStateOf("") }
                var busy by remember { mutableStateOf(false) }

                val enrolledTrainingIds by remember(currentAccount?.id) {
                    enrollmentRepository.observeTrainingIds(
                        currentAccount?.id ?: -1L
                    )
                }.collectAsState(initial = emptyList())

                fun openPage(destination: String) {
                    selectedTraining = null
                    message = ""
                    page = destination
                }

                fun openChatbot() {
                    chatReturnPage = page
                    message = ""
                    page = "chatbot"
                }

                fun closeChatbot() {
                    page = chatReturnPage
                    message = ""
                }

                fun logout() {
                    currentAccount = null
                    selectedTraining = null
                    showRegister = false
                    page = "dashboard"
                    chatReturnPage = "dashboard"
                    message = ""
                }

                BackHandler(
                    enabled = currentAccount != null &&
                            (
                                    page == "chatbot" ||
                                            selectedTraining != null ||
                                            page == "edit_profile" ||
                                            page == "evaluation"
                                    )
                ) {
                    when {
                        page == "chatbot" -> closeChatbot()
                        selectedTraining != null -> {
                            selectedTraining = null
                            message = ""
                        }
                        page == "evaluation" -> openPage("dashboard")
                        else -> openPage("profile")
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .background(Color.White)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        when {
                            currentAccount == null && showRegister -> {
                                Box(modifier = Modifier.weight(1f)) {
                                    RegisterScreen(
                                        onRegister = { email, password ->
                                            if (!busy) {
                                                busy = true
                                                message = ""
                                                scope.launch {
                                                    val result =
                                                        accountRepository.register(
                                                            email,
                                                            password
                                                        )
                                                    busy = false
                                                    result.onSuccess { account ->
                                                        currentAccount = account
                                                        page = "dashboard"
                                                    }.onFailure { error ->
                                                        message = error.message
                                                            ?: "Pendaftaran gagal"
                                                    }
                                                }
                                            }
                                        },
                                        onLoginClick = {
                                            showRegister = false
                                            message = ""
                                        }
                                    )
                                }
                            }

                            currentAccount == null -> {
                                Box(modifier = Modifier.weight(1f)) {
                                    LoginScreen(
                                        onLogin = { email, password ->
                                            if (!busy) {
                                                busy = true
                                                message = ""
                                                scope.launch {
                                                    val result =
                                                        accountRepository.login(
                                                            email,
                                                            password
                                                        )
                                                    busy = false
                                                    result.onSuccess { account ->
                                                        currentAccount = account
                                                        page = "dashboard"
                                                    }.onFailure { error ->
                                                        message = error.message
                                                            ?: "Login gagal"
                                                    }
                                                }
                                            }
                                        },
                                        onRegisterClick = {
                                            showRegister = true
                                            message = ""
                                        }
                                    )
                                }
                            }

                            page == "chatbot" -> {
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .background(Color(0xFFF8F9F8))
                                ) {
                                    JendelaHeader(
                                        selectedPage = "",
                                        onLogoClick = {
                                            openPage("dashboard")
                                        },
                                        onCoursesClick = {
                                            openPage("courses")
                                        },
                                        onBusinessClick = {
                                            openPage("business")
                                        },
                                        onProfileClick = {
                                            openPage("profile")
                                        }
                                    )

                                    TextButton(
                                        onClick = { closeChatbot() }
                                    ) {
                                        Text(
                                            text = "← Kembali",
                                            color = Color(0xFF3A6B4C)
                                        )
                                    }

                                    Text(
                                        text = "Dela AI",
                                        color = Color(0xFF3A6B4C),
                                        modifier = Modifier.padding(
                                            horizontal = 24.dp
                                        )
                                    )

                                    Text(
                                        text = "Halaman Chatbot sedang disiapkan oleh anggota tim.",
                                        modifier = Modifier.padding(24.dp),
                                        color = Color.DarkGray
                                    )
                                }
                            }

                            page == "evaluation" -> {
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .background(Color(0xFFF8F9F8))
                                ) {
                                    JendelaHeader(
                                        selectedPage = "",
                                        onLogoClick = {
                                            openPage("dashboard")
                                        },
                                        onCoursesClick = {
                                            openPage("courses")
                                        },
                                        onBusinessClick = {
                                            openPage("business")
                                        },
                                        onProfileClick = {
                                            openPage("profile")
                                        }
                                    )

                                    TextButton(
                                        onClick = {
                                            openPage("dashboard")
                                        }
                                    ) {
                                        Text(
                                            text = "← Kembali ke Dashboard",
                                            color = Color(0xFF3A6B4C)
                                        )
                                    }

                                    Text(
                                        text = "Evaluasi Berkala",
                                        color = Color(0xFF3A6B4C),
                                        modifier = Modifier.padding(
                                            horizontal = 24.dp
                                        )
                                    )

                                    Text(
                                        text = "Halaman ini akan dihubungkan ke fitur two-way assessment. Pengisian evaluasi belum tersedia.",
                                        color = Color.DarkGray,
                                        modifier = Modifier.padding(24.dp)
                                    )
                                }
                            }

                            selectedTraining != null -> {
                                Box(modifier = Modifier.weight(1f)) {
                                    TrainingDetailScreen(
                                        training = selectedTraining!!,
                                        isEnrolled = selectedTraining!!.id in
                                                enrolledTrainingIds,
                                        onBack = {
                                            selectedTraining = null
                                            message = ""
                                        },
                                        onEnroll = {
                                            val userId = currentAccount?.id
                                            val trainingId = selectedTraining?.id

                                            if (
                                                !busy &&
                                                userId != null &&
                                                trainingId != null
                                            ) {
                                                busy = true
                                                message = ""
                                                scope.launch {
                                                    val result =
                                                        enrollmentRepository.enroll(
                                                            userId,
                                                            trainingId
                                                        )
                                                    busy = false
                                                    result.onFailure { error ->
                                                        message = error.message
                                                            ?: "Pendaftaran gagal"
                                                    }
                                                }
                                            }
                                        }
                                    )
                                }
                            }

                            page == "courses" -> {
                                Box(modifier = Modifier.weight(1f)) {
                                    CoursesScreen(
                                        trainings = TrainingSamples.items,
                                        onTrainingClick = { training ->
                                            selectedTraining = training
                                            message = ""
                                        },
                                        onDashboardClick = {
                                            openPage("dashboard")
                                        },
                                        onBusinessClick = {
                                            openPage("business")
                                        },
                                        onProfileClick = {
                                            openPage("profile")
                                        }
                                    )
                                }
                            }

                            page == "edit_profile" -> {
                                Box(modifier = Modifier.weight(1f)) {
                                    EditProfileScreen(
                                        account = currentAccount!!,
                                        onSave = {
                                                username,
                                                email,
                                                phone,
                                                birthDate,
                                                location,
                                                interests ->
                                            val account = currentAccount

                                            if (!busy && account != null) {
                                                busy = true
                                                message = ""
                                                scope.launch {
                                                    val result =
                                                        accountRepository.updateProfile(
                                                            account = account,
                                                            username = username,
                                                            email = email,
                                                            phone = phone,
                                                            birthDate = birthDate,
                                                            location = location,
                                                            interests = interests
                                                        )
                                                    busy = false
                                                    result.onSuccess { updated ->
                                                        currentAccount = updated
                                                        page = "profile"
                                                    }.onFailure { error ->
                                                        message = error.message
                                                            ?: "Profil gagal disimpan"
                                                    }
                                                }
                                            }
                                        },
                                        onBack = {
                                            openPage("profile")
                                        },
                                        onCoursesClick = {
                                            openPage("courses")
                                        },
                                        onBusinessClick = {
                                            openPage("business")
                                        }
                                    )
                                }
                            }

                            page == "profile" -> {
                                val enrolledTrainings =
                                    enrolledTrainingIds.mapNotNull { id ->
                                        TrainingSamples.items.find {
                                            it.id == id
                                        }
                                    }

                                Box(modifier = Modifier.weight(1f)) {
                                    ProfileScreen(
                                        account = currentAccount!!,
                                        enrolledTrainings = enrolledTrainings,
                                        onTrainingClick = { training ->
                                            selectedTraining = training
                                            message = ""
                                        },
                                        onEditClick = {
                                            openPage("edit_profile")
                                        },
                                        onDashboardClick = {
                                            openPage("dashboard")
                                        },
                                        onCoursesClick = {
                                            openPage("courses")
                                        },
                                        onBusinessClick = {
                                            openPage("business")
                                        },
                                        onLogout = { logout() }
                                    )
                                }
                            }

                            page == "business" -> {
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .background(Color(0xFFF8F9F8))
                                ) {
                                    JendelaHeader(
                                        selectedPage = "business",
                                        onLogoClick = {
                                            openPage("dashboard")
                                        },
                                        onCoursesClick = {
                                            openPage("courses")
                                        },
                                        onBusinessClick = {},
                                        onProfileClick = {
                                            openPage("profile")
                                        }
                                    )

                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(24.dp),
                                        verticalArrangement = Arrangement.Center,
                                        horizontalAlignment =
                                            Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = "Halaman Business sedang disiapkan.",
                                            textAlign = TextAlign.Center,
                                            color = Color.Black
                                        )
                                    }
                                }
                            }

                            else -> {
                                val account = currentAccount!!
                                val username = account.username.ifBlank {
                                    account.email.substringBefore("@")
                                }
                                val recommendedTrainings =
                                    TrainingRecommender.recommend(
                                        trainings = TrainingSamples.items,
                                        interests = account.interests
                                    )

                                Box(modifier = Modifier.weight(1f)) {
                                    DashboardScreen(
                                        username = username,
                                        trainings = recommendedTrainings,
                                        onTrainingClick = { training ->
                                            selectedTraining = training
                                            message = ""
                                        },
                                        onCoursesClick = {
                                            openPage("courses")
                                        },
                                        onBusinessClick = {
                                            openPage("business")
                                        },
                                        onProfileClick = {
                                            openPage("profile")
                                        },
                                        onEvaluationClick = {
                                            openPage("evaluation")
                                        }
                                    )
                                }
                            }
                        }

                        if (busy) {
                            CircularProgressIndicator(
                                modifier = Modifier.align(
                                    Alignment.CenterHorizontally
                                ),
                                color = Color(0xFF3A6B4C)
                            )

                            Text(
                                text = "Sedang memproses...",
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth(),
                                color = Color.Black
                            )
                        }

                        if (message.isNotEmpty()) {
                            Text(
                                text = message,
                                color = Color(0xFFB3261E),
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp)
                            )
                        }
                    }

                    if (
                        currentAccount != null &&
                        page != "chatbot" &&
                        !busy
                    ) {
                        DelaAiButton(
                            onClick = { openChatbot() },
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(
                                    end = 20.dp,
                                    bottom = 20.dp
                                )
                        )
                    }
                }
            }
        }
    }
}