package com.example.newtodo.presentation.TodoScreen.components

import android.graphics.drawable.Icon
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun SearchChipsContainer(
    list: List<String>,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LazyRow(
            modifier = modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(
                list.size
            ) { it ->
                val data = list[it]
                SearchChips(data, onClick)
            }
        }
        Icon(
            imageVector = Icons.Default.Clear,
            contentDescription = null,
            modifier = Modifier
                .padding(10.dp)
                .clickable(
                    onClick = { onClick("") }
                ),
        )
    }
}


@Composable
fun SearchChips(text: String, onClick: (String) -> Unit, modifier: Modifier = Modifier) {
    Card(
    ) {
        Text(text, modifier = modifier
            .padding(10.dp)
            .clickable(
                onClick = { onClick(text) }
            ))
    }
}

@Preview(showBackground = true)
@Composable
private fun prevSearchChipsContainer() {
    SearchChipsContainer(listOf("afdaafafsfd", "afda", "afads"), {})
}