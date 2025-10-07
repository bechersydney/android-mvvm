package com.nativecamp.nativecamp.features.login.domain.usecase

import com.project.myproject.boilerplate.core.data.ApiResponse
import com.project.myproject.boilerplate.features.auth.data.remote.dto.LoginRequestDto
import com.project.myproject.boilerplate.features.auth.data.repository.LoginRepositoryImpl
import com.project.myproject.boilerplate.features.auth.domain.model.LoginData
import kotlinx.coroutines.flow.Flow

class LoginUseCase {
    private val repository = LoginRepositoryImpl()
    suspend operator fun invoke(
        req: LoginRequestDto
    ): Flow<ApiResponse<LoginData?>> {
        return repository.login(req)
    }
}