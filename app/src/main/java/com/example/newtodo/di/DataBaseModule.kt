package com.example.newtodo.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.newtodo.data.local.TodoDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {

    @Provides
    @Singleton
    fun provides(@ApplicationContext context : Context) : TodoDataBase {
        return Room.databaseBuilder(context, TodoDataBase::class.java,"todo_db").build()
    }

    @Provides
    @Singleton
    fun todoDao(todoDataBase: TodoDataBase) = todoDataBase.getTodoDao()
}