package com.example.frameup

import com.example.frameup.models.ApiResponse // 👈 이전에 만든 'models' 패키지의 ApiResponse를 import 합니다.
import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

/**
 * Retrofit 라이브러리가 사용할 API 엔드포인트를 정의하는 인터페이스
 */
interface RetrofitApiService {

    // 1. @Multipart: 파일 업로드를 위해 요청 본문이 멀티파트 형식임을 나타냅니다.
    @Multipart
    // 2. @POST("upload"): HTTP POST 메서드를 사용하며, 서버의 엔드포인트 경로가 "/upload" 임을 지정합니다.
    @POST("upload")
    fun uploadImage(
        // 3. @Part: 멀티파트 요청의 개별 파트(필드)를 나타냅니다.
        //    "image"는 서버가 파일을 식별하는 데 사용하는 필드 이름과 일치해야 합니다.
        @Part image: MultipartBody.Part
    ): Call<ApiResponse> // 4. 서버로부터 응답을 받으면 ApiResponse 데이터 클래스로 변환합니다.
}