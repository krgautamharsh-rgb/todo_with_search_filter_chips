package com.example.newtodo.presentation.TodoScreen

import androidx.compose.runtime.Immutable
import com.example.newtodo.domain.model.Todo

@Immutable
data class TodoListState (
    val searchQuery : String = "",
    val currentSelectedChip : String = "",
    val chipList : List<String> = emptyList(),
    val todoList : List<Todo> = emptyList()
)