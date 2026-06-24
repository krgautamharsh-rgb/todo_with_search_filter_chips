package com.example.newtodo.presentation.TodoScreen.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun SearchInputField(
    query: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = { onValueChange(it) },
        modifier = modifier.padding(10.dp)
    )
}


@Preview(showBackground = true)
@Composable
private fun prevSearchInputField() {
    SearchInputField(
        "hello",{}
    )
}