package com.wafflestudio.spring2025.user.service

import com.wafflestudio.spring2025.user.AuthenticateException
import com.wafflestudio.spring2025.user.JwtTokenProvider
import com.wafflestudio.spring2025.user.SignUpBadPasswordException
import com.wafflestudio.spring2025.user.SignUpBadUsernameException
import com.wafflestudio.spring2025.user.SignUpUsernameConflictException
import com.wafflestudio.spring2025.user.dto.core.UserDto
import com.wafflestudio.spring2025.user.model.User
import com.wafflestudio.spring2025.user.repository.UserRepository
import org.mindrot.jbcrypt.BCrypt
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(
    private val userRepository: UserRepository,
    private val jwtTokenProvider: JwtTokenProvider,
) {
    fun register(
        username: String,
        password: String,
    ): UserDto {
        if (username.length < 4) {
            throw SignUpBadUsernameException()
        } else if (password.length < 4) {
            throw SignUpBadPasswordException()
        } else if (userRepository.findByUsername(username) != null) {
            throw SignUpUsernameConflictException()
        }
        val hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt())
        val newUser = User(username = username, password = hashedPassword)
        val savedUser = userRepository.save(newUser)
        return UserDto(savedUser)
    }

    @Transactional(readOnly = true)
    fun login(
        username: String,
        password: String,
    ): String {
        val user = userRepository.findByUsername(username)
        if (user == null || !BCrypt.checkpw(password, user.password)) {
            throw AuthenticateException()
        }
        return jwtTokenProvider.createToken(user.username)
    }
}
