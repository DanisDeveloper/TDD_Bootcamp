package ru.chernyshoff.ddd.service

import org.springframework.stereotype.Service
import ru.chernyshoff.ddd.domain.Status

@Service
interface StatusService {
    fun create(status: Status): Status?

    fun update(status: Status)

    fun get(id: String): Status

    fun delete(id: String)
}
