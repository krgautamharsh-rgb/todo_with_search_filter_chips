package com.example.newtodo.presentation.TodoScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.newtodo.presentation.TodoScreen.components.SearchChipsContainer
import com.example.newtodo.presentation.TodoScreen.components.SearchInputField
import com.example.newtodo.presentation.TodoScreen.components.TodoListComponent

@Composable
fun TodoListScreen(modifier: Modifier = Modifier) {
    val viewModel = hiltViewModel<TodoListViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize().systemBarsPadding()
    ) {
        SearchInputField(
            state.searchQuery,
            { viewModel.onEvent(TodoListActions.OnSearchQueryChange(it)) })
        SearchChipsContainer(state.chipList,
            { viewModel.onEvent(TodoListActions.onSelectedChipChange(it)) })
        TodoListComponent(state.todoList, onStatusChange = { it ->
            viewModel.onEvent(TodoListActions.onToggleClick(it))
        }, onDelete = { it ->
            viewModel.onEvent(TodoListActions.onDeleteclick(it))
        })
    }
}