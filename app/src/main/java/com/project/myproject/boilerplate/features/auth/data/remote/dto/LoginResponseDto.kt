package com.project.myproject.boilerplate.features.auth.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginResponseDto(
    @SerializedName("kid_ui_flg")
    val kidUiFlg: Int,
    @SerializedName("first_login_flg")
    val firstLoginFlg: Int,
    @SerializedName("cam_temporary_flg")
    val camTemporaryFlg: Int,
    @SerializedName("two_step_auth_flg")
    val twoStepAuthFlg: Int,
    @SerializedName("users_api_token")
    val usersApiToken: String
)