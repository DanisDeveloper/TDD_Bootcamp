package ru.chernyshoff.ddd.service

import org.springframework.stereotype.Service
import ru.chernyshoff.ddd.domain.Project

@Service
interface ProjectService {
    fun create(project: Project): Project
    fun update(project: Project)
    fun get(id: String): Project
    fun delete(id: String)
}
