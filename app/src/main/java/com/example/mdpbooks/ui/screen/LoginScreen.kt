package com.example.mdpbooks.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.mdpbooks.vm.AuthViewModel

@Composable
fun LoginScreen(
    authVm: AuthViewModel,
    onLoggedIn: () -> Unit,
    onGoRegister: () -> Unit
) {
    val isLoggedIn by authVm.isLoggedInState.collectAsState()
    val message by authVm.message.collectAsState()

    LaunchedEffect(isLoggedIn) { if (isLoggedIn) onLoggedIn() }

    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Login", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, singleLine = true)
        OutlinedTextField(value = pass, onValueChange = { pass = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), singleLine = true)
        Spacer(Modifier.height(8.dp))
        Button(onClick = { authVm.login(email, pass) }, modifier = Modifier.fillMaxWidth()) { Text("Masuk") }
        TextButton(onClick = onGoRegister) { Text("Daftar Akun") }
        message?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}
