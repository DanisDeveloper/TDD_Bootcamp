package ru.chernyshoff.ddd.domain

import java.time.LocalDateTime

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val status: Status,
    val priority: String,
    val createdAt: LocalDateTime,
    val projectId: String
)
