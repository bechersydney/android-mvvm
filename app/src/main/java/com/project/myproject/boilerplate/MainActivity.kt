package com.project.myproject.boilerplate

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.fragment.app.viewModels
import com.project.myproject.boilerplate.core.utils.collectFlow
import com.project.myproject.boilerplate.core.utils.collectLatestFlow
import com.project.myproject.boilerplate.features.auth.presentation.viewmodel.LoginViewModel
import com.project.myproject.boilerplate.ui.theme.BoilerPlateTheme

class MainActivity : ComponentActivity() {
    private val loginViewModel: LoginViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login)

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
