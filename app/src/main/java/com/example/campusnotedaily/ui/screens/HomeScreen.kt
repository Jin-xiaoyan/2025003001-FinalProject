package com.example.campusnotedaily.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.campusnotedaily.navigation.Screens
import com.example.campusnotedaily.ui.components.NoteItem
import com.example.campusnotedaily.data.entity.NoteEntity
import com.example.campusnotedaily.data.entity.QuoteCacheEntity
import com.example.campusnotedaily.viewmodel.HomeViewModel
import com.example.campusnotedaily.model.UiState

@Composable
fun HomeScreen(nav: NavHostController, vm: HomeViewModel) {
    val noteState by vm.notes.collectAsStateWithLifecycle()
    val quoteState by vm.quote.collectAsStateWithLifecycle()
    var keyword by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val currentQuote = quoteState
        when (currentQuote) {
            is UiState.Success<QuoteCacheEntity> -> {
                val q = currentQuote.data
                Text(
                    text = "✨ ${q.content}\n— ${q.author}",
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
            }
            is UiState.Error -> Text("")
            UiState.Loading -> CircularProgressIndicator()
            else -> Unit
        }

        OutlinedTextField(
            value = keyword,
            onValueChange = { keyword = it },
            label = { Text("搜索笔记") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { vm.loadNotes(keyword) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text("搜索")
        }

        Button(
            onClick = { nav.navigate(Screens.Edit.create(0)) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text("新增笔记")
        }

        val currentNotes = noteState
        when (currentNotes) {
            is UiState.Success<List<NoteEntity>> -> {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                ) {
                    items(currentNotes.data) { note ->
                        NoteItem(note) { nav.navigate(Screens.Edit.create(note.id)) }
                    }
                }
            }
            is UiState.Error -> Text("")
            UiState.Empty -> Text("暂无笔记")
            UiState.Loading -> CircularProgressIndicator()
        }
    }
}