package com.example.mdpbooks.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mdpbooks.data.local.BookEntity
import com.example.mdpbooks.vm.BookViewModel

@Composable
fun HomeScreen(
    onAdd: () -> Unit,
    onEdit: (Long) -> Unit,
    onLogout: () -> Unit
) {
    val vm: BookViewModel = viewModel()
    val books by vm.books.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Daftar Buku") },
                actions = { TextButton(onClick = onLogout) { Text("Logout") } }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) { Text("+") }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            if (books.isEmpty()) {
                Text("Belum ada buku. Tambahkan dengan tombol +") 
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(books) { b ->
                        BookItem(b,
                            onClick = { onEdit(b.id) },
                            onDelete = { vm.delete(b) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BookItem(b: BookEntity, onClick: () -> Unit, onDelete: () -> Unit) {
    ElevatedCard(Modifier.fillMaxWidth().clickable { onClick() }) {
        Column(Modifier.padding(16.dp)) {
            Text(b.title, style = MaterialTheme.typography.titleMedium)
            Text("${b.author} • ${b.year}", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
            Row {
                TextButton(onClick = onClick) { Text("Edit") }
                Spacer(Modifier.width(8.dp))
                TextButton(onClick = onDelete) { Text("Hapus") }
            }
        }
    }
}
