package com.project.myproject.boilerplate.features.auth.data.mapper

import com.project.myproject.boilerplate.features.auth.data.remote.dto.LoginResponseDto
import com.project.myproject.boilerplate.features.auth.domain.model.LoginData

object ResponseMapper {
    fun LoginResponseDto.toDomain() = LoginData(
        kidUiFlg,
        firstLoginFlg,
        camTemporaryFlg,
        twoStepAuthFlg,
        usersApiToken
    )
}