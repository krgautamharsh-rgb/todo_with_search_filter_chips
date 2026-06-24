package com.example.newtodo.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodo(todoList: List<TodoEntity>)

    @Query("SELECT * from todoentity where task like :query")
    fun getAllTodos(query : String) : Flow<List<TodoEntity>>

    @Query("DELETE from todoentity where id = :id")
    suspend fun deletedTodo(id: Int)

    @Query("DELETE from todoentity")
    suspend fun deleteAllTodo()
}