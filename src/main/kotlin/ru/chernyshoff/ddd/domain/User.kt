package ru.chernyshoff.ddd.domain

data class User(
    val id: String? = null,
    val name: String,
    val email: String,
    val projects: MutableList<Project> = mutableListOf(),
)
