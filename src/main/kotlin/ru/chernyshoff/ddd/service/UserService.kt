package ru.chernyshoff.ddd.service

import ru.chernyshoff.ddd.domain.User

interface UserService {
    fun create(user: User): User?
    fun update(user: User)
    fun get(id: String): User?
    fun delete(id: String)
}
