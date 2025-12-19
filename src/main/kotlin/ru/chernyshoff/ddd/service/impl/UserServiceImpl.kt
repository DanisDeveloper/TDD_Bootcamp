package ru.chernyshoff.ddd.service.impl

import org.springframework.stereotype.Service
import ru.chernyshoff.ddd.domain.User
import ru.chernyshoff.ddd.repository.UserRepository
import ru.chernyshoff.ddd.service.UserService

@Service
class UserServiceImpl(private val userRepository: UserRepository) : UserService {

    override fun create(user: User): User? {
        return userRepository.save(user)
    }

    override fun update(user: User) {
        userRepository.update(user)
    }

    override fun get(id: String): User? {
        return userRepository.find(id)
    }

    override fun delete(id: String) {
        userRepository.delete(id)
    }

}
