package com.example.mdpbooks.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.mdpbooks.vm.AuthViewModel
import com.example.mdpbooks.util.isEmailValid
import com.example.mdpbooks.util.isNotBlank

@Composable
fun RegisterScreen(
    authVm: AuthViewModel,
    onRegistered: () -> Unit
) {
    val message by authVm.message.collectAsState()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Registrasi", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nama") }, singleLine = true)
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, singleLine = true)
        OutlinedTextField(value = pass, onValueChange = { pass = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), singleLine = true)
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = {
                if (isNotBlank(name, email, pass) && isEmailValid(email)) {
                    authVm.register(name, email, pass)
                    onRegistered()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Daftar") }
        message?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}
