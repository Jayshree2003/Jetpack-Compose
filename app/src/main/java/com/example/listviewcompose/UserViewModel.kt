package com.example.listviewcompose



import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel


class UserViewModel : ViewModel() {

    private val _users = mutableStateListOf<User>()
    val users: List<User> = _users

    private var idCounter = 1

    fun addUser(name: String, email: String) {
        _users.add(User(idCounter++, name, email))
    }

    fun deleteUser(user: User) {
        _users.remove(user)
    }

    fun updateUser(updatedUser: User) {
        val index = _users.indexOfFirst { it.id == updatedUser.id }
        if (index != -1) {
            _users[index] = updatedUser
        }
    }
}
