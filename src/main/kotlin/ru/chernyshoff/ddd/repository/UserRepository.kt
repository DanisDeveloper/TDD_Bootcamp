package ru.chernyshoff.ddd.repository

import ru.chernyshoff.ddd.domain.User
import java.util.*


interface UserRepository {
    fun save(user: User): User?

    fun find(id: String): User?

    fun update(user: User)

    fun delete(id: String)
}
