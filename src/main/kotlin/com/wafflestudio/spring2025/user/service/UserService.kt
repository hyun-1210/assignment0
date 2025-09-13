package com.wafflestudio.spring2025.user.service

import com.wafflestudio.spring2025.user.dto.core.UserDto
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService {
    fun register(
        username: String,
        password: String,
    ): UserDto {
        TODO("구현해주세요")
    }

    @Transactional(readOnly = true)
    fun login(
        username: String,
        password: String,
    ): String {
        TODO("구현해주세요")
    }
}
