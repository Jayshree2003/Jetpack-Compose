package com.example.listviewcompose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class DummyUser(val id: Int, val name: String, val email: String)

@Composable
fun UserListScreen(navController: NavController) {
    val dummyList = listOf(
        DummyUser(1, "Alice", "alice@email.com"),
        DummyUser(2, "Bob", "bob@email.com")
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(dummyList, key = { it.id }) { user ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Name: ${user.name}")
                    Text("Email: ${user.email}")
                    Row {
                        Button(onClick = { /* Update logic later */ }, modifier = Modifier.padding(end = 8.dp)) {
                            Text("Update")
                        }
                        Button(onClick = { /* Delete logic later */ }) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}
