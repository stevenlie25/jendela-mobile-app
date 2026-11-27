package com.kelompok2.jendela.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kelompok2.jendela.ui.components.DelaAiScaffold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, currentRoute: String?) {
    DelaAiScaffold(
        navController = navController,
        currentRoute = currentRoute,
        topBar = {
            TopAppBar(
                title = { Text("Jendela - Beranda") }
            )
        }
    ) { innerPadding ->
        // Plain page home aja
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "Halaman Beranda Sederhana",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Gulir (scroll) layar ke bawah untuk menguji bahwa ikon pop-up bundar di sudut kanan bawah memiliki posisi yang konstan dan tetap (statis) meskipun halaman di-scroll.",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(24.dp))

            repeat(20) { index ->
                Text(
                    text = "Baris teks uji scroll nomor ${index + 1}. Ikon pop-up AI di pojok kanan bawah akan terus berada di posisi yang sama dan tidak ikut bergeser.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = 12.dp)
                )
            }
        }
    }
}
