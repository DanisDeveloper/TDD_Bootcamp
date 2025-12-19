package ru.chernyshoff.ddd.generator

import org.springframework.stereotype.Component
import ru.chernyshoff.ddd.domain.User
import java.util.*

@Component
class UserGenerator {
    fun generateUser() = User(
        name = "name",
        email = "name@mail.ru"
    )

}
