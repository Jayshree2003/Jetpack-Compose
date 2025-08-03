package com.example.listviewcompose

import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.safeGestures
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

//data class DummyUser(val id: Int, val name: String, val email: String)

@Composable
fun UserListScreen( viewModel: UserViewModel, onFabClick:()-> Unit) {
    val users = viewModel.users
    Scaffold(
        floatingActionButton =
            {
                FloatingActionButton(onClick = onFabClick) {
                    Icon( painterResource(R.drawable.ic_launcher),contentDescription = "ADD Users")
                   // Icon(Icons.Filled.Add, contentDescription = "ADD Users")
                }
            }
    ) {  paddingValue->
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentPadding = paddingValue,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {

        items(users, key = { it.id }) { user ->
            var isEditing by remember { mutableStateOf(false) }
            var updatedName by remember { mutableStateOf(user.name) }
            var updatedEmail by remember { mutableStateOf(user.email) }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    if (isEditing) {
                        TextField(
                            value = updatedName,
                            onValueChange = { updatedName = it },
                            label = { Text("Name") },
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextField(
                            value = updatedEmail,
                            onValueChange = { updatedEmail = it },
                            label = { Text("Email") },
                            singleLine = true
                        )
                    } else {
                        Text("Name: ${user.name}")
                        Text("Email: ${user.email}")
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        Button(
                            onClick = {
                                if (isEditing) {
                                    // Save the changes
                                    val updatedUser = user.copy(name = updatedName, email = updatedEmail)
                                    viewModel.updateUser(updatedUser)
                                }
                                isEditing = !isEditing
                            },
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            if(isEditing){
                                Icon(Icons.Filled.Done, contentDescription = "Save")
                            }else{
                                Icon(Icons.Filled.Edit, contentDescription = "Update")
                            }

                        }

                        Button(onClick = {
                            viewModel.deleteUser(user)
                        }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete")
                        }
                    }
                }
            }
        }
    }
    }
}


/*fun UserListScreen(navController: NavController, viewModel: UserViewModel) {
    val users = viewModel.users

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(
            users,
            key = { item-> item.id }
        ) { user ->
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
                        Button(onClick = {
                            // For demo: just appending "Updated" to name
                            viewModel.updateUser(user.copy(name = user.name + " Updated"))
                        }, modifier = Modifier.padding(end = 8.dp)) {
                            Text("Update")
                        }
                        Button(onClick = {
                            viewModel.deleteUser(user)
                        }) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}*/

/*fun UserListScreen(navController: NavController) {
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
                        Button(onClick = { /* Delete logic later */}) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}*/
