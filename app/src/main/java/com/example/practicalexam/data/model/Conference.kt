package com.example.practicalexam.data.model

data class Conference(
    val title: String,
    val subtitle: String,
    val date: String,
    val location: String,
    val description: String,
    val speakers: List<Speaker>,
    val sessions: List<Session>,
    val reviews: List<Review>
)

