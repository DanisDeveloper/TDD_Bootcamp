package ru.chernyshoff.ddd.service.impl

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.junit.jupiter.api.assertNull
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component
import ru.chernyshoff.ddd.ApplicationTests
import ru.chernyshoff.ddd.service.UserService

@Component
class UserServiceImplTest : ApplicationTests() {

    @Autowired
    lateinit var userService: UserService

    @Test
    fun create() {
        // given
        val user = userGenerator.generateUser()

        //when
        val saved = userService.create(user)

        // then
        Assertions.assertNotNull(user)
        assertEquals(user.name, saved?.name)
    }

    @Test
    fun update() {
        // given
        val user = userGenerator.generateUser()
        val createdUser = userService.create(user) ?: throw IllegalStateException("User with id ${user.id} not found")

        val updatedUser = createdUser.copy(name = "new name")

        // when
        userService.update(updatedUser)

        // then
        val found = userService.get(createdUser.id!!)
            ?: throw IllegalStateException("User not found")

        assertEquals("new name", found.name)
    }

    @Test
    fun get() {

        val user = userGenerator.generateUser()
        val createdUser = userService.create(user) ?: throw IllegalStateException("user")

        val foundUser = userService.get(createdUser.id!!) ?: throw IllegalStateException("user not found")

        assertNotNull(foundUser)
        assertEquals(foundUser.name, user.name)
    }

    @Test
    fun delete() {

        val user = userGenerator.generateUser()
        val createdUser = userService.create(user) ?: throw IllegalStateException("user not found")

        val id = createdUser.id!!
        userService.delete(id)

        assertNull(userService.get(id))

    }
}