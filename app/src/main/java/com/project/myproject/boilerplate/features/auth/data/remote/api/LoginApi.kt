package com.project.myproject.boilerplate.features.auth.data.remote.api

import com.project.myproject.boilerplate.features.auth.data.remote.api.ApiConstant.LOGIN_ENDPOINT
import com.project.myproject.boilerplate.features.auth.data.remote.dto.LoginRequestDto
import org.json.JSONObject
import retrofit2.http.Body
import retrofit2.http.POST

interface LoginApi {
    @POST(LOGIN_ENDPOINT)
    suspend fun login(@Body request: LoginRequestDto): JSONObject?
}