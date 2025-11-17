package com.example.frameup

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    // 💡 1. 서버 주소 (새로운 백엔드 서버 주소로 변경됨)
    private const val BASE_URL = "https://frameup-backend-1038696021765.asia-northeast3.run.app/"

    // 2. OkHttpClient 설정: 로깅 인터셉터 추가
    // 요청/응답의 상세 내용을 Logcat에서 볼 수 있게 해줍니다.
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            // Logcat에서 요청/응답 본문, 헤더 등을 상세히 출력합니다.
            level = HttpLoggingInterceptor.Level.BODY
        })
        .connectTimeout(30, TimeUnit.SECONDS) // 연결 시간 제한 (선택 사항)
        .readTimeout(30, TimeUnit.SECONDS)    // 읽기 시간 제한 (선택 사항)
        .build()

    // 3. Retrofit 객체 생성
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient) // OkHttpClient 적용
        .addConverterFactory(GsonConverterFactory.create()) // JSON 파싱을 위한 Gson
        .build()

    // 4. ApiService 인터페이스 인스턴스 (지연 초기화)
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}