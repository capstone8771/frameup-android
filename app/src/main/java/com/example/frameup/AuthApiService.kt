package com.example.frameup

import com.example.frameup.models.BasicResponse
import com.example.frameup.models.LoginRequest
import com.example.frameup.models.LoginResponse
import com.example.frameup.models.SignUpRequest
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * 로그인 / 회원가입 API를 정의하는 인터페이스
 * RetrofitClient.authApi 로 사용하게 됩니다.
 */
interface AuthApiService {

    // 회원가입
    @POST("auth/signup")  // ✅ 실제 서버 경로로 나중에 꼭 수정하기
    suspend fun signUp(
        @Body request: SignUpRequest
    ): BasicResponse

    // 로그인
    @POST("auth/login")   // ✅ 실제 서버 경로로 나중에 꼭 수정하기
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse
}