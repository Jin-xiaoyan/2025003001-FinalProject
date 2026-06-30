package com.example.campusnotedaily.viewmodel

import androidx.lifecycle.ViewModel
import com.example.campusnotedaily.data.entity.NoteEntity

class EditViewModel : ViewModel() {
    // 读取笔记：无数据时返回空笔记实体
    fun getNote(id: Int, callback: (NoteEntity) -> Unit) {
        val dummyNote = NoteEntity(
            id = id,
            title = "",
            content = ""
        )
        callback(dummyNote)
    }

    // 保存笔记临时占位逻辑
    fun saveNote(title: String, content: String, id: Int?) {
        // 后续接入Room数据库再补充持久化逻辑
    }
}