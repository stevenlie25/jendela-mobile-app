package com.kelompok2.jendela.feature.jobmatching

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun JobMatchingScreen(
    viewModel: JobViewModel,
    onBackToDashboard: () -> Unit,
    modifier: Modifier = Modifier
) {
    val jobs by viewModel.jobs.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedFilter by viewModel.selectedFilter.collectAsStateWithLifecycle()
    val appliedJobs by viewModel.appliedJobs.collectAsStateWithLifecycle()

    var selectedJob by remember { mutableStateOf<Job?>(null) }

    val green = Color(0xFF3A6B4C)
    val filters = listOf(
        "All Jobs" to "Semua",
        "Eligible" to "Memenuhi syarat",
        "Not Eligible" to "Belum memenuhi"
    )

    BackHandler {
        if (selectedJob != null) {
            selectedJob = null
        } else {
            onBackToDashboard()
        }
    }

    val filteredJobs = jobs.filter { job ->
        val matchesSearch =
            job.title.contains(searchQuery, ignoreCase = true) ||
                    job.company.contains(searchQuery, ignoreCase = true) ||
                    job.location.contains(searchQuery, ignoreCase = true)

        val matchesFilter = when (selectedFilter) {
            "Eligible" -> viewModel.canApply(job)
            "Not Eligible" -> !viewModel.canApply(job)
            else -> true
        }

        matchesSearch && matchesFilter
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9F8))
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Lowongan Pekerjaan",
            modifier = Modifier.padding(top = 26.dp),
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = green
        )

        Text(
            text = "Temukan pekerjaan sesuai kursus yang telah Anda selesaikan.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.DarkGray
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = viewModel::updateSearchQuery,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Cari pekerjaan") },
            placeholder = { Text("Jabatan, perusahaan, atau lokasi") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = green,
                focusedLabelColor = green,
                cursorColor = green,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filters.forEach { (id, label) ->
                FilterChip(
                    selected = selectedFilter == id,
                    onClick = { viewModel.updateFilter(id) },
                    label = { Text(label) },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = Color.White,
                        labelColor = green,
                        selectedContainerColor = Color(0xFFDFEBE0),
                        selectedLabelColor = green
                    )
                )
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (filteredJobs.isEmpty()) {
                item {
                    Text(
                        text = "Tidak ada pekerjaan yang ditemukan.",
                        color = Color.DarkGray
                    )
                }
            }

            items(
                items = filteredJobs,
                key = { it.id }
            ) { job ->
                JobCard(
                    job = job,
                    isEligible = viewModel.canApply(job),
                    isApplied = job.id in appliedJobs,
                    onClick = { selectedJob = job }
                )
            }
        }
    }

    selectedJob?.let { job ->
        JobDetailScreen(
            job = job,
            isEligible = viewModel.canApply(job),
            isApplied = job.id in appliedJobs,
            onDismiss = { selectedJob = null },
            onApply = { viewModel.applyJob(job) }
        )
    }
}