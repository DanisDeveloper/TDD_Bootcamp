package ru.chernyshoff.ddd.repository

import ru.chernyshoff.ddd.domain.Project
import java.util.*

interface ProjectRepository {
    fun save(project: Project?): String?

    fun find(id: String?): Optional<Project?>?

    fun update(project: Project?)

    fun delete(id: String?)
}
