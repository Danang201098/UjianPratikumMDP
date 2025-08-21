package com.example.mdpbooks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mdpbooks.ui.theme.MDPTheme
import com.example.mdpbooks.vm.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MDPTheme {
                val authVm: AuthViewModel = viewModel(factory = AuthViewModel.Factory(applicationContext))
                NavGraph(authVm = authVm)
            }
        }
    }
}
