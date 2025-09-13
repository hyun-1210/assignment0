package com.wafflestudio.spring2025.user.controller

import com.wafflestudio.spring2025.user.dto.GetMeResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/users")
class UserController {
    @GetMapping("/me")
    fun me(): ResponseEntity<GetMeResponse> {
        TODO("구현해주세요")
    }
}
