package com.example.campusnotedaily.viewmodel

import androidx.lifecycle.ViewModel
import com.example.campusnotedaily.data.entity.NoteEntity
import com.example.campusnotedaily.data.entity.QuoteCacheEntity
import com.example.campusnotedaily.model.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel : ViewModel() {

    // 内存笔记列表（初始3条 + 你新增的）
    private val noteList = mutableListOf(
        NoteEntity(id = 1, title = "Day1 高数作业", content = "完成函数练习题"),
        NoteEntity(id = 2, title = "zuoye 英语背诵", content = "背诵Unit3单词"),
        NoteEntity(id = 3, title = "期末复习计划", content = "计算机、数学同步复习")
    )

    private val _notes = MutableStateFlow<UiState<List<NoteEntity>>>(
        UiState.Success(noteList.toList())
    )
    val notes: StateFlow<UiState<List<NoteEntity>>> = _notes

    private val _quote = MutableStateFlow<UiState<QuoteCacheEntity>>(
        UiState.Success(QuoteCacheEntity(1, "欢迎使用记事本", "系统"))
    )
    val quote: StateFlow<UiState<QuoteCacheEntity>> = _quote

    // 搜索逻辑
    fun loadNotes(keyword: String) {
        val result = if (keyword.isBlank()) {
            noteList.toList()
        } else {
            noteList.filter {
                it.title.contains(keyword, ignoreCase = true) ||
                        it.content.contains(keyword, ignoreCase = true)
            }
        }

        _notes.value = if (result.isEmpty()) UiState.Empty else UiState.Success(result)
    }

    // 新增笔记（供EditScreen调用）
    fun addNote(title: String, content: String) {
        val newId = (noteList.maxOfOrNull { it.id } ?: 0) + 1
        val note = NoteEntity(newId, title, content)
        noteList.add(note)
        _notes.value = UiState.Success(noteList.toList())
    }

    fun saveSearch(keyword: String) {}
}