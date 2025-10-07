package com.project.myproject.boilerplate.features.auth.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nativecamp.nativecamp.features.login.domain.usecase.LoginUseCase
import com.project.myproject.boilerplate.core.data.ApiResponse
import com.project.myproject.boilerplate.features.auth.data.remote.dto.LoginRequestDto
import com.project.myproject.boilerplate.features.auth.domain.model.LoginData
import com.project.myproject.boilerplate.features.auth.domain.model.LoginState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginViewModel: ViewModel() {
    private val useCase = LoginUseCase()

    private val _showErrorDialog = MutableSharedFlow<Boolean>(1)
    val showErrorDialog = _showErrorDialog.asSharedFlow()

    private val _userData = MutableStateFlow<LoginData?>(null)
    val userData = _userData.asStateFlow()

    private val _showLoading = MutableStateFlow(false)
    val showLoading = _showLoading.asStateFlow()

    // sample using operator
    val loginState: Flow<LoginState?> = _userData
        .filterNotNull()
        .map { data ->
            LoginState(
                isKidMode = data.kidUiFlg == 1,
                showCameraSetup = data.camTemporaryFlg == 1,
                token = data.usersApiToken

            )
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, null)

    fun login(req: LoginRequestDto) {
        viewModelScope.launch {
            _showLoading.value = true
            try {
                val response = withContext(Dispatchers.IO) {
                    useCase.invoke(req)
                }
                response.collect { res ->
                    when(res) {
                        is ApiResponse.Success -> {
                            _userData.value = res.data
                        }
                        is ApiResponse.Error -> {
                            _showErrorDialog.emit(true)
                        }
                    }
                }
            } finally {
                _showLoading.value = false
            }
        }
    }
}