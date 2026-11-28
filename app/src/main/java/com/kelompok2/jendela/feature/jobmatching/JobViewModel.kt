package com.kelompok2.jendela.feature.jobmatching

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class JobViewModel(
    private val repository: JobRepository = JobRepository()
) : ViewModel() {

    private val _jobs = MutableStateFlow(repository.getAllJobs())
    val jobs: StateFlow<List<Job>> = _jobs.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedFilter = MutableStateFlow("All Jobs")
    val selectedFilter: StateFlow<String> = _selectedFilter.asStateFlow()

    private val _appliedJobs = MutableStateFlow<Set<String>>(emptySet())
    val appliedJobs: StateFlow<Set<String>> = _appliedJobs.asStateFlow()

    private val completedCourseIds = repository.getCompletedCourseIds()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateFilter(filter: String) {
        _selectedFilter.value = filter
    }

    fun canApply(job: Job): Boolean {
        return job.requiredCourseIds.all { courseId ->
            courseId in completedCourseIds
        }
    }

    fun applyJob(job: Job) {
        if (canApply(job)) {
            _appliedJobs.value = _appliedJobs.value + job.id
        }
    }

    fun getFilteredJobs(): List<Job> {
        return _jobs.value.filter { job ->
            val matchesSearch =
                job.title.contains(_searchQuery.value, ignoreCase = true) ||
                        job.company.contains(_searchQuery.value, ignoreCase = true) ||
                        job.location.contains(_searchQuery.value, ignoreCase = true)

            val matchesFilter = when (_selectedFilter.value) {
                "Eligible" -> canApply(job)
                "Not Eligible" -> !canApply(job)
                else -> true
            }

            matchesSearch && matchesFilter
        }
    }
}