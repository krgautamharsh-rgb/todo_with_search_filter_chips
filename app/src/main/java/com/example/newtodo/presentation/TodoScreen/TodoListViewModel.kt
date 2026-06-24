package com.example.newtodo.presentation.TodoScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newtodo.domain.model.Status
import com.example.newtodo.domain.model.Todo
import com.example.newtodo.domain.repo.Repo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoListViewModel @Inject constructor(
    private val repo: Repo
) : ViewModel() {

    private val _state = MutableStateFlow(TodoListState())
    val state = _state.asStateFlow()
    var job: Job? = null

    init {
        viewModelScope.launch {
            repo.deleteAll()
            repo.insertTodo(
                listOf(
                    Todo(task = "first task", status = Status.COMPLETED),
                    Todo(task = "second task",status = Status.ACTIVE),
                    Todo(task = "third task",status = Status.UNKNOWN)
                )
            )
            getNewFiltersData()
        }
    }


    fun getNewFiltersData() {
        job?.cancel()
        job = viewModelScope.launch {
            delay(300)
            repo.getAllTodo(_state.value.searchQuery).collect { allTodos ->
                val chips = allTodos.map { it.status.name }.distinct()
                val filtered = if (_state.value.currentSelectedChip.isNotBlank()) {
                    allTodos.filter { it.status.name == _state.value.currentSelectedChip }
                } else {
                    allTodos
                }
                _state.update {
                    it.copy(
                        chipList = chips,
                        todoList = filtered
                    )
                }
            }
        }
    }


        fun onEvent(actions: TodoListActions) {
            when (actions) {
                is TodoListActions.OnSearchQueryChange -> {
                    _state.update {
                        it.copy(
                            searchQuery = actions.query
                        )
                    }
                    getNewFiltersData()
                }

                is TodoListActions.onDeleteclick -> {
                    viewModelScope.launch {
                        repo.deleteTodo(actions.id)
                    }
                }

                is TodoListActions.onSelectedChipChange -> {
                    _state.update {
                        it.copy(
                            currentSelectedChip = actions.chip
                        )
                    }
                    getNewFiltersData()
                }

                is TodoListActions.onToggleClick -> {
                    viewModelScope.launch {
                        repo.insertTodo(listOf(actions.todo))
                    }
                }
            }
        }
}