package ru.chernyshoff.ddd

import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import ru.chernyshoff.ddd.domain.User
import ru.chernyshoff.ddd.generator.UserGenerator

@SpringBootTest
class ApplicationTests {

    @Autowired
    lateinit var userGenerator: UserGenerator

    @Autowired
    lateinit var userStorageMock: MutableMap<String, User>

    @AfterEach
    fun tearDown(){
        userStorageMock.clear()
    }

    @Test
    fun contextLoads() {
    }
}
