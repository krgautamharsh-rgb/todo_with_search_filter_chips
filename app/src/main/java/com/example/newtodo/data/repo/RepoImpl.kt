package com.example.newtodo.data.repo

import com.example.newtodo.data.local.TodoDao
import com.example.newtodo.data.local.TodoEntity
import com.example.newtodo.data.local.todo
import com.example.newtodo.domain.model.Todo
import com.example.newtodo.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RepoImpl @Inject constructor(
    private val dao: TodoDao
) : Repo {
    override fun getAllTodo(query: String): Flow<List<Todo>> {
        return dao.getAllTodos("%$query%").map { it.map { it.todo() } }
    }

    override suspend fun deleteTodo(id: Int) {
        dao.deletedTodo(id)
    }

    override suspend fun insertTodo(list: List<Todo>) {
        val entityList = list.map { it -> TodoEntity(
            id = it.id,
            task = it.task,
            status = it.status.name
        ) }
        dao.insertTodo(entityList)
    }

    override suspend fun deleteAll() {
       dao.deleteAllTodo()
    }
}