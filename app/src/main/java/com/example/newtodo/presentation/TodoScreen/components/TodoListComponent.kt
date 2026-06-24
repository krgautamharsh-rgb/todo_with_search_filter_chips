package com.example.newtodo.presentation.TodoScreen.components

import android.widget.CheckBox
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.newtodo.domain.model.Status
import com.example.newtodo.domain.model.Todo


@Composable
fun TodoListComponent(
    list: List<Todo>, onStatusChange: (Todo) -> Unit,
    onDelete: (id: Int) -> Unit, modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth()
    ) {
        items(
            count = list.size,
            key = { list[it].id }
        ) { it ->
            TodoListItem(list[it], onStatusChange, onDelete)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun prevTodoListComponent() {
    TodoListComponent(
        list = listOf(
            Todo(1, "af", Status.COMPLETED),
            Todo(2, "af", Status.COMPLETED),
            Todo(3, "af", Status.COMPLETED),
        ), { }, {}
    )
}


@Composable
fun TodoListItem(
    todo: Todo,
    onStatusChange: (todo : Todo) -> Unit,
    onDelete: (id: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(todo.task)
            Text(todo.status.name)

        }
        val nextStatus = when (todo.status) {
            Status.ACTIVE -> Status.COMPLETED
            Status.COMPLETED -> Status.ACTIVE
            else -> Status.UNKNOWN
        }
        Button(
            onClick = {
                val newTodo = todo.copy(
                    status =  nextStatus
                )
                onStatusChange(newTodo)
            }
        ) {
            Text("toggle")
        }
        Button(
            onClick = { onDelete(todo.id) }
        ) {
            Text("del")
        }
//        Checkbox(
//            checked = todo.status == Status.COMPLETED,
//            onCheckedChange = onStatusChange(todo.id,todo.status),
//        )
    }
}

@Preview(showBackground = true)
@Composable
private fun prevTodoListItem() {
    TodoListItem(
        Todo(1, "af", Status.COMPLETED), {}, {}
    )
}