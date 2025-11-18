package com.example.frameup.network

import com.example.frameup.models.BasicResponse
import com.example.frameup.models.LoginRequest
import com.example.frameup.models.LoginResponse
import com.example.frameup.models.SignUpRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    // 로그인
    @POST("auth/login")   // ⚠️ 실제 서버 경로에 맞게 나중에 수정 가능
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse      // ✅ ApiResponse 제거

    // 회원가입
    @POST("auth/signup")  // ⚠️ 실제 서버 경로에 맞게 나중에 수정 가능
    suspend fun signUp(
        @Body request: SignUpRequest
    ): BasicResponse      // ✅ ApiResponse 제거
}