package ru.chernyshoff.ddd.repository

import ru.chernyshoff.ddd.domain.Status
import java.util.*

interface StatusRepository {
    fun save(status: Status?): String?

    fun find(id: String?): Optional<Status?>?

    fun update(status: Status?)

    fun delete(id: String?)
}
