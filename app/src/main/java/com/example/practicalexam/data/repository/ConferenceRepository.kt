package com.example.practicalexam.data.repository

import com.example.practicalexam.data.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ConferenceRepository {
    
    private val mockConference = Conference(
        title = "Tech Conference 2025",
        subtitle = "Innovation Meets Technology",
        date = "March 15-17, 2025",
        location = "San Francisco Convention Center",
        description = "Join us for the most exciting tech conference of the year. Explore cutting-edge technologies, network with industry leaders, and discover the future of innovation.",
        speakers = listOf(
            Speaker(
                id = "1",
                name = "Sarah Johnson",
                designation = "Chief Technology Officer",
                bio = "Sarah is a visionary leader with 15+ years of experience in software architecture and cloud computing. She has led multiple successful digital transformation initiatives.",
                profileImageUrl = "https://i.pravatar.cc/150?img=1",
                company = "Tech Innovations Inc.",
                topics = listOf("Cloud Computing", "AI/ML", "Architecture")
            ),
            Speaker(
                id = "2",
                name = "Michael Chen",
                designation = "Senior Android Engineer",
                bio = "Michael is an expert in mobile development with a passion for creating beautiful, performant Android applications. He's contributed to several open-source projects.",
                profileImageUrl = "https://i.pravatar.cc/150?img=12",
                company = "Google",
                topics = listOf("Android", "Jetpack Compose", "Kotlin")
            ),
            Speaker(
                id = "3",
                name = "Emily Rodriguez",
                designation = "UX Design Lead",
                bio = "Emily specializes in creating intuitive user experiences that delight users. Her designs have won multiple awards and have been featured in design publications.",
                profileImageUrl = "https://i.pravatar.cc/150?img=5",
                company = "Design Studio Pro",
                topics = listOf("UX Design", "Material Design", "Accessibility")
            ),
            Speaker(
                id = "4",
                name = "David Kim",
                designation = "AI Research Scientist",
                bio = "David is at the forefront of AI research, focusing on machine learning applications in healthcare and finance. He holds a PhD in Computer Science from MIT.",
                profileImageUrl = "https://i.pravatar.cc/150?img=9",
                company = "AI Labs",
                topics = listOf("Machine Learning", "Deep Learning", "NLP")
            ),
            Speaker(
                id = "5",
                name = "Lisa Anderson",
                designation = "DevOps Engineer",
                bio = "Lisa is passionate about automation, CI/CD, and cloud infrastructure. She helps teams deliver software faster and more reliably.",
                profileImageUrl = "https://i.pravatar.cc/150?img=47",
                company = "Cloud Solutions",
                topics = listOf("DevOps", "Kubernetes", "CI/CD")
            )
        ),
        sessions = listOf(
            Session(
                id = "1",
                title = "Keynote: The Future of Mobile Development",
                description = "Join us for an inspiring keynote session exploring the latest trends and innovations in mobile development. We'll discuss emerging technologies, best practices, and what the future holds for mobile apps.",
                speakerId = "2",
                startTime = "09:00",
                endTime = "10:00",
                venue = "Main Hall",
                date = "2025-03-15",
                category = "Keynote"
            ),
            Session(
                id = "2",
                title = "Building Beautiful UIs with Jetpack Compose",
                description = "Learn how to create stunning, performant user interfaces using Jetpack Compose. We'll cover advanced techniques, animations, and best practices for modern Android development.",
                speakerId = "2",
                startTime = "10:30",
                endTime = "11:30",
                venue = "Room A",
                date = "2025-03-15",
                category = "Workshop"
            ),
            Session(
                id = "3",
                title = "Designing for Accessibility",
                description = "Discover how to create inclusive applications that work for everyone. We'll explore accessibility best practices, testing strategies, and real-world examples.",
                speakerId = "3",
                startTime = "11:00",
                endTime = "12:00",
                venue = "Room B",
                date = "2025-03-15",
                category = "Design"
            ),
            Session(
                id = "4",
                title = "Cloud Architecture Patterns",
                description = "Explore modern cloud architecture patterns and learn how to design scalable, resilient systems. We'll discuss microservices, serverless, and hybrid cloud solutions.",
                speakerId = "1",
                startTime = "14:00",
                endTime = "15:00",
                venue = "Main Hall",
                date = "2025-03-15",
                category = "Architecture"
            ),
            Session(
                id = "5",
                title = "Introduction to Machine Learning",
                description = "A beginner-friendly introduction to machine learning concepts and applications. No prior experience required!",
                speakerId = "4",
                startTime = "15:30",
                endTime = "16:30",
                venue = "Room A",
                date = "2025-03-15",
                category = "AI/ML"
            ),
            Session(
                id = "6",
                title = "DevOps Best Practices",
                description = "Learn how to streamline your development workflow with modern DevOps practices. We'll cover CI/CD pipelines, infrastructure as code, and monitoring strategies.",
                speakerId = "5",
                startTime = "16:00",
                endTime = "17:00",
                venue = "Room B",
                date = "2025-03-15",
                category = "DevOps"
            ),
            Session(
                id = "7",
                title = "Advanced Kotlin Techniques",
                description = "Dive deep into advanced Kotlin features including coroutines, sealed classes, and DSLs. Perfect for experienced developers looking to level up.",
                speakerId = "2",
                startTime = "09:00",
                endTime = "10:30",
                venue = "Room A",
                date = "2025-03-16",
                category = "Workshop"
            ),
            Session(
                id = "8",
                title = "AI in Healthcare",
                description = "Explore how artificial intelligence is transforming healthcare. We'll discuss real-world applications, challenges, and future possibilities.",
                speakerId = "4",
                startTime = "10:00",
                endTime = "11:00",
                venue = "Main Hall",
                date = "2025-03-16",
                category = "AI/ML"
            )
        ),
        reviews = listOf(
            Review(
                id = "1",
                authorName = "John Smith",
                rating = 4.8f,
                comment = "Amazing conference! The sessions were insightful and the speakers were engaging. Highly recommend!",
                date = "2024-03-20"
            ),
            Review(
                id = "2",
                authorName = "Maria Garcia",
                rating = 5.0f,
                comment = "Best tech conference I've attended. Great networking opportunities and cutting-edge content.",
                date = "2024-03-18"
            ),
            Review(
                id = "3",
                authorName = "Robert Taylor",
                rating = 4.5f,
                comment = "Well-organized event with excellent speakers. The workshops were particularly valuable.",
                date = "2024-03-22"
            ),
            Review(
                id = "4",
                authorName = "Jennifer Lee",
                rating = 4.9f,
                comment = "Incredible experience! Learned so much and met amazing people. Can't wait for next year!",
                date = "2024-03-19"
            ),
            Review(
                id = "5",
                authorName = "James Wilson",
                rating = 4.7f,
                comment = "Top-notch content and organization. The venue was perfect and the schedule was well-balanced.",
                date = "2024-03-21"
            )
        )
    )
    
    fun getConference(): Flow<Conference> = flow {
        delay(1500) // Simulate network delay (< 2s as per requirement)
        emit(mockConference)
    }
    
    fun getSpeakerById(id: String): Speaker? {
        return mockConference.speakers.find { it.id == id }
    }
    
    fun getSessionsByDate(date: String): List<Session> {
        return mockConference.sessions.filter { it.date == date }
    }
    
    fun getCurrentOrNextSession(): Session? {
        // For demo purposes, return the first session
        return mockConference.sessions.firstOrNull()
    }
    
    fun getAverageRating(): Float {
        return if (mockConference.reviews.isNotEmpty()) {
            mockConference.reviews.map { it.rating }.average().toFloat()
        } else {
            0f
        }
    }
}

