package com.example.frameup.models

// 회원가입 등 단순 응답에 사용
data class BasicResponse(
    val success: Boolean,
    val message: String?
)

// 로그인 응답에 사용 (토큰, 유저 정보 등)
data class LoginResponse(
    val success: Boolean,
    val message: String?,
    val token: String?,
    val userId: Int?,
    val nickname: String?
)