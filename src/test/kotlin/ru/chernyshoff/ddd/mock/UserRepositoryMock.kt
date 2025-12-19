package ru.chernyshoff.ddd.mock

import org.springframework.stereotype.Component
import ru.chernyshoff.ddd.repository.UserRepository
import ru.chernyshoff.ddd.domain.User
import java.util.Optional
import java.util.UUID

@Component
class UserRepositoryMock(private val userStorageMock: MutableMap<String, User>) : UserRepository {

    override fun save(user: User): User? {

        val uuid = UUID.randomUUID().toString()
        userStorageMock[uuid] = user.copy(id = uuid)
        return userStorageMock[uuid]
    }

    override fun find(id: String): User? {
        return userStorageMock[id]
    }

    override fun update(user: User) {
        user.id
            ?.let { userStorageMock[it] = user }
            ?: throw IllegalStateException("User id must not be null")

    }

    override fun delete(id: String) {
        userStorageMock.remove(id)
    }


}