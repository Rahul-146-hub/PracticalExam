package com.example.practicalexam.data.model

data class Session(
    val id: String,
    val title: String,
    val description: String,
    val speakerId: String,
    val startTime: String,
    val endTime: String,
    val venue: String,
    val date: String,
    val category: String
)

