package com.example.newtodo.domain.repo

import com.example.newtodo.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface Repo {

    fun getAllTodo(query : String) : Flow<List<Todo>>

    suspend fun deleteTodo(id : Int)

    suspend fun insertTodo( list: List<Todo>)

    suspend fun deleteAll()
}