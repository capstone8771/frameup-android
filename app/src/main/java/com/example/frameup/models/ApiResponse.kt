package com.example.frameup.models

import com.google.gson.annotations.SerializedName

data class ApiResponse(
    @SerializedName("success")
    val success: Boolean,

    @SerializedName("message")
    val message: String

    // 서버 응답에 따라 다른 필드를 추가하세요.
)