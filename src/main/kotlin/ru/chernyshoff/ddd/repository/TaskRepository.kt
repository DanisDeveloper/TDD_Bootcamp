package ru.chernyshoff.ddd.repository

import ru.chernyshoff.ddd.domain.Task
import java.util.*

interface TaskRepository {
    fun save(task: Task?): String?

    fun find(id: String?): Optional<Task?>?

    fun update(task: Task?)

    fun delete(id: String?)
}
