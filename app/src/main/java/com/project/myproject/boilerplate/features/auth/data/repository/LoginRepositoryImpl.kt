package com.project.myproject.boilerplate.features.auth.data.repository

import android.content.Context
import com.google.gson.Gson
import com.google.gson.JsonParseException
import com.google.gson.reflect.TypeToken
import com.project.myproject.boilerplate.core.data.ApiResponse
import com.project.myproject.boilerplate.core.data.NetworkClient
import com.project.myproject.boilerplate.features.auth.data.mapper.ResponseMapper.toDomain
import com.project.myproject.boilerplate.features.auth.data.remote.api.LoginApi
import com.project.myproject.boilerplate.features.auth.data.remote.dto.LoginRequestDto
import com.project.myproject.boilerplate.features.auth.data.remote.dto.LoginResponseDto
import com.project.myproject.boilerplate.features.auth.domain.model.LoginData
import com.project.myproject.boilerplate.features.auth.domain.repository.LoginRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class LoginRepositoryImpl: LoginRepository {

    private val api = NetworkClient.instance.create(LoginApi::class.java)

    override suspend fun login(
        req: LoginRequestDto
    ): Flow<ApiResponse<LoginData?>> = callbackFlow {
        try {
            val result = api.login(req)
            val type = object : TypeToken<LoginResponseDto?>() {}.type
            val responseDto = Gson().fromJson<LoginResponseDto>(result.toString(), type)
            trySend(ApiResponse.Success(responseDto?.toDomain()))
            close()
        } catch (e: Exception) {
            trySend(ApiResponse.Error("${e.message}"))
            close()
        }
        awaitClose()
    }
}