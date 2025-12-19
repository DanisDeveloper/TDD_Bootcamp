package ru.chernyshoff.ddd.service

import org.springframework.stereotype.Service
import ru.chernyshoff.ddd.domain.Task

@Service
interface TaskService {
    fun create(task: Task): Task
    fun update(task: Task)
    fun get(id: String): Task?
    fun delete(id: String)
}
