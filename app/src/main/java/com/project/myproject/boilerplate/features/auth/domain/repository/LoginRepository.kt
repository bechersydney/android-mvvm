package com.project.myproject.boilerplate.features.auth.domain.repository

import com.project.myproject.boilerplate.core.data.ApiResponse
import com.project.myproject.boilerplate.features.auth.data.remote.dto.LoginRequestDto
import com.project.myproject.boilerplate.features.auth.domain.model.LoginData
import kotlinx.coroutines.flow.Flow

interface LoginRepository{
    suspend fun login(
        req: LoginRequestDto
    ): Flow<ApiResponse<LoginData?>>
}