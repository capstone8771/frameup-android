package com.example.frameup

import com.example.frameup.models.BasicResponse
import com.example.frameup.models.LoginRequest
import com.example.frameup.models.LoginResponse
import com.example.frameup.models.SignUpRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface RetrofitApiService {

    // 회원가입
    @POST("auth/signup")  // 실제 서버 경로에 맞춰 수정 필요
    suspend fun signUp(
        @Body request: SignUpRequest
    ): BasicResponse

    // 로그인
    @POST("auth/login")   // 실제 서버 경로에 맞춰 수정 필요
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse
}