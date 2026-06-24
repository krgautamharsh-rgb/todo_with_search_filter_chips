package com.example.newtodo.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class TodoEntity (
    @PrimaryKey(autoGenerate = true)
    val id : Int =0,
    val task : String,
    val status : String,
)