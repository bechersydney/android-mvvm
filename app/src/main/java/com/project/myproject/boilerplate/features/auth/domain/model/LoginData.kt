package com.project.myproject.boilerplate.features.auth.domain.model

data class LoginData(
    val kidUiFlg: Int,
    val firstLoginFlg: Int,
    val camTemporaryFlg: Int,
    val twoStepAuthFlg: Int,
    val usersApiToken: String,
)
