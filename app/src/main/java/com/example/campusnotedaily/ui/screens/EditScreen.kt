package com.example.campusnotedaily.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.campusnotedaily.data.entity.NoteEntity
import com.example.campusnotedaily.viewmodel.EditViewModel
import com.example.campusnotedaily.viewmodel.HomeViewModel

// 固定三个参数：nav、noteId、homeVm
@Composable
fun EditScreen(nav: NavHostController, noteId: Int?, homeVm: HomeViewModel) {
    val editVm: EditViewModel = viewModel()
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    LaunchedEffect(noteId) {
        noteId?.takeIf { it != 0 }?.let { id ->
            editVm.getNote(id) { note ->
                title = note.title
                content = note.content
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("标题") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("内容") },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 8.dp)
        )

        Button(
            onClick = {
                if (noteId == 0) {
                    homeVm.addNote(title, content)
                } else {
                    editVm.saveNote(title, content, noteId)
                }
                nav.popBackStack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("保存")
        }
    }
}