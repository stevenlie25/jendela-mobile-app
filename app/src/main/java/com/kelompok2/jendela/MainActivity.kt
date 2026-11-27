package com.kelompok2.jendela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.kelompok2.jendela.feature.assessment.ui.AssessmentRoute
import com.kelompok2.jendela.ui.components.JendelaNavItem
import com.kelompok2.jendela.ui.components.JendelaTopBar
import com.kelompok2.jendela.ui.theme.JendelaColors
import com.kelompok2.jendela.ui.theme.JendelaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            JendelaTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = JendelaColors.Surface,
                    topBar = {
                        JendelaTopBar(
                            logo = painterResource(R.drawable.jendela_logo),
                            items = listOf(
                                JendelaNavItem("courses", "Courses"),
                                JendelaNavItem("business", "Business"),
                                JendelaNavItem("profile", "Profile")
                            ),
                            activeId = null,
                            onNavigate = { destination ->
                                android.widget.Toast.makeText(
                                    this@MainActivity,
                                    "Tujuan: $destination",
                                    android.widget.Toast.LENGTH_SHORT
                                ).show()
                            },
                            enableNavigation = true
                        )
                    }
                ) { innerPadding ->
                    AssessmentRoute(
                        placementId = "placement-001",
                        onBackToDashboard = { finish() },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}