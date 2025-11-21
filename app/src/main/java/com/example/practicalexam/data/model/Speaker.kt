package com.example.practicalexam.data.model

data class Speaker(
    val id: String,
    val name: String,
    val designation: String,
    val bio: String,
    val profileImageUrl: String,
    val company: String,
    val topics: List<String> = emptyList()
)

