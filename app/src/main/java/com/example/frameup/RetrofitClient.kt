package com.example.frameup

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    // ✅ 로그인/회원가입 서버 주소
    private const val BASE_URL = "https://frameup-backend.onrender.com/"


    // ✅ OkHttpClient는 이렇게 lazy 위임 객체
    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            )
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    // ✅ Retrofit도 마찬가지
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // ✅ authApi는 "Lazy<RetrofitApiService>" 타입을 위임받는 프로퍼티
    val authApi: RetrofitApiService by lazy {
        retrofit.create(RetrofitApiService::class.java)
    }
}