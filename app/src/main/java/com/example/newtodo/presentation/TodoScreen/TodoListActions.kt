package com.example.newtodo.presentation.TodoScreen

import com.example.newtodo.domain.model.Status
import com.example.newtodo.domain.model.Todo

sealed class TodoListActions {

    data class OnSearchQueryChange(val query : String) : TodoListActions()
    data class onSelectedChipChange(val chip : String) : TodoListActions()
    data class onToggleClick(val todo : Todo): TodoListActions()
    data class onDeleteclick(val id : Int) : TodoListActions()
}