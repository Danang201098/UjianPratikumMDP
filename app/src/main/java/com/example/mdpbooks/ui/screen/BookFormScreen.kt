package com.example.mdpbooks.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mdpbooks.data.local.BookEntity
import com.example.mdpbooks.vm.BookViewModel

@Composable
fun BookFormScreen(bookId: Long, onDone: () -> Unit) {
    val vm: BookViewModel = viewModel()
    val books by vm.books.collectAsState()

    val existing = books.find { it.id == bookId }

    var title by remember { mutableStateOf(existing?.title ?: "") }
    var author by remember { mutableStateOf(existing?.author ?: "") }
    var year by remember { mutableStateOf(existing?.year?.toString() ?: "") }
    var desc by remember { mutableStateOf(existing?.description ?: "") }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text(if (existing == null) "Tambah Buku" else "Edit Buku") }) }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Judul") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = author, onValueChange = { author = it }, label = { Text("Penulis") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Tahun") }, singleLine = true, keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Deskripsi") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            Button(onClick = {
                val yr = year.toIntOrNull()
                vm.save(existing?.id, title, author, yr, desc)
                onDone()
            }, modifier = Modifier.fillMaxWidth()) {
                Text("Simpan")
            }
        }
    }
}
