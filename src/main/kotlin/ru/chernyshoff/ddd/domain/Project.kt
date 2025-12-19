package ru.chernyshoff.ddd.domain

import java.time.LocalDateTime

data class Project(
    val id: String,
    val title: String,
    val description: String,
    val createdAt: LocalDateTime,
    val ownerId: String,
    val tasks: MutableList<Task> = mutableListOf(),
)
