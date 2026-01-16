package com.ayub.khosa.roomdbapplication.presentation.user


import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.roomdbapplication.data.UserRepository
import com.ayub.khosa.roomdbapplication.data.local.model.User
import com.ayub.khosa.roomdbapplication.utils.PrintLogs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {



    var userList: MutableState<List<User>> =
        mutableStateOf<List<User>>(listOf())
        private set


    init {
        PrintLogs.printD("UserViewModel init")
        userList =        mutableStateOf<List<User>>(listOf())
        getAllUsers()
    }

    fun addUser(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertUserData(user)
            getAllUsers()
        }
    }

    fun deleteUser(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteUserData(user)
            getAllUsers()
        }

    }

    fun getAllUsers() {
        userList =        mutableStateOf<List<User>>(listOf())
        viewModelScope.launch(Dispatchers.IO) {
            repository.users.collect { users ->
                PrintLogs.printD("UserViewModel getAllUsers in db size -- "+users.size)
                for (user in users) {
                    PrintLogs.printD("getAllUsers -> firstName "+user.firstName+" lastName "+user.lastName)
                }
                userList.value = users
                 PrintLogs.printD("UserViewModel getAllUsers in userList --  "+userList.value.size)
            }
        }

        PrintLogs.printInfo(" UserViewModel getAllUsers in userList "+userList.value.size)
    }

    fun updateUser(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateUserData(user)
            getAllUsers()
        }
    }
}