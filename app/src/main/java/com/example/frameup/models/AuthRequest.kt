package com.example.frameup.models

// 회원가입 요청에 사용할 데이터
data class SignUpRequest(
    val email: String,
    val password: String,
    val nickname: String
)

// 로그인 요청에 사용할 데이터
data class LoginRequest(
    val email: String,
    val password: String
)