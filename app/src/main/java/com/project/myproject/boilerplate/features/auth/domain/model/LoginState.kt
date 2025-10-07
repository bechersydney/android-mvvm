package com.project.myproject.boilerplate.features.auth.domain.model

data class LoginState(
    val isKidMode: Boolean,
    val showCameraSetup: Boolean,
    val token: String
)
