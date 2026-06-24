package com.example.newtodo.data.local

import com.example.newtodo.domain.model.Status
import com.example.newtodo.domain.model.Todo

fun TodoEntity.todo() = Todo(
    id = this.id,
    task = this.task,
    status = Status.fromValues(this.status),
)