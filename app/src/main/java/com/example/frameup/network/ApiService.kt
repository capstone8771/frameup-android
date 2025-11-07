package com.example.frameup

import com.example.frameup.models.ApiResponse
import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ApiService {
    // 💡 "upload"는 서버의 실제 엔드포인트 경로와 일치해야 합니다.
    @Multipart
    @POST("upload")
    fun uploadImage(
        // "image"는 서버가 파일을 받을 때 사용하는 필드 이름과 일치해야 합니다.
        @Part image: MultipartBody.Part
    ): Call<ApiResponse>
}