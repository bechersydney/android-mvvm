package com.project.myproject.boilerplate.features.auth.presentation.ui.login

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.project.myproject.boilerplate.R
import com.project.myproject.boilerplate.core.utils.collectFlow
import com.project.myproject.boilerplate.core.utils.collectLatestFlow
import com.project.myproject.boilerplate.features.auth.presentation.viewmodel.LoginViewModel

class LoginFragment : Fragment(R.layout.login) {
    private val loginViewModel: LoginViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // login data
        collectLatestFlow(loginViewModel.userData) { data ->
            Log.d("RRR", "onViewCreated: $data")
        }

        // error dialog
        collectFlow(loginViewModel.showErrorDialog){ isShow ->
            Log.d("RRR", "onViewCreated: $isShow")
        }

        // spinner
        collectLatestFlow(loginViewModel.showLoading) { isShow ->
            Log.d("RRR", "onViewCreated: $isShow")
        }
        // login State
        collectLatestFlow(loginViewModel.loginState) { loginState ->
            Log.d("RRR", "state: ${loginState.toString()}")
        }

    }
}