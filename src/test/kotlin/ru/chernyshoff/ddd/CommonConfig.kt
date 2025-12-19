package ru.chernyshoff.ddd

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.chernyshoff.ddd.domain.User

@Configuration
class CommonConfig {

    @Bean
    fun userStorageMock(): MutableMap<String, User> = mutableMapOf()
}