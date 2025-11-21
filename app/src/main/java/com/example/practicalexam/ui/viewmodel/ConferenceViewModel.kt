package com.example.practicalexam.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicalexam.data.model.Conference
import com.example.practicalexam.data.repository.ConferenceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ConferenceViewModel(
    private val repository: ConferenceRepository = ConferenceRepository()
) : ViewModel() {
    
    private val _conference = MutableStateFlow<Conference?>(null)
    val conference: StateFlow<Conference?> = _conference.asStateFlow()
    
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    init {
        loadConference()
    }
    
    private fun loadConference() {
        viewModelScope.launch {
            _isLoading.value = true
            repository.getConference().collect { conferenceData ->
                _conference.value = conferenceData
                _isLoading.value = false
            }
        }
    }
    
    fun getSpeakerById(id: String) = repository.getSpeakerById(id)
    
    fun getSessionsByDate(date: String) = repository.getSessionsByDate(date)
    
    fun getCurrentOrNextSession() = repository.getCurrentOrNextSession()
    
    fun getAverageRating() = repository.getAverageRating()
}

